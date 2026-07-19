package com.zenyte.game.content.skills.construction;

import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.region.dynamicregion.AllocatedArea;

/**
 * Runtime-only state for one live player-owned house session.
 *
 * <p>None of these values are part of the character save. Separating them from
 * {@link Construction} prevents dynamic-region state from being mixed with the
 * persistent room and furniture graph.</p>
 */
final class ConstructionRuntimeState {

    private boolean buildingMode;

    private int chunkX;
    private int chunkY;
    private int yardSpace;
    private int yardOffset;

    private Location portal;
    private AllocatedArea allocatedArea;

    boolean isBuildingMode() {
        return buildingMode;
    }

    void setBuildingMode(final boolean buildingMode) {
        this.buildingMode = buildingMode;
    }


    int getChunkX() {
        return chunkX;
    }

    void setChunkX(final int chunkX) {
        this.chunkX = chunkX;
    }

    int getChunkY() {
        return chunkY;
    }

    void setChunkY(final int chunkY) {
        this.chunkY = chunkY;
    }

    int getYardSpace() {
        return yardSpace;
    }

    void setYardSpace(final int yardSpace) {
        this.yardSpace = yardSpace;
    }

    int getYardOffset() {
        return yardOffset;
    }

    void setYardOffset(final int yardOffset) {
        this.yardOffset = yardOffset;
    }

    Location getPortal() {
        return portal;
    }

    void setPortal(final Location portal) {
        this.portal = portal;
    }

    AllocatedArea getAllocatedArea() {
        return allocatedArea;
    }

    void setAllocatedArea(final AllocatedArea allocatedArea) {
        this.allocatedArea = allocatedArea;
    }

    boolean isHouseActive() {
        return allocatedArea != null;
    }

    void clearDynamicRegion() {
        allocatedArea = null;
        portal = null;
        chunkX = 0;
        chunkY = 0;
        yardSpace = 0;
        yardOffset = 0;
    }
}
