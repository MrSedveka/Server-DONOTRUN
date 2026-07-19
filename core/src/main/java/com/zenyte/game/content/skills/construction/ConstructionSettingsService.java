package com.zenyte.game.content.skills.construction;

import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.player.Player;

/**
 * Owns persistent POH preferences and the live rebuilds required when a
 * preference changes.
 */
final class ConstructionSettingsService {

    private static final int HOUSE_OPTIONS_INTERFACE = 370;

    private static final int BUILDING_MODE_VARBIT = 2176;
    private static final int TELEPORT_INSIDE_VARBIT = 4744;
    private static final int DOOR_RENDER_MODE_VARBIT = 6269;

    private static final int DEFAULT_BUILD_MODE_SCRIPT = 6927;
    private static final int DEFAULT_BUILD_MODE_ON_COMPONENT = 11;
    private static final int DEFAULT_BUILD_MODE_OFF_COMPONENT = 12;

    private final Construction construction;

    ConstructionSettingsService(final Construction construction) {
        this.construction = construction;
    }

    void refreshHouseOptions() {
        final Player player = construction.getPlayer();

        player.getVarManager().sendBitInstant(
                BUILDING_MODE_VARBIT,
                construction.isBuildingMode() ? 1 : 0
        );

        /*
         * The client varbit represents teleporting outside when set to one,
         * so the server-facing "teleport inside" preference is inverted.
         */
        player.getVarManager().sendBitInstant(
                TELEPORT_INSIDE_VARBIT,
                construction.isTeleportInside() ? 0 : 1
        );

        player.getVarManager().sendBitInstant(
                DOOR_RENDER_MODE_VARBIT,
                construction.getDoorRenderMode()
        );

        /*
         * The current cache exposes the default-building-mode radio through
         * client script 6927. Calling that script updates its backing client
         * variable and both radio graphics without depending on a hard-coded
         * varp ID from another cache revision.
         */
        player.getPacketDispatcher().sendClientScript(
                DEFAULT_BUILD_MODE_SCRIPT,
                component(DEFAULT_BUILD_MODE_ON_COMPONENT),
                component(DEFAULT_BUILD_MODE_OFF_COMPONENT),
                construction.isDefaultBuildingMode() ? 1 : 0
        );
    }

    void changeBuildingMode(final boolean building) {
        if (construction.isBuildingMode() == building) {
            refreshHouseOptions();
            return;
        }

        if (!construction.isHouseActive()) {
            construction.setBuildingMode(building);
            refreshHouseOptions();
            return;
        }

        final Location spawn = construction.getRelationalSpawnTile();
        construction.enterHouse(building, spawn);
    }

    void changeTeleportInside(final boolean inside) {
        construction.setTeleportInside(inside);
        refreshHouseOptions();
    }

    void changeDefaultBuildingMode(final boolean enabled) {
        construction.setDefaultBuildingMode(enabled);
        refreshHouseOptions();
    }

    void changeDoorRenderMode(final int mode) {
        final int normalized =
                ConstructionHouseSettings.normalizeDoorRenderMode(mode);

        if (construction.getDoorRenderMode() == normalized) {
            refreshHouseOptions();
            return;
        }

        construction.setDoorRenderMode(normalized);
        refreshHouseOptions();

        if (construction.isHouseActive()
                && !construction.isBuildingMode()) {
            construction.enterHouse(
                    false,
                    construction.getRelationalSpawnTile()
            );
        }
    }

    void changeDoorRendering(final boolean open) {
        changeDoorRenderMode(
                open
                        ? ConstructionHouseSettings.DOORS_OPEN
                        : ConstructionHouseSettings.DOORS_CLOSED
        );
    }

    private static int component(final int componentId) {
        return HOUSE_OPTIONS_INTERFACE << 16 | componentId;
    }
}
