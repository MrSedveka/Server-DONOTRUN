package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.world.World;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.object.WorldObject;
import com.zenyte.game.world.region.Region;
import mgi.types.config.ObjectDefinitions;

/**
 * Replaces room hotspots with completed furniture and restores hotspots when
 * furniture is removed.
 */
final class ConstructionFurnitureObjectRenderer {

    private static final String RUG_SPACE_NAME = "Rug space";
    private static final String STAIR_SPACE_NAME = "Stair Space";
    private static final int EXIT_PORTAL_OBJECT_ID = 4525;

    private final Construction construction;

    ConstructionFurnitureObjectRenderer(
            final Construction construction
    ) {
        this.construction = construction;
    }

    int refresh(
            final RoomReference room,
            final FurnitureData data,
            final boolean remove,
            final boolean adjustingFurniture
    ) {
        if (room == null
                || data == null
                || data.getSpace() == null
                || data.getFurniture() == null) {
            return 0;
        }

        final ConstructionRoomPlacement placement =
                construction.roomPlacement(room);
        final Region region = World.getRegion(
                placement.getRegionId(),
                true
        );

        removeConflictingHallHotspots(
                room,
                data,
                region,
                placement
        );

        return replaceMatchingObjects(
                room,
                data,
                remove,
                adjustingFurniture,
                region,
                placement
        );
    }

    private void removeConflictingHallHotspots(
            final RoomReference room,
            final FurnitureData data,
            final Region region,
            final ConstructionRoomPlacement placement
    ) {
        if (isStaircaseSpace(data.getSpace())) {
            removeNamedHotspots(
                    region,
                    placement,
                    room.getPlane(),
                    RUG_SPACE_NAME
            );
        } else if (isHallRugSpace(data.getSpace())) {
            removeNamedHotspots(
                    region,
                    placement,
                    room.getPlane(),
                    STAIR_SPACE_NAME
            );
        }
    }

    private int replaceMatchingObjects(
            final RoomReference room,
            final FurnitureData data,
            final boolean remove,
            final boolean adjustingFurniture,
            final Region region,
            final ConstructionRoomPlacement placement
    ) {
        final Furniture furniture = data.getFurniture();
        final int[] hotspotIds = data.getSpace().getSpotIds();
        final int[] furnitureObjectIds = furniture.getObjectIds();
        final int pairCount = Math.min(
                hotspotIds.length,
                furnitureObjectIds.length
        );

        int refreshType = 0;

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                final WorldObject[] objects = region.getObjects(
                        room.getPlane(),
                        placement.regionX(x),
                        placement.regionY(y)
                );
                if (objects == null) {
                    continue;
                }

                for (final WorldObject current : objects) {
                    if (current == null) {
                        continue;
                    }

                    for (int index = 0; index < pairCount; index++) {
                        final int expectedId = remove
                                ? furnitureObjectIds[index]
                                : hotspotIds[index];

                        if (current.getId() != expectedId) {
                            continue;
                        }

                        final int replacementId = remove
                                ? hotspotIds[index]
                                : furnitureObjectIds[index];

                        final WorldObject replacement =
                                new WorldObject(current);
                        replacement.setId(replacementId);

                        if (!remove && furniture.getAction() != null) {
                            furniture.getAction().onRefresh(
                                    construction,
                                    room,
                                    data,
                                    replacement,
                                    !adjustingFurniture
                            );
                        }

                        if (!remove && adjustingFurniture) {
                            refreshType = combineRefreshType(
                                    refreshType,
                                    furniture.getRefreshType()
                            );
                        }

                        replaceWorldObject(current, replacement);

                        if (!remove
                                && replacement.getId()
                                == EXIT_PORTAL_OBJECT_ID
                                && construction.getPortal() == null) {
                            construction.setPortal(new Location(
                                    replacement.getX() - 1,
                                    replacement.getY() - 1,
                                    replacement.getPlane()
                            ));
                        }
                    }
                }
            }
        }

        return refreshType;
    }

    private void replaceWorldObject(
            final WorldObject current,
            final WorldObject replacement
    ) {
        World.removeObject(current);

        if (!construction.isBuildingMode()
                && replacement.getId() == 0) {
            return;
        }

        World.spawnObject(replacement);
    }

    private void removeNamedHotspots(
            final Region region,
            final ConstructionRoomPlacement placement,
            final int plane,
            final String objectName
    ) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                final WorldObject[] objects = region.getObjects(
                        plane,
                        placement.regionX(x),
                        placement.regionY(y)
                );
                if (objects == null) {
                    continue;
                }

                for (final WorldObject object : objects) {
                    if (object == null) {
                        continue;
                    }

                    final ObjectDefinitions definitions =
                            object.getDefinitions();
                    if (definitions != null
                            && objectName.equals(definitions.getName())) {
                        World.removeObject(object);
                    }
                }
            }
        }
    }

    private static int combineRefreshType(
            final int current,
            final int requested
    ) {
        if (requested == 2) {
            return 2;
        }
        if (requested == 1 && current != 2) {
            return 1;
        }
        return current;
    }

    private static boolean isStaircaseSpace(
            final FurnitureSpace space
    ) {
        return space == FurnitureSpace.QUEST_HALL_STAIRCASE
                || space == FurnitureSpace.QUEST_HALL_STAIRCASE_DS
                || space == FurnitureSpace.SKILL_HALL_STAIRCASE
                || space == FurnitureSpace.SKILL_HALL_STAIRCASE_DS;
    }

    private static boolean isHallRugSpace(
            final FurnitureSpace space
    ) {
        return space == FurnitureSpace.QUEST_RUG_SPACE
                || space == FurnitureSpace.SKILL_RUG_SPACE;
    }
}
