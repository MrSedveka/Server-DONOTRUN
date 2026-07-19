package com.zenyte.game.content.skills.construction;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class ConstructionBaselineTest {

    @Test
    void junitPlatformExecutesCoreTest() {
        assertTrue(true);
    }

    @Test
    void constructionConstantsExposeExpectedNailIds() {
        assertArrayEquals(
                new int[]{
                        4824,
                        4823,
                        4822,
                        4821,
                        1539,
                        4820,
                        4819
                },
                ConstructionConstants.NAILS
        );
    }

    @Disabled(
            "Enable after ConstructionDebug has a read-only snapshot implementation."
    )
    @Test
    void debugSnapshotDoesNotMutateConstruction() {
        /*
         * This test will be completed when ConstructionDebug is implemented.
         */
    }
}