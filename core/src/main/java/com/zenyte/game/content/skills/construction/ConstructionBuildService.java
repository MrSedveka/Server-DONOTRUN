package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.task.WorldTask;
import com.zenyte.game.task.WorldTasksManager;
import com.zenyte.game.world.entity.masks.Animation;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.entity.player.SkillConstants;
import com.zenyte.game.world.object.WorldObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.FLOOR_ANIM;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.REG_ANIM;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.SHELF_ANIM;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.WATERING_ANIM;

/**
 * Owns one active furniture build animation and its atomic inventory charge.
 */
final class ConstructionBuildService {

    private static final Logger log =
            LoggerFactory.getLogger(ConstructionBuildService.class);

    private final Construction construction;
    private final ConstructionBuildValidator validator;
    private final ConstructionBuildTransaction transaction;

    private BuildSession activeSession;

    ConstructionBuildService(final Construction construction) {
        this.construction = construction;
        this.validator = new ConstructionBuildValidator(construction);
        this.transaction = new ConstructionBuildTransaction();
    }

    boolean start(
            final WorldObject object,
            final FurnitureData data,
            final RoomReference room,
            final Runnable completion
    ) {
        final Player player = construction.getPlayer();
        if (activeSession != null) {
            player.sendMessage("You are already building something.");
            return false;
        }

        final ConstructionBuildResult validation = validator.validate(
                room,
                data
        );
        if (!validation.isSuccessful()) {
            player.sendMessage(validation.getMessage());
            return false;
        }

        final ConstructionBuildResult payment = transaction.consume(
                player.getInventory(),
                data.getFurniture()
        );
        if (!payment.isSuccessful()) {
            player.sendMessage(payment.getMessage());
            return false;
        }

        final BuildSession session = new BuildSession(
                object,
                data,
                room,
                completion,
                Math.max(1, Math.min(data.getFurniture().getTicks(), 10))
        );
        activeSession = session;
        player.lock();
        playAnimation(session);

        WorldTasksManager.schedule(new WorldTask() {
            @Override
            public void run() {
                if (activeSession != session) {
                    stop();
                    return;
                }
                if (!construction.isHouseActive()
                        || !construction.isBuildingMode()) {
                    cancel(true);
                    stop();
                    return;
                }
                if (--session.remainingTicks > 0) {
                    playAnimation(session);
                    return;
                }

                activeSession = null;
                player.unlock();
                player.setAnimation(Animation.STOP);
                try {
                    session.completion.run();
                    final Furniture furniture = data.getFurniture();
                    player.getSkills().addXp(
                            SkillConstants.CONSTRUCTION,
                            furniture.getXp()
                    );
                    if (furniture.isWateringCan()) {
                        player.getSkills().addXp(
                                SkillConstants.FARMING,
                                furniture.getXp()
                        );
                    }
                } catch (final RuntimeException exception) {
                    log.error(
                            "Unable to complete Construction furniture build {}",
                            data,
                            exception
                    );
                    player.sendMessage(
                            "The furniture could not be completed."
                    );
                }
                stop();
            }
        }, 1, 1);
        return true;
    }

    void cancel(final boolean sendMessage) {
        if (activeSession == null) {
            return;
        }
        activeSession = null;
        final Player player = construction.getPlayer();
        player.unlock();
        player.setAnimation(Animation.STOP);
        if (sendMessage) {
            player.sendMessage("Your furniture build was interrupted.");
        }
    }

    private void playAnimation(final BuildSession session) {
        final Furniture furniture = session.data.getFurniture();
        if (furniture.isWateringCan()) {
            construction.getPlayer().setAnimation(WATERING_ANIM);
        } else if (session.data.getType() == 22) {
            construction.getPlayer().setAnimation(FLOOR_ANIM);
        } else if (session.data.getType() == 5) {
            construction.getPlayer().setAnimation(SHELF_ANIM);
        } else {
            construction.getPlayer().setAnimation(REG_ANIM);
        }
    }

    private static final class BuildSession {
        private final WorldObject object;
        private final FurnitureData data;
        private final RoomReference room;
        private final Runnable completion;
        private int remainingTicks;

        private BuildSession(
                final WorldObject object,
                final FurnitureData data,
                final RoomReference room,
                final Runnable completion,
                final int remainingTicks
        ) {
            this.object = object;
            this.data = data;
            this.room = room;
            this.completion = completion;
            this.remainingTicks = remainingTicks;
        }
    }
}
