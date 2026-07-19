package com.zenyte.game.content.skills.construction;

import com.google.gson.annotations.Expose;
import com.zenyte.game.content.skills.construction.constants.House;
import com.zenyte.game.content.skills.construction.costume.*;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.object.WorldObject;
import com.zenyte.game.world.region.dynamicregion.AllocatedArea;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Tommeh 13 nov. 2017 : 22:36:26
 * @author Kris | 21. nov 2017 : 2:32.54
 * @see <a href="https://www.rune-server.ee/members/tommeh/">Rune-Server profile</a>}
 * @see <a href="https://www.rune-server.ee/members/kris/">Rune-Server profile</a>}
 * @see <a href="https://rune-status.net/members/kris.354/">Rune-Status profile</a>} TODO: Dungeon floor space reminder: If rocnar exists,
 * leave 15351 empty (and spawn rocnar there) Otherwise, spawn whatever floor space you had. TODO: Configure tip jar to work with other
 * people!
 */
public final class Construction {

    @Expose
    private final List<RoomReference> references = new ArrayList<RoomReference>();

    private final transient Map<Player, Integer> catsOnBlanket = new HashMap<Player, Integer>();

    @Expose
    private final List<Integer> displayJars = new ArrayList<Integer>();

    @Expose
    private final ArmourCase armourCase = new ArmourCase();

    @Expose
    private final FancyDressBox fancyDressBox = new FancyDressBox();

    @Expose
    private final ToyBox toyBox = new ToyBox();

    @Expose
    private final MagicWardrobe magicWardrobe = new MagicWardrobe();

    @Expose
    private final CapeRack capeRack = new CapeRack();

    @Expose
    private final TreasureChest treasureChest = new TreasureChest();

    private final transient Player player;

    private transient ConstructionRuntimeState runtimeState;

    @Expose
    private int decoration;

    @Expose
    private House house = House.RIMMINGTON;

    private transient HouseViewer houseViewer;

    @Expose
    private TipJar tipJar;

    @Expose
    private int servantsCash;

    @Expose
    private ConstructionHouseSettings houseSettings =
            new ConstructionHouseSettings();

    private transient ConstructionMapRenderer mapRenderer;

    private transient ConstructionFurnitureRenderer furnitureRenderer;

    private transient ConstructionBuildService buildService;

    private transient ConstructionRemovalService removalService;

    private transient ConstructionRoomService roomService;

    private transient ConstructionFurnitureService furnitureService;

    private transient ConstructionSettingsService settingsService;

    private transient ConstructionHouseSessionService houseSessionService;

    public Construction(final Player player) {
        this.player = player;
        this.houseViewer = new HouseViewer(player);
        this.tipJar = new TipJar(player);
        this.runtimeState = new ConstructionRuntimeState();
        this.houseSessionService = new ConstructionHouseSessionService(this);
        this.mapRenderer = new ConstructionMapRenderer(this);
        this.furnitureRenderer = new ConstructionFurnitureRenderer(this);
        this.buildService = new ConstructionBuildService(this);
        this.removalService = new ConstructionRemovalService(this);
        this.roomService = new ConstructionRoomService(this);
        this.furnitureService = new ConstructionFurnitureService(this);
        this.settingsService = new ConstructionSettingsService(this);
        ConstructionPersistence.bindPersistentStorage(this);
    }

    /**
     * Creates the live Construction manager from the deserialized player-save
     * state. Runtime-only dynamic-region state intentionally starts clean.
     *
     * @param player       the newly-created live player
     * @param construction the deserialized Construction state, or {@code null}
     *                     for a legacy/new account
     */
    public Construction(final Player player, final Construction construction) {
        this(player);
        setFields(construction);
    }

    /**
     * Replaces the persistent Construction state with a safe copy of the
     * deserialized state.
     *
     * <p>This method is deliberately idempotent. Calling it more than once
     * cannot append duplicate rooms, furniture, display jars, or costume-room
     * storage.</p>
     *
     * @param construction deserialized Construction state; {@code null}
     *                     restores clean defaults
     */
    public final void setFields(final Construction construction) {
        ConstructionPersistence.load(this, construction);
    }
    public void refreshHouseOptions() {
        settingsService().refreshHouseOptions();
    }


    /**
     * TODO fix clicking off multiple times.
     */
    public Location getRelationalSpawnTile() {
        return houseSessionService().getRelationalSpawnTile();
    }
    public void enterHouse(final boolean building) {
        final boolean effectiveBuildingMode =
                building || (!building && isDefaultBuildingMode());
        houseSessionService().enter(effectiveBuildingMode, null);
    }
    public boolean enterHouse(
            final boolean building,
            final Location spawnTile
    ) {
        return houseSessionService().enter(building, spawnTile);
    }
    public void leaveHouse() {
        houseSessionService().leave();
    }


    void createLandscape() {
        mapRenderer().createLandscape();
    }

    void createRooms() {
        mapRenderer().createRooms();
    }

    void fillRooms() {
        furnitureRenderer().fillRooms();
    }

