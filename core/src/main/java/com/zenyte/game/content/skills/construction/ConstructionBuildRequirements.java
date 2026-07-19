package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.item.Item;
import mgi.types.config.items.ItemDefinitions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.NAILS;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.WATERING_CAN;

/**
 * Immutable, aggregated inventory requirements for one furniture definition.
 */
final class ConstructionBuildRequirements {

    private final Map<Integer, Integer> consumables;
    private final Map<Integer, Integer> reusableTools;
    private final int nailCount;

    private ConstructionBuildRequirements(
            final Map<Integer, Integer> consumables,
            final Map<Integer, Integer> reusableTools,
            final int nailCount
    ) {
        this.consumables = Collections.unmodifiableMap(consumables);
        this.reusableTools = Collections.unmodifiableMap(reusableTools);
        this.nailCount = nailCount;
    }

    static ConstructionBuildRequirements from(final Furniture furniture) {
        final Map<Integer, Integer> consumables = new LinkedHashMap<>();
        final Map<Integer, Integer> reusableTools = new LinkedHashMap<>();
        int nails = 0;

        if (furniture != null) {
            for (final Item material : furniture.getMaterials()) {
                if (material == null || material.getAmount() <= 0) {
                    continue;
                }
                if (ConstructionConstants.isNail(material.getId())) {
                    nails += material.getAmount();
                } else if (material.getId() == WATERING_CAN.getId()) {
                    reusableTools.merge(
                            material.getId(),
                            material.getAmount(),
                            Integer::sum
                    );
                } else {
                    consumables.merge(
                            material.getId(),
                            material.getAmount(),
                            Integer::sum
                    );
                }
            }
        }

        return new ConstructionBuildRequirements(
                consumables,
                reusableTools,
                nails
        );
    }

    ConstructionBuildResult validate(final IntUnaryOperator amountLookup) {
        for (final Map.Entry<Integer, Integer> requirement
                : reusableTools.entrySet()) {
            final int available = Math.max(
                    amountLookup.applyAsInt(requirement.getKey()),
                    0
            );
            if (available < requirement.getValue()) {
                return missingItem(
                        requirement.getKey(),
                        requirement.getValue() - available,
                        true
                );
            }
        }

        for (final Map.Entry<Integer, Integer> requirement
                : consumables.entrySet()) {
            final int available = Math.max(
                    amountLookup.applyAsInt(requirement.getKey()),
                    0
            );
            if (available < requirement.getValue()) {
                return missingItem(
                        requirement.getKey(),
                        requirement.getValue() - available,
                        false
                );
            }
        }

        if (nailCount > 0) {
            long availableNails = 0;
            for (final int nailId : NAILS) {
                availableNails += Math.max(
                        amountLookup.applyAsInt(nailId),
                        0
                );
            }
            if (availableNails < nailCount) {
                return ConstructionBuildResult.failure(
                        "You need " + (nailCount - availableNails)
                                + " more nail"
                                + (nailCount - availableNails == 1 ? "" : "s")
                                + " to build that."
                );
            }
        }

        return ConstructionBuildResult.success();
    }

    List<Item> createConsumptionPlan(
            final IntUnaryOperator amountLookup
    ) {
        final List<Item> plan = new ArrayList<>();
        for (final Map.Entry<Integer, Integer> requirement
                : consumables.entrySet()) {
            plan.add(new Item(
                    requirement.getKey(),
                    requirement.getValue()
            ));
        }

        int remainingNails = nailCount;
        for (final int nailId : NAILS) {
            if (remainingNails <= 0) {
                break;
            }
            final int available = Math.max(
                    amountLookup.applyAsInt(nailId),
                    0
            );
            final int amount = Math.min(available, remainingNails);
            if (amount > 0) {
                plan.add(new Item(nailId, amount));
                remainingNails -= amount;
            }
        }
        return plan;
    }

    Map<Integer, Integer> getConsumables() {
        return consumables;
    }

    Map<Integer, Integer> getReusableTools() {
        return reusableTools;
    }

    int getNailCount() {
        return nailCount;
    }

    private static ConstructionBuildResult missingItem(
            final int itemId,
            final int amount,
            final boolean reusable
    ) {
        final String name = itemName(itemId);
        if (reusable && amount == 1) {
            return ConstructionBuildResult.failure(
                    "You need a " + name + " to build that."
            );
        }
        return ConstructionBuildResult.failure(
                "You need " + amount + " more " + name
                        + (amount == 1 ? "" : "s") + " to build that."
        );
    }

    private static String itemName(final int itemId) {
        try {
            final ItemDefinitions definitions = ItemDefinitions.get(itemId);
            if (definitions != null
                    && definitions.getName() != null
                    && !definitions.getName().isBlank()) {
                return definitions.getName().toLowerCase();
            }
        } catch (final RuntimeException ignored) {
            // Isolated unit tests do not load the game cache.
        }
        return "item " + itemId;
    }
}
