package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.world.World;
import com.zenyte.game.world.object.ObjectId;
import com.zenyte.game.world.object.WorldObject;
import com.zenyte.game.world.region.Region;
import mgi.types.config.ObjectDefinitions;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.getWallId;

/**
 * Finalizes one copied room after persistent furniture has been restored.
 *
 * <p>Build mode keeps untouched hotspots. Normal mode removes every remaining
 * Build hotspot and replaces window placeholders with the selected house
 * decoration.</p>
 */
final class ConstructionHotspotRenderer {

    private static final String WINDOW_SPACE_NAME = "Window space";

    private final Construction construction;

    ConstructionHotspotRenderer(final Construction construction) {
        this.construction = construction;
    }

    void finishRoom(final RoomReference room) {
        if (room == null || construction.isBuildingMode()) {
            return;
        }

        final ConstructionRoomPlacement placement =
                construction.roomPlacement(room);
        final Region region = World.getRegion(
                placement.getRegionId(),
                true
        );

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

                for (final WorldObject object : objects) {
                    if (object == null) {
                        continue;
                    }

                    if (object.getId() == ObjectId.WINDOW_13830) {
                        replaceWindowPlaceholder(object);
                        continue;
                    }

                    removeBuildHotspot(object);
                }
            }
        }
    }

    private void replaceWindowPlaceholder(
            final WorldObject placeholder
    ) {
        final WorldObject window = new WorldObject(placeholder);
        window.setId(windowObjectId());

        World.removeObject(placeholder);
        World.spawnObject(window);
    }

    private void removeBuildHotspot(final WorldObject hotspot) {
        final ObjectDefinitions definitions = hotspot.getDefinitions();
        if (definitions == null) {
            return;
        }

        final boolean furnitureHotspot =
                FurnitureSpace.getSpaceByObjectId(hotspot.getId()) != null;
        final boolean structuralWindowHotspot =
                WINDOW_SPACE_NAME.equals(definitions.getName());

        /*
         * Completed furniture may expose a Build option in some cache
         * definitions. Never use the option text as the cleanup predicate.
         * Only IDs registered by FurnitureSpace, plus the structural window
         * placeholder, are safe to remove here.
         */
        if (!furnitureHotspot && !structuralWindowHotspot) {
            return;
        }

        World.removeObject(hotspot);

        if (structuralWindowHotspot) {
            World.spawnObject(new WorldObject(
                    getWallId(construction.getDecoration()),
                    hotspot.getType(),
                    hotspot.getRotation(),
                    hotspot.getX(),
                    hotspot.getY(),
                    hotspot.getPlane()
            ));
        }
    }

    private int windowObjectId() {
        return switch (construction.getDecoration()) {
            case 0 -> 13099;
            case 1 -> 13091;
            case 2 -> 13005;
            case 3 -> 13112;
            case 4 -> 10816;
            case 5 -> 13117;
            default -> 27083;
        };
    }
}
