package com.zenyte.game.content.skills.construction.objects.throneroom;

import com.zenyte.game.task.WorldTasksManager;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.masks.Animation;
import com.zenyte.game.world.entity.player.Action;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.object.ObjectAction;
import com.zenyte.game.world.object.ObjectId;
import com.zenyte.game.world.object.WorldObject;

/**
 * Handles sitting on throne objects in both custom maps and POHs.
 *
 * @author Kris
 */
public final class Throne implements ObjectAction {

    private static final int FIRST_THRONE_ID = ObjectId.THRONE_13665;

    private static final Animation SITTING_DOWN = new Animation(4104);
    private static final Animation STANDING_UP = new Animation(4105);

    private static final Animation[] SITTING_ANIMATIONS = {
            new Animation(4111),
            new Animation(4112),
            new Animation(4113),
            new Animation(4114),
            new Animation(4115),
            new Animation(4116),
            new Animation(4117)
    };

    @Override
    public void handleObjectAction(
            final Player player,
            final WorldObject object,
            final String name,
            final int optionId,
            final String option
    ) {
        if (!"Sit-on".equalsIgnoreCase(option)) {
            return;
        }

        if (object.isLocked()) {
            player.sendMessage("Someone is already sitting on that throne!");
            return;
        }

        final int animationIndex = object.getId() - FIRST_THRONE_ID;

        if (animationIndex < 0
                || animationIndex >= SITTING_ANIMATIONS.length) {
            player.sendMessage("You cannot sit on that throne.");
            return;
        }

        object.setLocked(true);
        player.lock(1);

        /*
         * Move the player onto the throne tile before starting the
         * sitting action.
         */
        final boolean movementQueued = player.addWalkSteps(
                object.getX(),
                object.getY(),
                1,
                false
        );

        if (!movementQueued) {
            object.setLocked(false);
            player.sendMessage("You cannot reach the throne.");
            return;
        }

        WorldTasksManager.schedule(() -> {
            final boolean started =
                    player.getActionManager().setAction(
                            new ThroneSittingAction(
                                    object,
                                    SITTING_ANIMATIONS[animationIndex]
                            )
                    );

            if (!started) {
                object.setLocked(false);
            }
        });
    }

    @Override
    public Object[] getObjects() {
        return new Object[] {
                ObjectId.THRONE_13665,
                ObjectId.THRONE_13666,
                ObjectId.THRONE_13667,
                ObjectId.THRONE_13668,
                ObjectId.THRONE_13669,
                ObjectId.THRONE_13670,
                ObjectId.THRONE_13671
        };
    }

    private static final class ThroneSittingAction extends Action {

        private final WorldObject throne;
        private final Animation sittingAnimation;

        private Location exitLocation;
        private boolean sitting;
        private boolean stopped;

        private ThroneSittingAction(
                final WorldObject throne,
                final Animation sittingAnimation
        ) {
            this.throne = throne;
            this.sittingAnimation = sittingAnimation;
        }

        @Override
        public boolean start() {
            exitLocation = calculateExitLocation(throne);

            player.setFaceLocation(exitLocation);
            player.setAnimation(SITTING_DOWN);
            return true;
        }

        @Override
        public boolean process() {
            return true;
        }

        @Override
        public int processWithDelay() {
            if (!sitting) {
                sitting = true;
                player.setLocation(throne);
            } else {
                player.setAnimation(sittingAnimation);
            }

            return 0;
        }

        @Override
        public void stop() {
            if (stopped) {
                return;
            }

            stopped = true;

            if (!sitting) {
                throne.setLocked(false);
                return;
            }

            player.lock(3);
            player.setAnimation(STANDING_UP);

            WorldTasksManager.schedule(() -> {
                try {
                    if (exitLocation != null
                            && player.getLocation().getPositionHash()
                            == throne.getPositionHash()) {
                        player.addWalkSteps(
                                exitLocation.getX(),
                                exitLocation.getY(),
                                1,
                                false
                        );
                    }
                } finally {
                    throne.setLocked(false);
                }
            });
        }
    }

    private static Location calculateExitLocation(
            final WorldObject throne
    ) {
        final Location exitLocation = new Location(
                throne.getX(),
                throne.getY(),
                throne.getPlane()
        );

        if (throne.getType() == 10) {
            switch (throne.getRotation()) {
                case 0:
                    exitLocation.moveLocation(0, -1, 0);
                    break;
                case 1:
                    exitLocation.moveLocation(-1, 0, 0);
                    break;
                case 2:
                    exitLocation.moveLocation(0, 1, 0);
                    break;
                case 3:
                    exitLocation.moveLocation(1, 0, 0);
                    break;
                default:
                    break;
            }
        } else if (throne.getType() == 11) {
            switch (throne.getRotation()) {
                case 0:
                    exitLocation.moveLocation(-1, -1, 0);
                    break;
                case 1:
                    exitLocation.moveLocation(-1, 1, 0);
                    break;
                case 2:
                    exitLocation.moveLocation(1, 1, 0);
                    break;
                case 3:
                    exitLocation.moveLocation(1, -1, 0);
                    break;
                default:
                    break;
            }
        }

        return exitLocation;
    }
}