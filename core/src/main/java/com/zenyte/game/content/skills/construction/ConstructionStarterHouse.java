package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.world.entity.Location;

/**
 * Creates the smallest valid house graph for new or legacy accounts.
 */
final class ConstructionStarterHouse {

    private ConstructionStarterHouse() {
    }

    static void ensurePresent(final Construction construction) {
        if (!construction.getReferences().isEmpty()) {
            return;
        }

        final RoomReference garden = new RoomReference(
                RoomType.GARDEN,
                4,
                4,
                1,
                1
        );

        garden.putFurniture(
                new FurnitureData(
                        FurnitureSpace.CENTREPIECE_SPACE,
                        Furniture.EXIT_PORTAL,
                        new Location(3, 3, 1),
                        10,
                        1
                )
        );

        construction.getReferences().add(garden);
    }
}
