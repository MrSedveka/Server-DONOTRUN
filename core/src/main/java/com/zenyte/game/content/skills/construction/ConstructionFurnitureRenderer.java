package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;

/**
 * Coordinates persistent furniture restoration and live object refreshes.
 *
 * <p>Object replacement and hotspot cleanup are intentionally delegated to
 * separate renderers so this class contains no region-scanning implementation.</p>
 */
final class ConstructionFurnitureRenderer {

    private final Construction construction;
    private final ConstructionFurnitureObjectRenderer objectRenderer;
    private final ConstructionHotspotRenderer hotspotRenderer;

    ConstructionFurnitureRenderer(final Construction construction) {
        this.construction = construction;
        this.objectRenderer =
                new ConstructionFurnitureObjectRenderer(construction);
        this.hotspotRenderer =
                new ConstructionHotspotRenderer(construction);
    }

    void fillRooms() {
        for (final RoomReference room : construction.getReferences()) {
            if (room == null) {
                continue;
            }

            for (final FurnitureData furniture : room.getFurnitureData()) {
                if (furniture != null) {
                    objectRenderer.refresh(
                            room,
                            furniture,
                            false,
                            false
                    );
                }
            }

            hotspotRenderer.finishRoom(room);
        }
    }

    void refreshObject(
            final RoomReference room,
            final FurnitureData data,
            final boolean remove,
            final boolean adjustingFurniture
    ) {
        if (room == null
                || data == null
                || data.getSpace() == null
                || data.getFurniture() == null) {
            return;
        }

        final int refreshType = objectRenderer.refresh(
                room,
                data,
                remove,
                adjustingFurniture
        );

        if (!adjustingFurniture || remove) {
            return;
        }

        applyRefreshType(room, refreshType);
    }

    private void applyRefreshType(
            final RoomReference room,
            final int refreshType
    ) {
        if (refreshType == 1) {
            refreshRoomFurniture(room);
            return;
        }

        if (refreshType == 2) {
            construction.enterHouse(
                    construction.isBuildingMode(),
                    construction.getRelationalSpawnTile()
            );
        }
    }

    private void refreshRoomFurniture(final RoomReference room) {
        for (final FurnitureData furniture : room.getFurnitureData()) {
            if (furniture != null) {
                objectRenderer.refresh(
                        room,
                        furniture,
                        false,
                        false
                );
            }
        }

        hotspotRenderer.finishRoom(room);
    }
}
