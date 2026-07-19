package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.content.skills.construction.constants.House;
import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.world.entity.Location;
import mgi.types.config.items.ItemDefinitions;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

final class ConstructionPersistenceTest {

    private static final int ITEM_DEFINITION_CAPACITY = 65_535;

    private static Field itemDefinitionsField;
    private static ItemDefinitions[] originalItemDefinitions;

    /*
     * Construction eagerly creates the costume-room storage objects. Some of
     * their enum display containers consult ItemDefinitions during static
     * initialization, while the isolated Gradle test worker does not load the
     * game cache.
     *
     * An empty definition table is enough for this persistence unit test:
     * ItemContainer treats missing entries as ordinary non-stackable items.
     */
    @BeforeAll
    static void installMinimalItemDefinitionTable() throws ReflectiveOperationException {
        itemDefinitionsField = ItemDefinitions.class.getDeclaredField("definitions");
        itemDefinitionsField.setAccessible(true);

        originalItemDefinitions =
                (ItemDefinitions[]) itemDefinitionsField.get(null);

        if (originalItemDefinitions == null) {
            itemDefinitionsField.set(
                    null,
                    new ItemDefinitions[ITEM_DEFINITION_CAPACITY]
            );
        }
    }

    @AfterAll
    static void restoreItemDefinitionTable() throws IllegalAccessException {
        if (itemDefinitionsField != null) {
            itemDefinitionsField.set(null, originalItemDefinitions);
        }
    }

    @Test
    void copyConstructorPreservesPersistentHouseState() {
        final Construction saved = createSavedConstruction();

        final Construction loaded = new Construction(null, saved);

        assertSame(House.YANILLE, loaded.getHouse());
        assertEquals(3, loaded.getDecoration());
        assertEquals(250_000, loaded.getServantsCash());
        assertEquals(50_000L, loaded.getTipJar().getAmount());
        assertEquals(1, loaded.getDisplayJars().size());
        assertEquals(12007, loaded.getDisplayJars().getFirst());
        assertEquals(1, loaded.getReferences().size());

        final RoomReference room = loaded.getReferences().getFirst();
        assertSame(RoomType.GARDEN, room.getRoom());
        assertEquals(4, room.getX());
        assertEquals(4, room.getY());
        assertEquals(1, room.getPlane());
        assertEquals(1, room.getRotation());
        assertEquals(1, room.getFurnitureData().size());

        final FurnitureData furniture = room.getFurnitureData().getFirst();
        assertSame(FurnitureSpace.CENTREPIECE_SPACE, furniture.getSpace());
        assertSame(Furniture.EXIT_PORTAL, furniture.getFurniture());
        assertEquals(3, furniture.getLocation().getX());
        assertEquals(3, furniture.getLocation().getY());
        assertEquals(1, furniture.getLocation().getPlane());
        assertEquals(10, furniture.getType());
        assertEquals(1, furniture.getRotation());
    }

    @Test
    void copiedRoomsAndFurnitureDoNotShareMutableState() {
        final Construction saved = createSavedConstruction();
        final Construction loaded = new Construction(null, saved);

        final RoomReference savedRoom = saved.getReferences().getFirst();
        final RoomReference loadedRoom = loaded.getReferences().getFirst();
        final FurnitureData savedFurniture =
                savedRoom.getFurnitureData().getFirst();
        final FurnitureData loadedFurniture =
                loadedRoom.getFurnitureData().getFirst();

        assertNotSame(savedRoom, loadedRoom);
        assertNotSame(savedFurniture, loadedFurniture);
        assertNotSame(
                savedFurniture.getLocation(),
                loadedFurniture.getLocation()
        );

        savedRoom.setX(7);
        savedFurniture.getLocation().setLocation(6, 6, 1);
        saved.getReferences().clear();

        assertEquals(1, loaded.getReferences().size());
        assertEquals(4, loadedRoom.getX());
        assertEquals(3, loadedFurniture.getLocation().getX());
        assertEquals(3, loadedFurniture.getLocation().getY());
        assertEquals(1, loadedFurniture.getLocation().getPlane());
    }

    @Test
    void setFieldsIsIdempotent() {
        final Construction saved = createSavedConstruction();
        final Construction loaded = new Construction(null);

        loaded.setFields(saved);
        loaded.setFields(saved);

        assertEquals(1, loaded.getReferences().size());
        assertEquals(
                1,
                loaded.getReferences()
                        .getFirst()
                        .getFurnitureData()
                        .size()
        );
        assertEquals(1, loaded.getDisplayJars().size());
    }

    @Test
    void nullSavedStateRestoresCleanDefaults() {
        final Construction loaded = createSavedConstruction();

        loaded.setFields(null);

        assertSame(House.RIMMINGTON, loaded.getHouse());
        assertEquals(0, loaded.getDecoration());
        assertEquals(0, loaded.getServantsCash());
        assertEquals(0L, loaded.getTipJar().getAmount());
        assertFalse(loaded.getTipJar().isBankCoinsOnLogout());
        assertEquals(0, loaded.getReferences().size());
        assertEquals(0, loaded.getDisplayJars().size());
    }

    @Test
    void copyConstructorDoesNotRestoreRuntimeDynamicRegionState() {
        final Construction saved = createSavedConstruction();
        saved.setBuildingMode(true);
        saved.setRenderDoorsOpen(true);
        saved.setTeleportInside(true);

        final Construction loaded = new Construction(null, saved);

        assertFalse(loaded.isBuildingMode());
        assertFalse(loaded.isRenderDoorsOpen());
        assertFalse(loaded.isTeleportInside());
        assertEquals(0, loaded.getChunkX());
        assertEquals(0, loaded.getChunkY());
        assertEquals(0, loaded.getYardSpace());
        assertEquals(0, loaded.getYardOffset());
    }

    private static Construction createSavedConstruction() {
        final Construction construction = new Construction(null);
        construction.setHouse(House.YANILLE);
        construction.setDecoration(3);
        construction.setServantsCash(250_000);
        construction.getTipJar().setAmount(50_000L);
        construction.getTipJar().setBankCoinsOnLogout(true);
        construction.getDisplayJars().add(12007);

        final RoomReference garden = new RoomReference(
                RoomType.GARDEN,
                4,
                4,
                1,
                1
        );
        garden.getFurnitureData().add(new FurnitureData(
                FurnitureSpace.CENTREPIECE_SPACE,
                Furniture.EXIT_PORTAL,
                new Location(3, 3, 1),
                10,
                1
        ));
        construction.getReferences().add(garden);
        return construction;
    }
}