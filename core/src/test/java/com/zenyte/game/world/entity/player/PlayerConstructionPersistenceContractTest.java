package com.zenyte.game.world.entity.player;

import com.zenyte.game.content.skills.construction.Construction;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertNotNull;

final class PlayerConstructionPersistenceContractTest {

    @Test
    void playerExposesConstructionRebindingMethod() throws ReflectiveOperationException {
        final Method setter = Player.class.getDeclaredMethod(
                "setConstruction",
                Construction.class
        );

        assertNotNull(setter);
    }

    @Test
    void constructionExposesPlayerBoundCopyConstructor() throws ReflectiveOperationException {
        final Constructor<Construction> constructor = Construction.class.getDeclaredConstructor(
                Player.class,
                Construction.class
        );

        assertNotNull(constructor);
    }
}