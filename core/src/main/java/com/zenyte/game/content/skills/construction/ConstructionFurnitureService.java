package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.content.skills.construction.dialogue.BuildStaircaseD;
import com.zenyte.game.item.Item;
import com.zenyte.game.model.ui.InterfacePosition;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.object.WorldObject;
import mgi.types.config.items.ItemDefinitions;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles furniture menus, furniture placement, and staircase construction.
 */
final class ConstructionFurnitureService {

    private final Construction construction;

    ConstructionFurnitureService(final Construction construction) {
        this.construction = construction;
    }

    void buildFurniture(final int slot) {
        final Player player = construction.getPlayer();
        final Object value =
                player.getTemporaryAttributes().get("FurnitureSpace");

        if (!(value instanceof Object[])) {
            return;
        }

        final Object[] data = (Object[]) value;
        final Location hotspot = (Location) data[4];
        final int roomX = hotspot.getChunkX()
                - construction.getChunkX()
                + construction.getYardOffset();
        final int roomY = hotspot.getChunkY()
                - construction.getChunkY()
                + construction.getYardOffset();

        final RoomReference reference = construction.getReference(
                roomX,
                roomY,
                player.getPlane()
        );
        if (reference == null) {
            player.sendMessage(
                    "Unable to resolve the room for this furniture hotspot."
            );
            player.getInterfaceHandler().closeInterface(
                    InterfacePosition.CENTRAL
            );
            return;
        }

        final Location chunkCoordinates = (Location) data[1];
        final Location objectCoordinates =
                construction.roomPlacement(reference)
                        .toWorld(chunkCoordinates);
        final FurnitureSpace space = (FurnitureSpace) data[0];
        final int type = (int) data[2];
        final int rotation = (int) data[3];

        player.getInterfaceHandler().closeInterface(
                InterfacePosition.CENTRAL
        );

        if (slot < 0 || slot >= space.getFurnitures().length) {
            return;
        }

        final Furniture furniture = space.getFurnitures()[slot];
        final WorldObject object = new WorldObject(
                furniture.getObjectId(),
                type,
                rotation,
                objectCoordinates
        );
        final FurnitureData furnitureData = new FurnitureData(
                space,
                furniture,
                chunkCoordinates,
                type,
                rotation
        );

        if (player.getPlane() >= 1
                && (space == FurnitureSpace.QUEST_HALL_STAIRCASE
                || space == FurnitureSpace.SKILL_HALL_STAIRCASE)) {
            player.getTemporaryAttributes().put(
                    "constStaircase",
                    object
            );
            player.getTemporaryAttributes().put(
                    "constReference",
                    reference
            );
            player.getTemporaryAttributes().put("constSlot", slot);
            player.getTemporaryAttributes().put(
                    "constFurnData",
                    furnitureData
            );
            player.getDialogueManager().start(
                    new BuildStaircaseD(
                            player,
                            object,
                            reference,
                            furnitureData,
                            slot
                    )
            );
            return;
        }

        startFurnitureBuild(
                object,
                furnitureData,
                reference,
                space
        );
    }

    void buildStaircase(
            final boolean up,
            final WorldObject object,
            final RoomReference reference,
            final FurnitureData furnitureData,
            final int slotId
    ) {
        if (object == null
                || reference == null
                || furnitureData == null) {
            return;
        }

        if (up) {
            buildUpStaircase(object, reference, furnitureData);
            return;
        }

        buildDownStaircase(
                object,
                reference,
                furnitureData,
                slotId
        );
    }

    void removeStaircase(
            final RoomReference reference,
            final WorldObject object
    ) {
        construction.removalService().remove(reference, object);
    }

