package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.item.Item;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.NAILS;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.WATERING_CAN;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class ConstructionBuildRequirementsTest {

    @Test
    void separatesConsumablesNailsAndReusableTools() {
        final ConstructionBuildRequirements requirements =
                ConstructionBuildRequirements.from(
                        Furniture.CRUDE_WOODEN_CHAIR
                );

        assertEquals(2, requirements.getConsumables().get(960));
        assertEquals(2, requirements.getNailCount());
        assertTrue(requirements.getReusableTools().isEmpty());
        assertTrue(requirements.isHammerRequired());
        assertTrue(requirements.isSawRequired());
    }

    @Test
    void normalFurnitureRequiresHammerAndSaw() {
        final ConstructionBuildRequirements requirements =
                ConstructionBuildRequirements.from(
                        Furniture.CRUDE_WOODEN_CHAIR
                );

        final Map<Integer, Integer> inventory = new HashMap<>();
        inventory.put(960, 2);
        inventory.put(NAILS[NAILS.length - 1], 2);

        final ConstructionBuildResult missingBoth =
                requirements.validate(
                        id -> inventory.getOrDefault(id, 0)
                );
        assertFalse(missingBoth.isSuccessful());
        assertTrue(missingBoth.getMessage().contains("hammer and a saw"));

        inventory.put(ConstructionBuildRequirements.HAMMER, 1);
        final ConstructionBuildResult missingSaw =
                requirements.validate(
                        id -> inventory.getOrDefault(id, 0)
                );
        assertFalse(missingSaw.isSuccessful());
        assertTrue(missingSaw.getMessage().contains("saw"));

        inventory.put(ConstructionBuildRequirements.CRYSTAL_SAW, 1);
        assertTrue(requirements.validate(
                id -> inventory.getOrDefault(id, 0)
        ).isSuccessful());
    }

    @Test
    void wateringFurnitureDoesNotRequireHammerOrSaw() {
        final ConstructionBuildRequirements requirements =
                ConstructionBuildRequirements.from(Furniture.PLANT);

        assertFalse(requirements.isHammerRequired());
        assertFalse(requirements.isSawRequired());
    }

    @Test
    void wateringCanIsRequiredButNotConsumed() {
        final ConstructionBuildRequirements requirements =
                ConstructionBuildRequirements.from(Furniture.PLANT);

        assertEquals(1, requirements.getConsumables().get(8431));
        assertEquals(
                1,
                requirements.getReusableTools().get(WATERING_CAN.getId())
        );

        final Map<Integer, Integer> inventory = new HashMap<>();
        inventory.put(8431, 1);
        inventory.put(WATERING_CAN.getId(), 1);
        final List<Item> plan = requirements.createConsumptionPlan(
                id -> inventory.getOrDefault(id, 0)
        );

        assertEquals(1, plan.size());
        assertEquals(8431, plan.getFirst().getId());
    }

    @Test
    void missingMaterialsReturnFailureWithoutConsumptionPlanMutation() {
        final ConstructionBuildRequirements requirements =
                ConstructionBuildRequirements.from(
                        Furniture.CRUDE_WOODEN_CHAIR
                );

        final ConstructionBuildResult result = requirements.validate(
                id -> {
                    if (id == 960) {
                        return 1;
                    }
                    if (id == ConstructionBuildRequirements.HAMMER
                            || id == ConstructionBuildRequirements.NORMAL_SAW) {
                        return 1;
                    }
                    return 0;
                }
        );

        assertFalse(result.isSuccessful());
        assertTrue(result.getMessage().contains("1 more"));
    }

    @Test
    void nailPlanUsesStrongestAvailableNailsFirst() {
        final ConstructionBuildRequirements requirements =
                ConstructionBuildRequirements.from(
                        Furniture.WOODEN_CHAIR
                );
        final Map<Integer, Integer> inventory = new HashMap<>();
        inventory.put(960, 3);
        inventory.put(ConstructionBuildRequirements.HAMMER, 1);
        inventory.put(ConstructionBuildRequirements.NORMAL_SAW, 1);
        inventory.put(NAILS[0], 2);
        inventory.put(NAILS[1], 4);

        final ConstructionBuildResult result = requirements.validate(
                id -> inventory.getOrDefault(id, 0)
        );
        final List<Item> plan = requirements.createConsumptionPlan(
                id -> inventory.getOrDefault(id, 0)
        );

        assertTrue(result.isSuccessful());
        assertEquals(3, plan.size());
        assertEquals(960, plan.get(0).getId());
        assertEquals(NAILS[0], plan.get(1).getId());
        assertEquals(2, plan.get(1).getAmount());
        assertEquals(NAILS[1], plan.get(2).getId());
        assertEquals(1, plan.get(2).getAmount());
    }
}
