package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.item.Item;
import com.zenyte.game.model.ui.InterfacePosition;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.entity.player.SkillConstants;
import com.zenyte.game.world.object.WorldObject;
import com.zenyte.plugins.dialogue.PlainChat;
import com.zenyte.plugins.dialogue.RoomCreationD;
import com.zenyte.plugins.dialogue.RoomRemovingD;

/**
 * Handles room-selection, room-purchase, and room-linking workflows.
 */
final class ConstructionRoomService {

    private static final int COINS = 995;

    private final Construction construction;

    ConstructionRoomService(final Construction construction) {
        this.construction = construction;
    }

    void removeRoom(final RoomReference reference) {
        construction.getReferences().remove(reference);
        construction.enterHouse(
                true,
                construction.getRelationalSpawnTile()
        );
    }

    void sendRoomCreationMenu(final WorldObject object) {
        final Player player = construction.getPlayer();
        final int xInChunk = player.getLocation().getXInChunk();
        final int yInChunk = player.getLocation().getYInChunk();

        int roomX = player.getLocation().getChunkX()
                - construction.getChunkX()
                + construction.getYardOffset();
        int roomY = player.getLocation().getChunkY()
                - construction.getChunkY()
                + construction.getYardOffset();

        if (xInChunk == 7) {
            roomX += 1;
        } else if (xInChunk == 0) {
            roomX -= 1;
        } else if (yInChunk == 7) {
            roomY += 1;
        } else if (yInChunk == 0) {
            roomY -= 1;
        }

        final RoomReference reference = construction.getReference(
                roomX,
                roomY,
                object.getPlane()
        );

        if (reference != null) {
            player.getDialogueManager().start(
                    new RoomRemovingD(player, reference)
            );
            return;
        }

        if (object.getPlane() == 2) {
            final RoomReference bottomReference =
                    construction.getReference(roomX, roomY, 1);
            final RoomType bottomRoom = bottomReference == null
                    ? null
                    : bottomReference.getRoom();

            if (bottomReference == null
                    || bottomRoom == RoomType.GARDEN
                    || bottomRoom == RoomType.FORMAL_GARDEN
                    || bottomRoom == RoomType.SUPERIOR_GARDEN
                    || bottomRoom == RoomType.MENAGERIE_OUTDOORS) {
                player.sendMessage(
                        "You can't build a room that would have no room to support it."
                );
                return;
            }
        }

        player.getInterfaceHandler().sendInterface(
                InterfacePosition.CENTRAL,
                212
        );
        player.getTemporaryAttributes().put(
                "RoomCreation",
                new int[]{roomX, roomY, object.getPlane()}
        );
        player.setCloseInterfacesEvent(
                () -> player.getTemporaryAttributes().remove("RoomCreation")
        );
    }

    void createRoom(final RoomReference reference) {
        final Player player = construction.getPlayer();
        final Location location = new Location(
                player.getLocation().getXInRegion(),
                player.getLocation().getYInRegion(),
                player.getPlane()
        );

        construction.getReferences().add(reference);
        linkHallStaircase(reference);

        player.getInventory().deleteItem(
                new Item(COINS, reference.getRoom().getPrice())
        );
        player.getPacketDispatcher().sendComponentText(
                370,
                16,
                "Number of rooms: " + construction.getAmountOfRooms()
        );
        player.getTemporaryAttributes().remove("CreatingRoom");

        final Object savedYard =
                player.getTemporaryAttributes().get("yard");
        if (savedYard instanceof Integer) {
            final int yard = (int) savedYard;
            final int currentOffset =
                    ConstructionRoomRepository.calculateYardOffset(
                            ConstructionRoomRepository.calculateYardSpace(
                                    player
                            )
                    );
            if (yard != currentOffset) {
                final int offset = yard - currentOffset;
                location.moveLocation(offset * 8, offset * 8, 0);
            }
        }

        construction.enterHouse(
                true,
                construction.getRelationalSpawnTile()
        );
    }