    void sendFurnitureCreationMenu(final WorldObject object) {
        final Player player = construction.getPlayer();
        final FurnitureSpace space =
                FurnitureSpace.getSpaceByObject(object);

        if (space == null) {
            player.sendMessage("SPACE IS NULL: " + object.getId());
            return;
        }

        player.getInterfaceHandler().sendInterface(
                InterfacePosition.CENTRAL,
                458
        );

        final List<String> arguments = new ArrayList<>();
        for (final Furniture furniture : space.getFurnitures()) {
            final StringBuilder materials = new StringBuilder()
                    .append(
                            ItemDefinitions.get(furniture.getItemId())
                                    .getName()
                    )
                    .append('|');

            for (final Item item : furniture.getMaterials()) {
                if (item == null) {
                    continue;
                }

                materials.append(item.getDefinitions().getName())
                        .append(": ")
                        .append(item.getAmount())
                        .append("<br>");
            }

            arguments.add(materials.toString());
        }

        for (int index = 0;
             index < space.getFurnitures().length;
             index++) {
            final Furniture furniture =
                    space.getFurnitures()[index];
            player.getPacketDispatcher().sendClientScript(
                    1404,
                    index + 1,
                    furniture.getItemId(),
                    furniture.getLevel(),
                    arguments.get(index),
                    1
            );
        }

        player.getPacketDispatcher().sendClientScript(
                1406,
                space.getFurnitures().length,
                0
        );

        player.getTemporaryAttributes().put(
                "FurnitureSpace",
                new Object[]{
                        space,
                        new Location(
                                object.getXInChunk(),
                                object.getYInChunk(),
                                object.getPlane()
                        ),
                        object.getType(),
                        object.getRotation(),
                        object
                }
        );
    }

    private void startFurnitureBuild(
            final WorldObject object,
            final FurnitureData data,
            final RoomReference reference,
            final FurnitureSpace space
    ) {
        construction.buildService().start(
                object,
                data,
                reference,
                () -> completeFurnitureBuild(
                        object,
                        data,
                        reference,
                        space
                )
        );
    }

    private void completeFurnitureBuild(
            final WorldObject object,
            final FurnitureData data,
            final RoomReference reference,
            final FurnitureSpace space
    ) {
        reference.putFurniture(data);
        construction.refreshObject(
                reference,
                data,
                false,
                true
        );

        if (space == FurnitureSpace.QUEST_RUG_SPACE
                || space == FurnitureSpace.SKILL_RUG_SPACE) {
            construction.enterHouse(
                    true,
                    construction.getRelationalSpawnTile()
            );
        }
    }

    private void buildUpStaircase(
            final WorldObject object,
            final RoomReference reference,
            final FurnitureData furnitureData
    ) {
        final RoomReference above = construction.getReference(
                reference.getX(),
                reference.getY(),
                reference.getPlane() + 1
        );

        if (above != null
                && (!above.getRoom().isHall()
                || reference.getRotation() != above.getRotation())) {
            construction.getPlayer().sendMessage(
                    "You cannot connect stairs to the room above."
            );
            return;
        }

        construction.buildService().start(
                object,
                furnitureData,
                reference,
                () -> {
                    reference.putFurniture(furnitureData);
                    construction.enterHouse(
                            true,
                            construction.getRelationalSpawnTile()
                    );
                }
        );
    }

    private void buildDownStaircase(
            final WorldObject object,
            final RoomReference reference,
            final FurnitureData furnitureData,
            final int slotId
    ) {
        final RoomReference below = construction.getReference(
                reference.getX(),
                reference.getY(),
                reference.getPlane() - 1
        );

        if (below != null
                && ((!below.getRoom().isHall()
                && below.getRoom() != RoomType.DUNGEON_STAIRS_ROOM)
                || reference.getRotation() != below.getRotation())) {
            construction.getPlayer().sendMessage(
                    "You cannot connect stairs to the room below."
            );
            return;
        }

        final RoomType downstairsRoom = switch (reference.getRoom()) {
            case SKILL_HALL -> RoomType.SKILL_HALL_DS;
            case QUEST_HALL -> RoomType.QUEST_HALL_DS;
            default -> null;
        };
        if (downstairsRoom == null) {
            return;
        }

        final FurnitureSpace downstairsSpace =
                downstairsRoom == RoomType.SKILL_HALL_DS
                        ? FurnitureSpace.SKILL_HALL_STAIRCASE_DS
                        : FurnitureSpace.QUEST_HALL_STAIRCASE_DS;

        if (slotId < 0
                || slotId >= downstairsSpace.getFurnitures().length) {
            return;
        }

        final FurnitureData downstairsData = new FurnitureData(
                downstairsSpace,
                downstairsSpace.getFurnitures()[slotId],
                furnitureData.getLocation(),
                furnitureData.getType(),
                furnitureData.getRotation()
        );

        construction.buildService().start(
                object,
                downstairsData,
                reference,
                () -> {
                    reference.setRoom(downstairsRoom);
                    reference.putFurniture(downstairsData);
                    construction.enterHouse(
                            true,
                            construction.getRelationalSpawnTile()
                    );
                }
        );
    }
}