    void addDoors() {
        mapRenderer().addDoors();
    }
    public void removeRoom(final RoomReference reference) {
        roomService().removeRoom(reference);
    }


    public void removeObject(
            final RoomReference reference,
            final WorldObject object
    ) {
        removalService().remove(reference, object);
    }
    public void sendRoomCreationMenu(final WorldObject object) {
        roomService().sendRoomCreationMenu(object);
    }
    public void buildFurniture(final int slot) {
        furnitureService().buildFurniture(slot);
    }
    public void buildStaircase(
            final boolean up,
            final WorldObject object,
            final RoomReference reference,
            final FurnitureData furnitureData,
            final int slotId
    ) {
        furnitureService().buildStaircase(
                up,
                object,
                reference,
                furnitureData,
                slotId
        );
    }
    public void removeStaircase(
            final RoomReference reference,
            final WorldObject object
    ) {
        furnitureService().removeStaircase(reference, object);
    }


    void refreshObject(
            final RoomReference room,
            final FurnitureData data,
            final boolean remove,
            final boolean adjustingFurniture
    ) {
        furnitureRenderer().refreshObject(
                room,
                data,
                remove,
                adjustingFurniture
        );
    }
    public void sendFurnitureCreationMenu(final WorldObject object) {
        furnitureService().sendFurnitureCreationMenu(object);
    }

    public void createRoom(final RoomReference reference) {
        roomService().createRoom(reference);
    }


    /**
     * if (reference.getPlane() == 0) { final RoomReference below = this.getReference(reference.getX(), reference.getY(),
     * reference.getPlane() + 1); if (below != null) { final Room bRoom = below.getRoom(); if (bRoom == Room.SKILL_HALL || bRoom ==
     * Room.QUEST_HALL) { final FurnitureData staircase = below.getStaircase(); if (staircase == null) { final FurnitureData carpet
     * = below.getCarpet(); if (carpet == null) { final String name = staircase.getFurniture().name(); final FurnitureData
     * aboveStaircase = new FurnitureData(room == Room.QUEST_HALL ? FurnitureSpace.QUEST_HALL_STAIRCASE :
     * FurnitureSpace.SKILL_HALL_STAIRCASE, Furniture.valueOf(Furniture.class, name.substring(0, name.length() - 3)), new
     * WorldTile(staircase.getLocation().getX(), staircase.getLocation().getY(), staircase.getLocation().getPlane() - 1),
     * staircase.getType(), staircase.getRotation()); reference.getFurnitureData().enqueue(aboveStaircase); } } } } }
     */
    public void createRoom(final int slot) {
        roomService().createRoom(slot);
    }


    public void roomPreview(
            final RoomReference reference,
            final boolean remove
    ) {
        mapRenderer().roomPreview(reference, remove);
    }

    ConstructionRoomPlacement roomPlacement(final RoomReference room) {
        return ConstructionRoomPlacement.forRoom(
                getChunkX(),
                getChunkY(),
                getYardOffset(),
                room
        );
    }
    AllocatedArea getAllocatedArea() {
        return runtimeState().getAllocatedArea();
    }
    Location getPortal() {
        return runtimeState().getPortal();
    }
    void setPortal(final Location portal) {
        runtimeState().setPortal(portal);
    }
    boolean isHouseActive() {
        return runtimeState().isHouseActive();
    }

    public void changeBuildingMode(final boolean building) {
        settingsService().changeBuildingMode(building);
    }
    public void changeDoorRendering(final boolean open) {
        settingsService().changeDoorRendering(open);
    }
    public void changeTeleportInside(final boolean inside) {
        settingsService().changeTeleportInside(inside);
    }

    public void changeDefaultBuildingMode(final boolean enabled) {
        settingsService().changeDefaultBuildingMode(enabled);
    }

    public void changeDoorRenderMode(final int mode) {
        settingsService().changeDoorRenderMode(mode);
    }


    ConstructionRuntimeState runtimeState() {
        if (runtimeState == null) {
            runtimeState = new ConstructionRuntimeState();
        }
        return runtimeState;
    }

    private ConstructionHouseSessionService houseSessionService() {
        if (houseSessionService == null) {
            houseSessionService = new ConstructionHouseSessionService(this);
        }
        return houseSessionService;
    }

    private ConstructionRoomService roomService() {
        if (roomService == null) {
            roomService = new ConstructionRoomService(this);
        }
        return roomService;
    }

    private ConstructionFurnitureService furnitureService() {
        if (furnitureService == null) {
            furnitureService = new ConstructionFurnitureService(this);
        }
        return furnitureService;
    }

    private ConstructionSettingsService settingsService() {
        if (settingsService == null) {
            settingsService = new ConstructionSettingsService(this);
        }
        return settingsService;
    }

    ConstructionBuildService buildService() {
        if (buildService == null) {
            buildService = new ConstructionBuildService(this);
        }
        return buildService;
    }

    ConstructionRemovalService removalService() {
        if (removalService == null) {
            removalService = new ConstructionRemovalService(this);
        }
        return removalService;
    }

    private ConstructionMapRenderer mapRenderer() {
        if (mapRenderer == null) {
            mapRenderer = new ConstructionMapRenderer(this);
        }
        return mapRenderer;
    }

