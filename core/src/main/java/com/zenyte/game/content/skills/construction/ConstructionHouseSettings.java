package com.zenyte.game.content.skills.construction;

import com.google.gson.annotations.Expose;

/**
 * Persistent player-owned-house preferences.
 *
 * <p>This data is intentionally separate from {@link ConstructionRuntimeState}.
 * Room allocation, chunk coordinates, and the current live build session remain
 * runtime-only, while these preferences survive relogging and restarts.</p>
 */
final class ConstructionHouseSettings {

    static final int DOORS_CLOSED = 0;
    static final int DOORS_OPEN = 1;
    static final int DOORS_HIDDEN = 2;

    @Expose
    private boolean teleportInside;

    @Expose
    private boolean defaultBuildingMode;

    @Expose
    private int doorRenderMode = DOORS_OPEN;

    ConstructionHouseSettings() {
    }

    ConstructionHouseSettings(final ConstructionHouseSettings source) {
        if (source == null) {
            return;
        }

        teleportInside = source.teleportInside;
        defaultBuildingMode = source.defaultBuildingMode;
        doorRenderMode = normalizeDoorRenderMode(
                source.doorRenderMode
        );
    }

    boolean isTeleportInside() {
        return teleportInside;
    }

    void setTeleportInside(final boolean teleportInside) {
        this.teleportInside = teleportInside;
    }

    boolean isDefaultBuildingMode() {
        return defaultBuildingMode;
    }

    void setDefaultBuildingMode(final boolean defaultBuildingMode) {
        this.defaultBuildingMode = defaultBuildingMode;
    }

    int getDoorRenderMode() {
        return normalizeDoorRenderMode(doorRenderMode);
    }

    void setDoorRenderMode(final int doorRenderMode) {
        this.doorRenderMode = normalizeDoorRenderMode(
                doorRenderMode
        );
    }

    boolean isRenderDoorsOpen() {
        return getDoorRenderMode() == DOORS_OPEN;
    }

    boolean isRenderDoorsHidden() {
        return getDoorRenderMode() == DOORS_HIDDEN;
    }

    ConstructionHouseSettings copy() {
        return new ConstructionHouseSettings(this);
    }

    static int normalizeDoorRenderMode(final int mode) {
        return switch (mode) {
            case DOORS_CLOSED, DOORS_OPEN, DOORS_HIDDEN -> mode;
            default -> DOORS_OPEN;
        };
    }
}
