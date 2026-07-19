package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.item.Item;
import com.zenyte.game.world.entity.player.container.impl.Inventory;

import java.util.List;

/**
 * Revalidates and removes all configured consumable build materials once.
 */
final class ConstructionBuildTransaction {

    ConstructionBuildResult consume(
            final Inventory inventory,
            final Furniture furniture
    ) {
        if (inventory == null || furniture == null) {
            return ConstructionBuildResult.failure(
                    "That furniture cannot be built right now."
            );
        }

        final ConstructionBuildRequirements requirements =
                ConstructionBuildRequirements.from(furniture);
        final ConstructionBuildResult validation = requirements.validate(
                inventory::getAmountOf
        );
        if (!validation.isSuccessful()) {
            return validation;
        }

        final List<Item> plan = requirements.createConsumptionPlan(
                inventory::getAmountOf
        );
        for (final Item item : plan) {
            inventory.deleteItem(item);
        }
        return ConstructionBuildResult.success();
    }
}
