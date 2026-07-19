package com.zenyte.plugins.interfaces;

import com.zenyte.game.content.skills.construction.Construction;
import com.zenyte.game.model.ui.UserInterface;
import com.zenyte.game.world.entity.player.Player;

/**
 * Handles the current House Options interface (370).
 */
public final class HouseOptionsTab implements UserInterface {

    private static final int INTERFACE_ID = 370;

    @Override
    public void handleComponentClick(
            final Player player,
            final int interfaceId,
            final int componentId,
            final int slotId,
            final int itemId,
            final int optionId,
            final String option
    ) {
        if (player.isLocked()) {
            return;
        }

        final Construction construction = player.getConstruction();

        switch (componentId) {
            case 1:
                construction.getHouseViewer().openHouseViewer();
                return;

            case 5:
                construction.changeBuildingMode(true);
                return;
            case 6:
                construction.changeBuildingMode(false);
                return;

            case 8:
                construction.changeTeleportInside(true);
                return;
            case 9:
                construction.changeTeleportInside(false);
                return;

            case 11:
                construction.changeDefaultBuildingMode(true);
                return;
            case 12:
                construction.changeDefaultBuildingMode(false);
                return;

            case 14:
            case 15:
                construction.changeDoorRenderMode(
                        0
                );
                return;

            case 16:
            case 17:
                construction.changeDoorRenderMode(
                        1
                );
                return;

            case 18:
            case 19:
                construction.changeDoorRenderMode(
                        2
                );
                return;

            case 20:
                player.sendMessage(
                        "There are currently no guest-house sessions to expel."
                );
                return;

            case 21:
                construction.leaveHouse();
                return;

            case 22:
                player.sendMessage(
                        "Calling servants has not been implemented yet."
                );
                return;

            default:
                construction.refreshHouseOptions();
        }
    }

    @Override
    public int[] getInterfaceIds() {
        return new int[]{INTERFACE_ID};
    }
}