    void createRoom(final int slot) {
        final Player player = construction.getPlayer();
        final RoomType[] rooms = RoomType.VALUES;
        final Object locationValue =
                player.getTemporaryAttributes().get("RoomCreation");
        final RoomType room = RoomType.getRoomBySlot(slot);

        if (!(locationValue instanceof int[])) {
            return;
        }

        final int[] location = (int[]) locationValue;
        if (slot - 1 > rooms.length || room == null) {
            return;
        }

        final int[] offsetLocation = {
                location[0] - construction.getYardOffset(),
                location[1] - construction.getYardOffset()
        };

        if (offsetLocation[0] < 0
                || offsetLocation[1] < 0
                || offsetLocation[0] > construction.getYardSpace()
                || offsetLocation[1] > construction.getYardSpace()) {
            player.sendMessage("You can't place a room here.");
            player.getInterfaceHandler().closeInterface(
                    InterfacePosition.CENTRAL
            );
            return;
        }

        if (!isAllowedOnPlane(room, player.getPlane())) {
            player.getInterfaceHandler().closeInterface(
                    InterfacePosition.CENTRAL
            );
            final String message = player.getPlane() == 0
                    ? "This room can only be built on the ground."
                    : "This room can only be built at the bottom.";
            player.getDialogueManager().start(
                    new PlainChat(player, message)
            );
            return;
        }

        if (player.getSkills().getLevel(SkillConstants.CONSTRUCTION)
                < room.getLevel()) {
            player.getDialogueManager().start(
                    new PlainChat(
                            player,
                            "You need a Construction level of "
                                    + room.getLevel()
                                    + " to build that room."
                    )
            );
            player.getInterfaceHandler().closeInterface(
                    InterfacePosition.CENTRAL
            );
            return;
        }

        if (player.getInventory().getAmountOf(COINS) < room.getPrice()) {
            player.sendMessage("You can't afford to build that room.");
            return;
        }

        player.getInterfaceHandler().closeInterface(
                InterfacePosition.CENTRAL
        );
        player.getDialogueManager().start(
                new RoomCreationD(
                        player,
                        new RoomReference(
                                room,
                                location[0],
                                location[1],
                                location[2],
                                0
                        )
                )
        );
    }

    private void linkHallStaircase(final RoomReference reference) {
        final RoomType room = reference.getRoom();
        if (room != RoomType.SKILL_HALL
                && room != RoomType.QUEST_HALL
                && room != RoomType.SKILL_HALL_DS
                && room != RoomType.QUEST_HALL_DS) {
            return;
        }

        if (reference.getPlane() != 1) {
            return;
        }

        final RoomReference below = construction.getReference(
                reference.getX(),
                reference.getY(),
                reference.getPlane() - 1
        );
        if (below == null
                || below.getRotation() != reference.getRotation()) {
            return;
        }

        final RoomType belowRoom = below.getRoom();
        if (belowRoom != RoomType.SKILL_HALL
                && belowRoom != RoomType.QUEST_HALL) {
            return;
        }

        final FurnitureData staircase = below.getStaircase();
        if (staircase == null) {
            return;
        }

        reference.setRoom(
                room == RoomType.SKILL_HALL
                        ? RoomType.SKILL_HALL_DS
                        : RoomType.QUEST_HALL_DS
        );

        final FurnitureSpace space =
                room == RoomType.QUEST_HALL
                        ? FurnitureSpace.QUEST_HALL_STAIRCASE_DS
                        : FurnitureSpace.SKILL_HALL_STAIRCASE_DS;

        final String furnitureName =
                staircase.getFurniture().name() + "_DS";

        reference.putFurniture(
                new FurnitureData(
                        space,
                        Furniture.valueOf(Furniture.class, furnitureName),
                        new Location(
                                staircase.getLocation().getX(),
                                staircase.getLocation().getY(),
                                staircase.getLocation().getPlane() + 1
                        ),
                        staircase.getType(),
                        staircase.getRotation()
                )
        );
    }

    private static boolean isAllowedOnPlane(
            final RoomType room,
            final int playerPlane
    ) {
        if (playerPlane == 0) {
            return room != RoomType.FORMAL_GARDEN
                    && room != RoomType.GARDEN
                    && room != RoomType.MENAGERIE_OUTDOORS
                    && room != RoomType.SUPERIOR_GARDEN;
        }

        return room != RoomType.DUNGEON_CORRIDOR
                && room != RoomType.DUNGEON_JUNCTION
                && room != RoomType.DUNGEON_STAIRS_ROOM
                && room != RoomType.OUBLIETTE;
    }
}
