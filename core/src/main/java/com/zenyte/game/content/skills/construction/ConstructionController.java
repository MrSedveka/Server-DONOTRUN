package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.dialogue.RemoveObjectD;
import com.zenyte.game.task.WorldTasksManager;
import com.zenyte.game.world.World;
import com.zenyte.game.world.entity.masks.Animation;
import com.zenyte.game.world.entity.npc.NPC;
import com.zenyte.game.world.entity.player.controller.Controller;
import com.zenyte.game.world.object.WorldObject;

/**
 * Restricts and routes player actions while inside a generated POH.
 *
 * @author Kris | 6. march 2018 : 16:47.36
 * @see <a href="https://www.rune-server.ee/members/kris/">Rune-Server profile</a>
 * @see <a href="https://rune-status.net/members/kris.354/">Rune-Status profile</a>
 */
public final class ConstructionController extends Controller {

    private static final Animation COMBAT_DUMMY_ANIMATION = new Animation(834);

    private static final int COMBAT_DUMMY_NPC = 2668;
    private static final int UNDEAD_COMBAT_DUMMY_NPC = 7413;

    @Override
    public boolean processObjectClick1(final WorldObject object) {
        if (object != null && object.getId() == ConstructionConstants.EXIT_PORTAL) {
            player.getConstruction().leaveHouse();
            return false;
        }
        return true;
    }

    @Override
    public boolean processObjectClick5(final WorldObject object) {
        if (object == null || object.getDefinitions() == null) {
            return true;
        }

        final String option = object.getDefinitions().getOption(5);
        if (option == null) {
            return true;
        }

        if ("Build".equalsIgnoreCase(option)) {
            if (!player.getConstruction().isBuildingMode()) {
                player.sendMessage("You can only build furniture while in building mode.");
                return false;
            }
            if (ConstructionConstants.isDoor(object)) {
                player.getConstruction().sendRoomCreationMenu(object);
            } else {
                player.getConstruction().sendFurnitureCreationMenu(object);
            }
            return false;
        }

        if ("Remove".equalsIgnoreCase(option)) {
            if (!player.getConstruction().isBuildingMode()) {
                player.sendMessage("You can only remove furniture while in building mode.");
                return false;
            }
            player.getDialogueManager().start(new RemoveObjectD(player, object));
            return false;
        }

        return true;
    }

    @Override
    public boolean processNPCClick3(final NPC npc) {
        if (npc == null
                || (npc.getId() != COMBAT_DUMMY_NPC
                && npc.getId() != UNDEAD_COMBAT_DUMMY_NPC)) {
            return true;
        }

        if (!(npc instanceof CombatDummyNPC)) {
            return false;
        }

        final CombatDummyNPC dummy = (CombatDummyNPC) npc;
        player.setAnimation(COMBAT_DUMMY_ANIMATION);

        WorldTasksManager.schedule(
                () -> {
                    dummy.finish();
                    World.spawnObject(dummy.getObject());
                }
        );
        return false;
    }

    @Override
    public boolean removeOnLogout() {
        if (player.getConstruction() != null
                && player.getConstruction().getHouse() != null) {
            player.forceLocation(
                    player.getConstruction().getHouse().getLocation()
            );
        }
        return true;
    }
}
