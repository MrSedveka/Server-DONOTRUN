package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.world.World;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity._Location;
import com.zenyte.game.world.object.WorldObject;
import com.zenyte.game.world.region.Region;
import com.zenyte.game.world.region.dynamicregion.CoordinateUtilities;
import com.zenyte.game.world.region.dynamicregion.MapBuilder;
import mgi.types.config.ObjectDefinitions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.DOOR_POSITIONS;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.getDoorId;

/**
 * Builds room templates and non-furniture map features for a live POH.
 */
final class ConstructionMapRenderer {

    private static final Logger log =
            LoggerFactory.getLogger(ConstructionMapRenderer.class);

    private final Construction construction;

    ConstructionMapRenderer(final Construction construction) {
        this.construction = construction;
    }

    void createLandscape() {
        for (int x = 0; x < construction.getYardSpace(); x++) {
            for (int y = 0; y < construction.getYardSpace(); y++) {
                try {
                    MapBuilder.copySquare(
                            construction.getAllocatedArea(),
                            1,
                            RoomType.DUNGEON_LAND.getChunkX(),
                            RoomType.DUNGEON_LAND.getChunkY(),
                            landscapePlane(),
                            construction.getChunkX() + x,
                            construction.getChunkY() + y,
                            0,
                            0
                    );
                    MapBuilder.copySquare(
                            construction.getAllocatedArea(),
                            1,
                            RoomType.LAND.getChunkX(),
                            RoomType.LAND.getChunkY(),
                            landscapePlane(),
                            construction.getChunkX() + x,
                            construction.getChunkY() + y,
                            1,
                            0
                    );
                } catch (final Exception exception) {
                    log.error(
                            "Unable to copy Construction landscape chunk {}, {}",
                            x,
                            y,
                            exception
                    );
                }
            }
        }
    }

    void createRooms() {
        for (final RoomReference room : construction.getReferences()) {
            if (room == null || room.getRoom() == null) {
                continue;
            }

            addRoof(room);
            final ConstructionRoomPlacement placement =
                    construction.roomPlacement(room);

            try {
                MapBuilder.copySquare(
                        construction.getAllocatedArea(),
                        1,
                        room.getRoom().getChunkX()
                                + (construction.getDecoration() >= 4 ? 8 : 0),
                        room.getRoom().getChunkY(),
                        construction.getDecoration() & 3,
                        placement.getChunkX(),
                        placement.getChunkY(),
                        room.getPlane(),
                        room.getRotation()
                );
            } catch (final Exception exception) {
                log.error("Unable to copy Construction room {}", room, exception);
            }
        }
    }

    void addDoors() {
        for (final RoomReference room : construction.getReferences()) {
            if (room == null || isOutdoor(room.getRoom())) {
                continue;
            }

            final ConstructionRoomPlacement placement =
                    construction.roomPlacement(room);

            for (int index = 0; index < DOOR_POSITIONS.length; index++) {
                final int[] coordinates = DOOR_POSITIONS[index];
                final int x = coordinates[0];
                final int y = coordinates[1];
                final int rotation = coordinates[2];
                final int oppositeX = coordinates[3];
                final int oppositeY = coordinates[4];

                final int roomOffsetX = x == 0 ? -1 : x == 7 ? 1 : 0;
                final int roomOffsetY = y == 0 ? -1 : y == 7 ? 1 : 0;
                final int objectOffset = construction.getDecoration() == 0
                        ? (index % 2 == 0 ? 0 : 1)
                        : (index % 2 != 0 ? 0 : 1);

                final WorldObject door = new WorldObject(
                        getDoorId(construction.getDecoration()) + objectOffset,
                        0,
                        rotation,
                        placement.getWorldX() + x,
                        placement.getWorldY() + y,
                        room.getPlane()
                );

                final RoomReference adjacent = construction.getReference(
                        room.getX() + roomOffsetX,
                        room.getY() + roomOffsetY,
                        room.getPlane()
                );

                if (adjacent != null && !isOutdoor(adjacent.getRoom())) {
                    continue;
                }

                if (!World.isTileFree(door, 1)) {
                    continue;
                }

                if (construction.isRenderDoorsOpen()) {
                    adjustDoor(door, x, y);
                }
                World.spawnObject(door);
            }
        }
    }

