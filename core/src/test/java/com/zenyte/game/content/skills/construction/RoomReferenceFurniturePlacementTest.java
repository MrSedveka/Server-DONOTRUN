package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.world.entity.Location;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

final class RoomReferenceFurniturePlacementTest {

    @Test
    void replacesExistingFurnitureInSameLogicalSpace() {
        final RoomReference room = new RoomReference(
                RoomType.GARDEN,
                4,
                4,
                1,
                0
        );

        room.putFurniture(data(
                FurnitureSpace.CENTREPIECE_SPACE,
                Furniture.EXIT_PORTAL
        ));
        room.putFurniture(data(
                FurnitureSpace.CENTREPIECE_SPACE,
                Furniture.POND
        ));

        assertEquals(1, room.getFurnitureCount());
        assertSame(
                Furniture.POND,
                room.getFurniture(
                        FurnitureSpace.CENTREPIECE_SPACE
                ).getFurniture()
        );
    }

    @Test
    void preservesIndependentFurnitureSpaces() {
        final RoomReference room = new RoomReference(
                RoomType.GARDEN,
                4,
                4,
                1,
                0
        );

        room.putFurniture(data(
                FurnitureSpace.CENTREPIECE_SPACE,
                Furniture.EXIT_PORTAL
        ));
        room.putFurniture(data(
                FurnitureSpace.TIP_JAR_SPACE,
                Furniture.TIP_JAR
        ));

        assertEquals(2, room.getFurnitureCount());
        assertSame(
                Furniture.EXIT_PORTAL,
                room.getFurniture(
                        FurnitureSpace.CENTREPIECE_SPACE
                ).getFurniture()
        );
        assertSame(
                Furniture.TIP_JAR,
                room.getFurniture(
                        FurnitureSpace.TIP_JAR_SPACE
                ).getFurniture()
        );
    }

    private static FurnitureData data(
            final FurnitureSpace space,
            final Furniture furniture
    ) {
        return new FurnitureData(
                space,
                furniture,
                new Location(3, 3, 1),
                10,
                0
        );
    }
}