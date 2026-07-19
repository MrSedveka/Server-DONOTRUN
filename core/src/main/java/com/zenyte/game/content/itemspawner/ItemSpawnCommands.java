package com.zenyte.game.content.itemspawner;

import com.zenyte.game.GameConstants;
import com.zenyte.game.item.Item;
import com.zenyte.game.model.item.degradableitems.DegradableItem;
import com.zenyte.game.world.entity.player.GameCommands.Command;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.entity.player.privilege.PlayerPrivilege;
import mgi.types.config.items.ItemDefinitions;

import static com.near_reality.game.item.HiddenItems.HIDDEN_ITEMS;

/**
 * Server-authoritative command endpoint for the Item Spawner sidebar.
 */
public final class ItemSpawnCommands {

    private static final String RATE_LIMIT_ATTRIBUTE =
            "item_spawner_last_request";
    private static final long RATE_LIMIT_MILLIS = 75L;

    private static boolean registered;

    private ItemSpawnCommands() {
    }

    public static synchronized void register() {
        if (registered) {
            return;
        }
        registered = true;

        new Command(
                PlayerPrivilege.FORUM_MODERATOR,
                "itemspawn",
                "Spawns an item requested by the developer sidebar.",
                ItemSpawnCommands::handleSpawn
        );

        new Command(
                PlayerPrivilege.FORUM_MODERATOR,
                new String[]{"spawn", "itemn", "itemspawner"},
                "Opens the Item Spawner sidebar in supported clients.",
                ItemSpawnCommands::handleOpen
        );
    }

    private static void handleOpen(
            final Player player,
            final String[] arguments
    ) {
        if (!isEligibleWorld(player)) {
            return;
        }

        player.sendMessage(
                "Open the Item Spawner from the client sidebar."
        );
    }

    private static void handleSpawn(
            final Player player,
            final String[] arguments
    ) {
        if (!isEligibleWorld(player) || isRateLimited(player)) {
            return;
        }

        final ItemSpawnRequest request;
        try {
            request = ItemSpawnRequest.parse(arguments);
        } catch (final IllegalArgumentException exception) {
            player.sendMessage(exception.getMessage());
            return;
        }

        final ItemDefinitions requestedDefinitions =
                getDefinition(request.getItemId());
        if (!isSpawnable(requestedDefinitions)) {
            player.sendMessage("That item cannot be spawned.");
            return;
        }

        final int baseItemId =
                requestedDefinitions.getUnnotedOrDefault();
        final ItemDefinitions baseDefinitions =
                getDefinition(baseItemId);

        if (!isSpawnable(baseDefinitions)
                || isHidden(request.getItemId())
                || isHidden(baseItemId)) {
            player.sendMessage("That item cannot be spawned.");
            return;
        }

        int spawnItemId = baseItemId;
        if (request.isNoted()) {
            spawnItemId = baseDefinitions.getNotedOrDefault();
            if (spawnItemId == baseItemId) {
                player.sendMessage(
                        "That item does not have a noted form."
                );
                return;
            }
        }

        final ItemDefinitions spawnDefinitions =
                getDefinition(spawnItemId);
        if (!isSpawnable(spawnDefinitions)
                || isHidden(spawnItemId)) {
            player.sendMessage("That item cannot be spawned.");
            return;
        }

        final int charges = Math.max(
                0,
                DegradableItem.getDefaultCharges(spawnItemId, 0)
        );

        player.getInventory().addItem(
                spawnItemId,
                request.getAmount(),
                charges
        );

        final Item spawned = new Item(
                spawnItemId,
                request.getAmount(),
                charges
        );
        player.sendMessage(
                "Spawned "
                        + request.getAmount()
                        + " x "
                        + spawned.getName()
                        + "."
        );
    }

    private static boolean isEligibleWorld(final Player player) {
        final boolean developmentWorld =
                GameConstants.WORLD_PROFILE.isBeta()
                        || GameConstants.WORLD_PROFILE
                        .isDevelopment();
        final boolean administrator =
                player.getPrivilege().inherits(
                        PlayerPrivilege.ADMINISTRATOR
                );

        if (developmentWorld || administrator) {
            return true;
        }

        player.sendMessage(
                "You only have access to this feature in beta "
                        + "or development worlds."
        );
        return false;
    }

    private static boolean isRateLimited(final Player player) {
        final long now = System.currentTimeMillis();
        final Object previousValue = player
                .getTemporaryAttributes()
                .get(RATE_LIMIT_ATTRIBUTE);

        if (previousValue instanceof Number
                && now - ((Number) previousValue).longValue()
                < RATE_LIMIT_MILLIS) {
            return true;
        }

        player.getTemporaryAttributes().put(
                RATE_LIMIT_ATTRIBUTE,
                now
        );
        return false;
    }

    private static ItemDefinitions getDefinition(final int itemId) {
        if (!ItemDefinitions.isValid(itemId)) {
            return null;
        }
        return ItemDefinitions.get(itemId);
    }

    private static boolean isSpawnable(
            final ItemDefinitions definitions
    ) {
        if (definitions == null
                || definitions.getId() < 0
                || definitions.getName() == null) {
            return false;
        }

        final String name = definitions.getName().trim();
        return !name.isEmpty()
                && !"null".equalsIgnoreCase(name);
    }

    private static boolean isHidden(final int itemId) {
        return HIDDEN_ITEMS.contains(itemId);
    }
}
