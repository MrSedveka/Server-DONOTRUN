package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.entity.player.SkillConstants;

/**
 * Read-only server-side validation for a furniture build request.
 */
final class ConstructionBuildValidator {

    private final Construction construction;

    ConstructionBuildValidator(final Construction construction) {
        this.construction = construction;
    }

    ConstructionBuildResult validate(
            final RoomReference room,
            final FurnitureData data
    ) {
        final Player player = construction.getPlayer();
        if (player == null || room == null || data == null
                || data.getFurniture() == null || data.getSpace() == null) {
            return ConstructionBuildResult.failure(
                    "That furniture cannot be built right now."
            );
        }
        if (!construction.isHouseActive()
                || !construction.isBuildingMode()) {
            return ConstructionBuildResult.failure(
                    "You can only build furniture while in building mode."
            );
        }

        final Furniture furniture = data.getFurniture();
        if (player.getSkills().getLevel(SkillConstants.CONSTRUCTION)
                < furniture.getLevel()) {
            return ConstructionBuildResult.failure(
                    "You need a Construction level of "
                            + furniture.getLevel() + " to build that."
            );
        }

        if (room.getFurniture(data.getSpace()) != null) {
            return ConstructionBuildResult.failure(
                    "There is already something built in that space."
            );
        }

        return ConstructionBuildRequirements.from(furniture).validate(
                player.getInventory()::getAmountOf
        );
    }
}
