package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.object.WorldObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

final class ConstructionRemovalResolverTest {

    @Test
    void resolvesAUniqueBuiltObjectId() {
        final RoomReference room = room();
        final FurnitureData chair = data(
                FurnitureSpace.CHAIR_SPACE1,
                Furniture.MAHOGANY_ARMCHAIR,
                2,
                3
        );
        room.putFurniture(chair);

        final WorldObject clicked = new WorldObject(
                Furniture.MAHOGANY_ARMCHAIR.getObjectId(),
                10,
                0,
                new Location(2, 3, 1)
        );

        assertSame(
                chair,
                ConstructionRemovalService.resolveFurniture(room, clicked)
        );
    }

    @Test
    void resolvesAnyPieceOfMultiObjectFurnitureById() {
        final RoomReference room = room();
        final FurnitureData rug = data(
                FurnitureSpace.RUG_SPACE,
                Furniture.OPULENT_RUG,
                3,
                3
        );
        room.putFurniture(rug);

        final int[] ids = Furniture.OPULENT_RUG.getObjectIds();
        final WorldObject clicked = new WorldObject(
                ids[ids.length - 1],
                22,
                0,
                new Location(5, 5, 1)
        );

        assertSame(
                rug,
                ConstructionRemovalService.resolveFurniture(room, clicked)
        );
    }

    @Test
    void ambiguousUnknownObjectIsNotRemoved() {
        final RoomReference room = room();
        room.putFurniture(data(
                FurnitureSpace.CHAIR_SPACE1,
                Furniture.MAHOGANY_ARMCHAIR,
                2,
                3
        ));
        room.putFurniture(data(
                FurnitureSpace.CHAIR_SPACE2,
                Furniture.TEAK_ARMCHAIR,
                4,
                3
        ));

        final WorldObject clicked = new WorldObject(
                999999,
                10,
                0,
                new Location(7, 7, 1)
        );

        assertNull(
                ConstructionRemovalService.resolveFurniture(room, clicked)
        );
    }

    private static RoomReference room() {
        return new RoomReference(RoomType.PARLOUR, 4, 4, 1, 0);
    }

    private static FurnitureData data(
            final FurnitureSpace space,
            final Furniture furniture,
            final int x,
            final int y
    ) {
        return new FurnitureData(
                space,
                furniture,
                new Location(x, y, 1),
                10,
                0
        );
    }
}
