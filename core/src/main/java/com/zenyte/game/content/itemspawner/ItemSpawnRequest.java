package com.zenyte.game.content.itemspawner;

/**
 * Parsed server request sent by the Item Spawner RuneLite sidebar.
 */
final class ItemSpawnRequest {

    private static final int MAXIMUM_AMOUNT = Integer.MAX_VALUE;

    private final int itemId;
    private final int amount;
    private final boolean noted;

    private ItemSpawnRequest(
            final int itemId,
            final int amount,
            final boolean noted
    ) {
        this.itemId = itemId;
        this.amount = amount;
        this.noted = noted;
    }

    static ItemSpawnRequest parse(final String[] arguments) {
        if (arguments == null || arguments.length < 2) {
            throw new IllegalArgumentException(
                    "Usage: ::itemspawn itemId amount [noted]"
            );
        }

        final int itemId;
        final int amount;

        try {
            itemId = Integer.parseInt(arguments[0]);
            amount = Integer.parseInt(arguments[1]);
        } catch (final NumberFormatException exception) {
            throw new IllegalArgumentException(
                    "Item ID and amount must be whole numbers."
            );
        }

        if (itemId < 0) {
            throw new IllegalArgumentException(
                    "Item ID cannot be negative."
            );
        }

        if (amount < 1 || amount > MAXIMUM_AMOUNT) {
            throw new IllegalArgumentException(
                    "Amount must be between 1 and "
                            + MAXIMUM_AMOUNT
                            + "."
            );
        }

        final boolean noted = arguments.length > 2
                && ("1".equals(arguments[2])
                || "true".equalsIgnoreCase(arguments[2]));

        return new ItemSpawnRequest(itemId, amount, noted);
    }

    int getItemId() {
        return itemId;
    }

    int getAmount() {
        return amount;
    }

    boolean isNoted() {
        return noted;
    }
}
