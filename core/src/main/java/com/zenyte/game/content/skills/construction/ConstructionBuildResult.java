package com.zenyte.game.content.skills.construction;

/**
 * Structured result for Construction validation and inventory transactions.
 */
public final class ConstructionBuildResult {

    private static final ConstructionBuildResult SUCCESS =
            new ConstructionBuildResult(true, "");

    private final boolean successful;
    private final String message;

    private ConstructionBuildResult(
            final boolean successful,
            final String message
    ) {
        this.successful = successful;
        this.message = message == null ? "" : message;
    }

    public static ConstructionBuildResult success() {
        return SUCCESS;
    }

    public static ConstructionBuildResult failure(final String message) {
        return new ConstructionBuildResult(false, message);
    }

    public boolean isSuccessful() {
        return successful;
    }

    public String getMessage() {
        return message;
    }
}
