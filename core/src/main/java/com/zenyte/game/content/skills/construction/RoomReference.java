package com.zenyte.game.content.skills.construction;

import com.google.gson.annotations.Expose;
import com.zenyte.game.content.skills.construction.constants.Furniture;
import com.zenyte.game.content.skills.construction.constants.FurnitureSpace;
import com.zenyte.game.content.skills.construction.constants.RoomType;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Persistent room placement and its built furniture.
 *
 * <p>Serialized field names are unchanged to remain compatible with existing
 * player saves.</p>
 */
public class RoomReference {

    @Expose
    private RoomType room;

    @Expose
    private int x;

    @Expose
    private int y;

    @Expose
    private int plane;

    @Expose
    private int rotation;

    @Expose
    private List<FurnitureData> furnitureData;

    public RoomReference(
            final RoomType room,
            final int positionX,
            final int positionY,
            final int plane,
            final int rotation
    ) {
        this.room = Objects.requireNonNull(room, "room");
        this.x = positionX;
        this.y = positionY;
        this.plane = plane;
        this.rotation = normalizeRotation(rotation);
        this.furnitureData = new ArrayList<>();
    }

    public FurnitureData getFurniture(final Furniture furniture) {
        if (furniture == null) {
            return null;
        }
        for (final FurnitureData data : getFurnitureData()) {
            if (data != null && data.getFurniture() == furniture) {
                return data;
            }
        }
        return null;
    }

    public FurnitureData getFurniture(final FurnitureSpace space) {
        if (space == null) {
            return null;
        }
        for (final FurnitureData data : getFurnitureData()) {
            if (data != null && data.getSpace() == space) {
                return data;
            }
        }
        return null;
    }

    public FurnitureData getFurniture(final String... furnitureNames) {
        if (furnitureNames == null || furnitureNames.length == 0) {
            return null;
        }
        for (final FurnitureData data : getFurnitureData()) {
            if (data == null || data.getFurniture() == null) {
                continue;
            }
            final String enumName = data.getFurniture().name().toUpperCase(Locale.ROOT);
            for (final String furnitureName : furnitureNames) {
                if (furnitureName != null
                        && !furnitureName.isBlank()
                        && enumName.contains(furnitureName.toUpperCase(Locale.ROOT))) {
                    return data;
                }
            }
        }
        return null;
    }

    public FurnitureData getStaircase() {
        for (final FurnitureData data : getFurnitureData()) {
            if (data == null) {
                continue;
            }
            final Furniture furniture = data.getFurniture();
            final FurnitureSpace space = data.getSpace();
            if ((furniture != null && furniture.isStaircase())
                    || (space != null && space.isStaircaseSpace())) {
                return data;
            }
        }
        return null;
    }

    public FurnitureData getCarpet() {
        for (final FurnitureData data : getFurnitureData()) {
            if (data != null
                    && data.getFurniture() != null
                    && data.getFurniture().isRug()) {
                return data;
            }
        }
        return null;
    }

    public boolean hasFurniture(final FurnitureSpace space) {
        return getFurniture(space) != null;
    }

    public boolean removeFurniture(final FurnitureData furniture) {
        return furniture != null && getFurnitureData().remove(furniture);
    }

    /**
     * Stores one authoritative furniture placement for a logical hotspot.
     *
     * <p>Construction rooms use distinct {@link FurnitureSpace} constants for
     * independently buildable hotspots. Multi-object fixtures such as rugs are
     * still represented by one FurnitureData record whose furniture definition
     * controls every tied object.</p>
     */
    public void putFurniture(final FurnitureData furniture) {
        Objects.requireNonNull(furniture, "furniture");
        final FurnitureSpace space =
                Objects.requireNonNull(furniture.getSpace(), "furniture.space");

        getFurnitureData().removeIf(existing ->
                existing != null && existing.getSpace() == space
        );
        getFurnitureData().add(furniture);
    }

    public int getFurnitureCount() {
        return getFurnitureData().size();
    }

    public boolean isAt(final int x, final int y, final int plane) {
        return this.x == x && this.y == y && this.plane == plane;
    }

    /**
     * Repairs nullable collection state from legacy or partially corrupt saves.
     */
    public void normalizeAfterDeserialization() {
        rotation = normalizeRotation(rotation);
        if (furnitureData == null) {
            furnitureData = new ArrayList<>();
        } else {
            furnitureData.removeIf(Objects::isNull);
        }
    }

    public boolean isValid() {
        return room != null
                && x >= 0
                && y >= 0
                && plane >= 0
                && plane <= 2
                && rotation >= 0
                && rotation <= 3;
    }

    public RoomType getRoom() {
        return room;
    }

    public void setRoom(final RoomType room) {
        this.room = Objects.requireNonNull(room, "room");
    }

    public int getX() {
        return x;
    }

    public void setX(final int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(final int y) {
        this.y = y;
    }

    public int getPlane() {
        return plane;
    }

    public void setPlane(final int plane) {
        this.plane = plane;
    }

    public int getRotation() {
        return normalizeRotation(rotation);
    }

    public void setRotation(final int rotation) {
        this.rotation = normalizeRotation(rotation);
    }

    /**
     * Returns the live mutable list for compatibility with the current
     * Construction engine.
     */
    public List<FurnitureData> getFurnitureData() {
        if (furnitureData == null) {
            furnitureData = new ArrayList<>();
        }
        return furnitureData;
    }

    public void setFurnitureData(final List<FurnitureData> furnitureData) {
        this.furnitureData = new ArrayList<>();
        if (furnitureData != null) {
            for (final FurnitureData data : furnitureData) {
                if (data != null) {
                    this.furnitureData.add(data);
                }
            }
        }
    }

    private static int normalizeRotation(final int rotation) {
        return rotation & 3;
    }

    @Override
    public String toString() {
        return "RoomReference{"
                + "room=" + room
                + ", x=" + x
                + ", y=" + y
                + ", plane=" + plane
                + ", rotation=" + getRotation()
                + ", furnitureCount=" + getFurnitureCount()
                + '}';
    }
}
