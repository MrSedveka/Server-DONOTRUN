package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity._Location;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

final class ConstructionRoomPlacementTest {

    @Test
    void appliesYardOffsetToDestinationChunk() {
        final RoomReference room = new RoomReference(
                RoomType.PARLOUR,
                4,
                3,
                1,
                0
        );

        final ConstructionRoomPlacement placement =
                ConstructionRoomPlacement.forRoom(
                        100,
                        200,
                        2,
                        room
                );

        assertEquals(102, placement.getChunkX());
        assertEquals(201, placement.getChunkY());
        assertEquals(816, placement.getWorldX());
        assertEquals(1608, placement.getWorldY());
        assertEquals(1, placement.getPlane());
    }

    @Test
    void derivesRegionAndRegionLocalCoordinatesFromWorldOrigin() {
        final RoomReference room = new RoomReference(
                RoomType.KITCHEN,
                4,
                3,
                1,
                0
        );

        final ConstructionRoomPlacement placement =
                ConstructionRoomPlacement.forRoom(
                        100,
                        200,
                        2,
                        room
                );

        assertEquals(
                _Location.getRegionId(816, 1608),
                placement.getRegionId()
        );
        assertEquals(816 & 63, placement.getRegionLocalX());
        assertEquals(1608 & 63, placement.getRegionLocalY());
        assertEquals((816 & 63) + 7, placement.regionX(7));
        assertEquals((1608 & 63) + 6, placement.regionY(6));
    }

    @Test
    void convertsRoomLocalFurnitureLocationToWorldTile() {
        final RoomReference room = new RoomReference(
                RoomType.DINING_ROOM,
                5,
                4,
                1,
                0
        );

        final ConstructionRoomPlacement placement =
                ConstructionRoomPlacement.forRoom(
                        100,
                        200,
                        2,
                        room
                );

        final Location world = placement.toWorld(
                new Location(3, 6, 1)
        );

        assertEquals((103 << 3) + 3, world.getX());
        assertEquals((202 << 3) + 6, world.getY());
        assertEquals(1, world.getPlane());
    }

    @Test
    void rejectsCoordinatesOutsideOneRoomChunk() {
        final RoomReference room = new RoomReference(
                RoomType.WORKSHOP,
                4,
                4,
                1,
                0
        );

        final ConstructionRoomPlacement placement =
                ConstructionRoomPlacement.forRoom(
                        100,
                        200,
                        2,
                        room
                );

        assertThrows(
                IllegalArgumentException.class,
                () -> placement.toWorld(8, 0, 1)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> placement.regionY(-1)
        );
    }
}