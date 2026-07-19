package com.zenyte.game.content.skills.construction;

import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity._Location;

import java.util.Objects;

/**
 * Canonical destination coordinates for one room in an allocated POH area.
 *
 * <p>RoomReference x/y coordinates are persistent house-grid coordinates.
 * Dynamic map chunks are shifted by the current yard offset. Every renderer
 * and furniture operation must go through this class so copied rooms, hotspot
 * lookup, doors, windows, and built objects all target the same chunk.</p>
 */
final class ConstructionRoomPlacement {

    private final int chunkX;
    private final int chunkY;
    private final int worldX;
    private final int worldY;
    private final int regionId;
    private final int regionLocalX;
    private final int regionLocalY;
    private final int plane;

    private ConstructionRoomPlacement(
            final int chunkX,
            final int chunkY,
            final int plane
    ) {
        this.chunkX = chunkX;
        this.chunkY = chunkY;
        this.worldX = chunkX << 3;
        this.worldY = chunkY << 3;
        this.regionId = _Location.getRegionId(worldX, worldY);
        this.regionLocalX = worldX & 63;
        this.regionLocalY = worldY & 63;
        this.plane = plane;
    }

    static ConstructionRoomPlacement forRoom(
            final int allocatedChunkX,
            final int allocatedChunkY,
            final int yardOffset,
            final RoomReference room
    ) {
        Objects.requireNonNull(room, "room");
        return new ConstructionRoomPlacement(
                allocatedChunkX + room.getX() - yardOffset,
                allocatedChunkY + room.getY() - yardOffset,
                room.getPlane()
        );
    }

    Location toWorld(final Location roomLocalLocation) {
        Objects.requireNonNull(roomLocalLocation, "roomLocalLocation");
        return toWorld(
                roomLocalLocation.getXInChunk(),
                roomLocalLocation.getYInChunk(),
                roomLocalLocation.getPlane()
        );
    }

    Location toWorld(
            final int localX,
            final int localY,
            final int plane
    ) {
        requireLocalCoordinate(localX, "localX");
        requireLocalCoordinate(localY, "localY");
        return new Location(worldX + localX, worldY + localY, plane);
    }

    int regionX(final int localX) {
        requireLocalCoordinate(localX, "localX");
        return regionLocalX + localX;
    }

    int regionY(final int localY) {
        requireLocalCoordinate(localY, "localY");
        return regionLocalY + localY;
    }

    int getChunkX() {
        return chunkX;
    }

    int getChunkY() {
        return chunkY;
    }

    int getWorldX() {
        return worldX;
    }

    int getWorldY() {
        return worldY;
    }

    int getRegionId() {
        return regionId;
    }

    int getRegionLocalX() {
        return regionLocalX;
    }

    int getRegionLocalY() {
        return regionLocalY;
    }

    int getPlane() {
        return plane;
    }

    private static void requireLocalCoordinate(
            final int coordinate,
            final String name
    ) {
        if (coordinate < 0 || coordinate > 7) {
            throw new IllegalArgumentException(
                    name + " must be between 0 and 7: " + coordinate
            );
        }
    }
}