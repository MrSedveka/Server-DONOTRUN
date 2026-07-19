package com.zenyte.game.content.skills.construction;

import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.entity.player.SkillConstants;

import java.util.List;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.LARGE_CENTER;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.MEDIUM_CENTER;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.SMALL_CENTER;

/**
 * Pure room lookup and yard-geometry helpers.
 */
final class ConstructionRoomRepository {

    private ConstructionRoomRepository() {
    }

    static int count(final List<RoomReference> references) {
        return references == null ? 1 : references.size();
    }

    static RoomReference find(
            final List<RoomReference> references,
            final int positionX,
            final int positionY,
            final int plane
    ) {
        if (references == null) {
            return null;
        }

        for (final RoomReference reference : references) {
            if (reference != null
                    && reference.getX() == positionX
                    && reference.getY() == positionY
                    && reference.getPlane() == plane) {
                return reference;
            }
        }
        return null;
    }

    static RoomReference find(
            final List<RoomReference> references,
            final Location tile,
            final int allocatedChunkX,
            final int allocatedChunkY,
            final int yardOffset
    ) {
        if (tile == null) {
            return null;
        }

        final int roomX =
                tile.getChunkX() - allocatedChunkX + yardOffset;
        final int roomY =
                tile.getChunkY() - allocatedChunkY + yardOffset;

        return find(references, roomX, roomY, tile.getPlane());
    }

    static int calculateYardSpace(final Player player) {
        final int level = player.getSkills().getLevelForXp(
                SkillConstants.CONSTRUCTION
        );
        return level >= 75
                ? 9
                : 5 + (int) (level / 15.0F);
    }

    static int calculateYardOffset(final int yardSpace) {
        return (10 - yardSpace) / 2;
    }

    static Location calculateCenter(final Player player) {
        return switch (calculateYardSpace(player)) {
            case 5, 6 -> SMALL_CENTER;
            case 7, 8 -> MEDIUM_CENTER;
            default -> LARGE_CENTER;
        };
    }
}