    void roomPreview(
            final RoomReference room,
            final boolean remove
    ) {
        if (room == null || room.getRoom() == null) {
            return;
        }

        final int sourceChunkX = room.getRoom().getChunkX()
                + (construction.getDecoration() >= 4 ? 8 : 0);
        final int sourceChunkY = room.getRoom().getChunkY();
        final int sourceWorldX = sourceChunkX << 3;
        final int sourceWorldY = sourceChunkY << 3;
        final Region sourceRegion = World.getRegion(
                _Location.getRegionId(sourceWorldX, sourceWorldY),
                true
        );

        final int sourceLocalX = sourceWorldX & 63;
        final int sourceLocalY = sourceWorldY & 63;
        final ConstructionRoomPlacement destination =
                construction.roomPlacement(room);

        if (room.getPlane() == 0) {
            for (int x = 0; x < 8; x++) {
                for (int y = 0; y < 8; y++) {
                    final WorldObject empty = new WorldObject(
                            -1,
                            10,
                            room.getRotation(),
                            destination.getWorldX() + x,
                            destination.getWorldY() + y,
                            room.getPlane()
                    );
                    if (remove) {
                        World.removeObject(empty);
                    } else {
                        World.spawnObject(empty);
                    }
                }
            }
        }

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                final WorldObject[] objects = sourceRegion.getObjects(
                        construction.getDecoration() & 3,
                        sourceLocalX + x,
                        sourceLocalY + y
                );
                if (objects == null) {
                    continue;
                }

                for (final WorldObject object : objects) {
                    if (object == null || object.getType() == 22) {
                        continue;
                    }

                    final ObjectDefinitions definitions =
                            object.getDefinitions();
                    if (definitions == null) {
                        continue;
                    }

                    final int[] translated = CoordinateUtilities.translate(
                            x,
                            y,
                            room.getRotation(),
                            definitions.getSizeX(),
                            definitions.getSizeY(),
                            object.getRotation()
                    );

                    final WorldObject preview = new WorldObject(object);
                    preview.setLocation(new Location(
                            destination.getWorldX() + translated[0],
                            destination.getWorldY() + translated[1],
                            room.getPlane()
                    ));
                    preview.setRotation(
                            (object.getRotation() + room.getRotation()) & 3
                    );

                    if (remove) {
                        World.removeObject(preview);
                    } else {
                        World.spawnObject(preview);
                    }
                }
            }
        }
    }

    private void addRoof(final RoomReference room) {
        if (construction.isBuildingMode()
                || isOutdoor(room.getRoom())
                || room.getPlane() <= 0) {
            return;
        }

        for (final RoomReference possibleAbove
                : construction.getReferences()) {
            if (possibleAbove != null
                    && possibleAbove.getX() == room.getX()
                    && possibleAbove.getY() == room.getY()
                    && possibleAbove.getPlane() == room.getPlane() + 1) {
                return;
            }
        }

        final ConstructionRoomPlacement placement =
                construction.roomPlacement(room);

        try {
            final RoomType roof = construction.getDecoration() < 4
                    ? RoomType.ROOFS_A
                    : RoomType.ROOFS_B;

            MapBuilder.copySquare(
                    construction.getAllocatedArea(),
                    1,
                    roof.getChunkX(),
                    roof.getChunkY(),
                    construction.getDecoration(),
                    placement.getChunkX(),
                    placement.getChunkY(),
                    room.getPlane() + 1,
                    room.getRotation()
            );
        } catch (final Exception exception) {
            log.error("Unable to copy roof for Construction room {}", room, exception);
        }
    }

    private int landscapePlane() {
        return construction.getDecoration() == 2
                ? 2
                : construction.getDecoration() == 3 ? 3 : 0;
    }

    private static boolean isOutdoor(final RoomType room) {
        return room == RoomType.FORMAL_GARDEN
                || room == RoomType.GARDEN
                || room == RoomType.MENAGERIE_OUTDOORS
                || room == RoomType.SUPERIOR_GARDEN;
    }

    private static void adjustDoor(
            final WorldObject door,
            final int x,
            final int y
    ) {
        if (y == 0 || y == 7) {
            door.moveLocation(0, y == 7 ? 1 : -1, 0);
            if (x == 3) {
                door.setRotation(0);
            } else if (x == 4) {
                door.setRotation(2);
            }
        } else {
            door.moveLocation(x == 7 ? 1 : -1, 0, 0);
            if (y == 3) {
                door.setRotation(3);
            } else if (y == 4) {
                door.setRotation(1);
            }
        }
        door.setId(door.getId() + 2);
    }
}
