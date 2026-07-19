package com.zenyte.game.content.skills.construction;

import com.google.gson.annotations.Expose;
import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.world.entity.Location;

import java.util.Objects;

/**
 * Persistent furniture placement stored inside a {@link RoomReference}.
 *
 * <p>Field names and mutability are retained for Gson save compatibility.</p>
 */
public class FurnitureData {

    @Expose
    private FurnitureSpace space;

    @Expose
    private Furniture furniture;

    @Expose
    private Location location;

    @Expose
    private int type;

    @Expose
    private int rotation;

    public FurnitureData(
            final FurnitureSpace space,
            final Furniture furniture,
            final Location location,
            final int type,
            final int rotation
    ) {
        this.space = Objects.requireNonNull(space, "space");
        this.furniture = Objects.requireNonNull(furniture, "furniture");
        this.location = Objects.requireNonNull(location, "location");
        this.type = type;
        this.rotation = normalizeRotation(rotation);
    }

    public FurnitureData copy() {
        return new FurnitureData(
                space,
                furniture,
                new Location(location),
                type,
                rotation
        );
    }

    /**
     * Checks the minimum invariants required to render or remove this entry.
     */
    public boolean isValid() {
        return space != null
                && furniture != null
                && location != null
                && type >= 0
                && rotation >= 0
                && rotation <= 3;
    }

    public FurnitureSpace getSpace() {
        return space;
    }

    public void setSpace(final FurnitureSpace space) {
        this.space = Objects.requireNonNull(space, "space");
    }

    public Furniture getFurniture() {
        return furniture;
    }

    public void setFurniture(final Furniture furniture) {
        this.furniture = Objects.requireNonNull(furniture, "furniture");
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(final Location location) {
        this.location = Objects.requireNonNull(location, "location");
    }

    public int getType() {
        return type;
    }

    public void setType(final int type) {
        this.type = type;
    }

    public int getRotation() {
        return normalizeRotation(rotation);
    }

    public void setRotation(final int rotation) {
        this.rotation = normalizeRotation(rotation);
    }

    private static int normalizeRotation(final int rotation) {
        return rotation & 3;
    }

    @Override
    public String toString() {
        return "FurnitureData{"
                + "space=" + space
                + ", furniture=" + furniture
                + ", location=" + location
                + ", type=" + type
                + ", rotation=" + getRotation()
                + '}';
    }
}