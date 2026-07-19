package com.zenyte.game.content.skills.construction;

import com.zenyte.game.content.skills.construction.constants.House;
import com.zenyte.game.content.skills.construction.costume.ArmourCase;
import com.zenyte.game.content.skills.construction.costume.CapeRack;
import com.zenyte.game.content.skills.construction.costume.FancyDressBox;
import com.zenyte.game.content.skills.construction.costume.MagicWardrobe;
import com.zenyte.game.content.skills.construction.costume.ToyBox;
import com.zenyte.game.content.skills.construction.costume.TreasureChest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.DOOR_IDS;
import static com.zenyte.game.content.skills.construction.ConstructionConstants.WALL_IDS;

/**
 * Copies and normalizes persistent Construction state.
 *
 * <p>This class deliberately contains no dynamic-region or rendering logic.
 * Loading a save can therefore never create, destroy, or rebuild a live POH.</p>
 */
final class ConstructionPersistence {

    private static final Logger log =
            LoggerFactory.getLogger(ConstructionPersistence.class);

    private ConstructionPersistence() {
    }

    static void load(
            final Construction target,
            final Construction saved
    ) {
        reset(target);

        if (saved == null) {
            return;
        }

        target.setHouse(
                saved.getHouse() == null
                        ? House.RIMMINGTON
                        : saved.getHouse()
        );
        target.setDecoration(normalizeDecoration(saved.getDecoration()));
        target.setServantsCash(Math.max(0, saved.getServantsCash()));
        target.setHouseSettings(saved.getHouseSettings());

        copyDisplayJars(target, saved.getDisplayJars());
        copyCostumeStorage(target, saved);

        if (saved.getTipJar() != null) {
            target.getTipJar().set(saved.getTipJar());
        }

        copyRooms(target, saved.getReferences());
    }

    static void bindPersistentStorage(final Construction construction) {
        construction.getArmourCase().setPlayer(construction.getPlayer());
        construction.getFancyDressBox().setPlayer(construction.getPlayer());
        construction.getToyBox().setPlayer(construction.getPlayer());
        construction.getMagicWardrobe().setPlayer(construction.getPlayer());
        construction.getCapeRack().setPlayer(construction.getPlayer());
        construction.getTreasureChest().setPlayer(construction.getPlayer());
    }

    private static void reset(final Construction target) {
        target.getReferences().clear();
        target.getDisplayJars().clear();

        target.getArmourCase().getItems().clear();
        target.getFancyDressBox().getItems().clear();
        target.getToyBox().getItems().clear();
        target.getMagicWardrobe().getItems().clear();
        target.getCapeRack().getItems().clear();
        target.getTreasureChest().getItems().clear();

        target.setHouse(House.RIMMINGTON);
        target.setDecoration(0);
        target.setServantsCash(0);
        target.setHouseSettings(new ConstructionHouseSettings());
        target.setTipJar(new TipJar(target.getPlayer()));

        bindPersistentStorage(target);
    }

    private static void copyDisplayJars(
            final Construction target,
            final List<Integer> savedDisplayJars
    ) {
        if (savedDisplayJars == null) {
            return;
        }

        for (final Integer jar : savedDisplayJars) {
            if (jar != null) {
                target.getDisplayJars().add(jar);
            }
        }
    }

    private static void copyCostumeStorage(
            final Construction target,
            final Construction saved
    ) {
        copyItems(saved.getArmourCase(), target.getArmourCase());
        copyItems(saved.getFancyDressBox(), target.getFancyDressBox());
        copyItems(saved.getToyBox(), target.getToyBox());
        copyItems(saved.getMagicWardrobe(), target.getMagicWardrobe());
        copyItems(saved.getCapeRack(), target.getCapeRack());
        copyItems(saved.getTreasureChest(), target.getTreasureChest());
    }

    private static void copyItems(
            final ArmourCase source,
            final ArmourCase target
    ) {
        if (source != null && source.getItems() != null) {
            target.getItems().putAll(source.getItems());
        }
    }

    private static void copyItems(
            final FancyDressBox source,
            final FancyDressBox target
    ) {
        if (source != null && source.getItems() != null) {
            target.getItems().putAll(source.getItems());
        }
    }

    private static void copyItems(
            final ToyBox source,
            final ToyBox target
    ) {
        if (source != null && source.getItems() != null) {
            target.getItems().putAll(source.getItems());
        }
    }

    private static void copyItems(
            final MagicWardrobe source,
            final MagicWardrobe target
    ) {
        if (source != null && source.getItems() != null) {
            target.getItems().putAll(source.getItems());
        }
    }

    private static void copyItems(
            final CapeRack source,
            final CapeRack target
    ) {
        if (source != null && source.getItems() != null) {
            target.getItems().putAll(source.getItems());
        }
    }

    private static void copyItems(
            final TreasureChest source,
            final TreasureChest target
    ) {
        if (source != null && source.getItems() != null) {
            target.getItems().putAll(source.getItems());
        }
    }

    private static void copyRooms(
            final Construction target,
            final List<RoomReference> savedReferences
    ) {
        if (savedReferences == null) {
            return;
        }

        for (final RoomReference savedReference : savedReferences) {
            final RoomReference copied = copyRoom(savedReference);
            if (copied != null) {
                target.getReferences().add(copied);
            }
        }
    }

    private static RoomReference copyRoom(
            final RoomReference savedReference
    ) {
        if (savedReference == null) {
            return null;
        }

        savedReference.normalizeAfterDeserialization();
        if (!savedReference.isValid()) {
            log.warn(
                    "Skipping invalid Construction room while loading: {}",
                    savedReference
            );
            return null;
        }

        final RoomReference copied = new RoomReference(
                savedReference.getRoom(),
                savedReference.getX(),
                savedReference.getY(),
                savedReference.getPlane(),
                savedReference.getRotation()
        );

        for (final FurnitureData savedFurniture
                : savedReference.getFurnitureData()) {
            if (savedFurniture == null
                    || savedFurniture.getSpace() == null
                    || savedFurniture.getFurniture() == null
                    || savedFurniture.getLocation() == null) {
                log.warn(
                        "Skipping invalid furniture entry in Construction room {}",
                        savedReference
                );
                continue;
            }

            try {
                copied.putFurniture(savedFurniture.copy());
            } catch (final RuntimeException exception) {
                log.warn(
                        "Skipping malformed furniture entry {} in Construction room {}",
                        savedFurniture,
                        savedReference,
                        exception
                );
            }
        }

        return copied;
    }

    private static int normalizeDecoration(final int decoration) {
        final int maximumDecoration =
                Math.min(DOOR_IDS.length, WALL_IDS.length) - 1;
        if (decoration < 0 || decoration > maximumDecoration) {
            return 0;
        }
        return decoration;
    }
}