    private ConstructionFurnitureRenderer furnitureRenderer() {
        if (furnitureRenderer == null) {
            furnitureRenderer = new ConstructionFurnitureRenderer(this);
        }
        return furnitureRenderer;
    }
    public int getAmountOfRooms() {
        return ConstructionRoomRepository.count(references);
    }


    /**
     * Gets the offset caused by different size yards. Size of the yard is dependant on player's house size.
     *
     * @return chunk offset by yard size.
     */
    int generateYardOffset() {
        return ConstructionRoomRepository.calculateYardOffset(
                getYardSpace()
        );
    }

    public RoomReference getReference(
            final int positionX,
            final int positionY,
            final int plane
    ) {
        return ConstructionRoomRepository.find(
                references,
                positionX,
                positionY,
                plane
        );
    }
    public RoomReference getReference(final Location tile) {
        return ConstructionRoomRepository.find(
                references,
                tile,
                getChunkX(),
                getChunkY(),
                getYardOffset()
        );
    }
    int generateYardSpace() {
        return ConstructionRoomRepository.calculateYardSpace(player);
    }
    Location getWorldTile(
            final int mapX,
            final int mapY,
            final int plane
    ) {
        return new Location(
                getChunkX() * 8 + mapX,
                getChunkY() * 8 + mapY,
                plane
        );
    }

    public Location getCenter() {
        return ConstructionRoomRepository.calculateCenter(player);
    }


    public List<RoomReference> getReferences() {
        return references;
    }

    public Map<Player, Integer> getCatsOnBlanket() {
        return catsOnBlanket;
    }

    public List<Integer> getDisplayJars() {
        return displayJars;
    }

    public ArmourCase getArmourCase() {
        return armourCase;
    }

    public FancyDressBox getFancyDressBox() {
        return fancyDressBox;
    }

    public ToyBox getToyBox() {
        return toyBox;
    }

    public MagicWardrobe getMagicWardrobe() {
        return magicWardrobe;
    }

    public CapeRack getCapeRack() {
        return capeRack;
    }

    public TreasureChest getTreasureChest() {
        return treasureChest;
    }

    public Player getPlayer() {
        return player;
    }
    public boolean isBuildingMode() {
        return runtimeState().isBuildingMode();
    }
    public void setBuildingMode(final boolean buildingMode) {
        runtimeState().setBuildingMode(buildingMode);
    }
    public boolean isRenderDoorsOpen() {
        return houseSettings().isRenderDoorsOpen();
    }

    public boolean isRenderDoorsHidden() {
        return houseSettings().isRenderDoorsHidden();
    }

    public int getDoorRenderMode() {
        return houseSettings().getDoorRenderMode();
    }

    public void setDoorRenderMode(final int doorRenderMode) {
        houseSettings().setDoorRenderMode(doorRenderMode);
    }

    public void setRenderDoorsOpen(final boolean renderDoorsOpen) {
        setDoorRenderMode(
                renderDoorsOpen
                        ? ConstructionHouseSettings.DOORS_OPEN
                        : ConstructionHouseSettings.DOORS_CLOSED
        );
    }

    public boolean isTeleportInside() {
        return houseSettings().isTeleportInside();
    }

    public void setTeleportInside(final boolean teleportInside) {
        houseSettings().setTeleportInside(teleportInside);
    }

    public boolean isDefaultBuildingMode() {
        return houseSettings().isDefaultBuildingMode();
    }

    public void setDefaultBuildingMode(
            final boolean defaultBuildingMode
    ) {
        houseSettings().setDefaultBuildingMode(
                defaultBuildingMode
        );
    }

    ConstructionHouseSettings getHouseSettings() {
        return houseSettings();
    }

    void setHouseSettings(
            final ConstructionHouseSettings houseSettings
    ) {
        this.houseSettings = houseSettings == null
                ? new ConstructionHouseSettings()
                : houseSettings.copy();
    }

    private ConstructionHouseSettings houseSettings() {
        if (houseSettings == null) {
            houseSettings = new ConstructionHouseSettings();
        }
        return houseSettings;
    }
    public int getChunkX() {
        return runtimeState().getChunkX();
    }
    public int getChunkY() {
        return runtimeState().getChunkY();
    }
    public int getYardSpace() {
        return runtimeState().getYardSpace();
    }
    public int getYardOffset() {
        return runtimeState().getYardOffset();
    }


    public int getDecoration() {
        return decoration;
    }

    public void setDecoration(int decoration) {
        this.decoration = decoration;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    public HouseViewer getHouseViewer() {
        return houseViewer;
    }

    public void setHouseViewer(HouseViewer houseViewer) {
        this.houseViewer = houseViewer;
    }

    public TipJar getTipJar() {
        return tipJar;
    }

    public void setTipJar(TipJar tipJar) {
        this.tipJar = tipJar;
    }

    public int getServantsCash() {
        return servantsCash;
    }

    public void setServantsCash(int servantsCash) {
        this.servantsCash = servantsCash;
    }
}
