package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.RoomType;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.object.WorldObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Resolves clicked built objects back to their authoritative FurnitureData.
 */
final class ConstructionRemovalService {

    private final Construction construction;

    ConstructionRemovalService(final Construction construction) {
        this.construction = construction;
    }

    boolean remove(
            final RoomReference room,
            final WorldObject object
    ) {
        if (!construction.isBuildingMode()) {
            construction.getPlayer().sendMessage(
                    "You can only remove furniture while in building mode."
            );
            return false;
        }
        if (room == null || object == null) {
            return false;
        }

        final FurnitureData data = resolveFurniture(room, object);
        if (data == null || data.getFurniture() == null) {
            construction.getPlayer().sendMessage(
                    "That furniture could not be identified."
            );
            return false;
        }

        if (data.getFurniture().isStaircase()) {
            removeStaircase(room, data);
            return true;
        }

        final Location spawn = construction.getRelationalSpawnTile();
        construction.refreshObject(room, data, true, true);
        room.removeFurniture(data);

        final Furniture furniture = data.getFurniture();
        if (furniture.isRug() || furniture.getRefreshType() != 0) {
            construction.enterHouse(true, spawn);
        }
        return true;
    }

    static FurnitureData resolveFurniture(
            final RoomReference room,
            final WorldObject object
    ) {
        if (room == null || object == null) {
            return null;
        }

        final List<FurnitureData> idMatches = new ArrayList<>();
        final List<FurnitureData> exactMatches = new ArrayList<>();
        for (final FurnitureData data : room.getFurnitureData()) {
            if (data == null || data.getFurniture() == null) {
                continue;
            }

            final boolean exactLocation = data.getLocation() != null
                    && data.getLocation().getXInChunk() == object.getXInChunk()
                    && data.getLocation().getYInChunk() == object.getYInChunk();
            if (exactLocation) {
                exactMatches.add(data);
            }
            if (data.getFurniture().hasObjectId(object.getId())) {
                idMatches.add(data);
                if (exactLocation) {
                    return data;
                }
            }
        }

        if (idMatches.size() == 1) {
            return idMatches.getFirst();
        }
        if (exactMatches.size() == 1) {
            return exactMatches.getFirst();
        }
        return null;
    }

    private void removeStaircase(
            final RoomReference room,
            final FurnitureData staircase
    ) {
        final Location spawn = construction.getRelationalSpawnTile();
        room.removeFurniture(staircase);

        if (room.getPlane() < 2) {
            final RoomReference above = construction.getReference(
                    room.getX(),
                    room.getY(),
                    room.getPlane() + 1
            );
            removeLinkedStaircase(above, true);
        }
        if (room.getPlane() > 0) {
            final RoomReference below = construction.getReference(
                    room.getX(),
                    room.getY(),
                    room.getPlane() - 1
            );
            removeLinkedStaircase(below, false);
        }

        if (room.getRoom() == RoomType.SKILL_HALL_DS) {
            room.setRoom(RoomType.SKILL_HALL);
        } else if (room.getRoom() == RoomType.QUEST_HALL_DS) {
            room.setRoom(RoomType.QUEST_HALL);
        }

        construction.enterHouse(true, spawn);
    }

    private static void removeLinkedStaircase(
            final RoomReference room,
            final boolean downstairsVariant
    ) {
        if (room == null) {
            return;
        }
        final FurnitureData linked = room.getStaircase();
        if (linked == null || linked.getFurniture() == null) {
            return;
        }
        if (linked.getFurniture().isDownstairsStaircase()
                == downstairsVariant) {
            room.removeFurniture(linked);
            if (room.getRoom() == RoomType.SKILL_HALL_DS) {
                room.setRoom(RoomType.SKILL_HALL);
            } else if (room.getRoom() == RoomType.QUEST_HALL_DS) {
                room.setRoom(RoomType.QUEST_HALL);
            }
        }
    }
}
