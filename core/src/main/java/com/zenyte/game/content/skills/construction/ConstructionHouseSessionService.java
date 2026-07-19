package com.zenyte.game.content.skills.construction;

import com.zenyte.game.GameConstants;
import com.zenyte.game.content.achievementdiary.diaries.ArdougneDiary;
import com.zenyte.game.content.skills.construction.constants.House;
import com.zenyte.game.model.MinimapState;
import com.zenyte.game.model.ui.InterfacePosition;
import com.zenyte.game.task.WorldTasksManager;
import com.zenyte.game.world.World;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.region.Region;
import com.zenyte.game.world.region.dynamicregion.AllocatedArea;
import com.zenyte.game.world.region.dynamicregion.MapBuilder;
import com.zenyte.game.world.region.dynamicregion.OutOfSpaceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Owns entry, rebuild, and exit of a live player-owned house.
 *
 * <p>This service is the only Construction component that allocates or destroys
 * dynamic map areas. Renderers receive the prepared area but never own its
 * lifecycle.</p>
 */
final class ConstructionHouseSessionService {

    private static final Logger log =
            LoggerFactory.getLogger(ConstructionHouseSessionService.class);

    private static final String VISITING_HOUSE_ATTRIBUTE = "VisitingHouse";
    private static final String YARD_ATTRIBUTE = "yard";
    private static final int HOUSE_LOADING_OVERLAY = 71;
    private static final int HOUSE_OPTIONS_INTERFACE = 370;
    private static final int ROOM_COUNT_COMPONENT = 23;

    private final Construction construction;
    private final Player player;

    ConstructionHouseSessionService(final Construction construction) {
        this.construction = construction;
        this.player = construction.getPlayer();
    }

    Location getRelationalSpawnTile() {
        final int xInChunk = player.getLocation().getXInChunk();
        final int yInChunk = player.getLocation().getYInChunk();

        final int relativeChunkX =
                player.getLocation().getChunkX()
                        - construction.getChunkX();
        final int relativeChunkY =
                player.getLocation().getChunkY()
                        - construction.getChunkY();

        return new Location(
                relativeChunkX * 8 + xInChunk,
                relativeChunkY * 8 + yInChunk,
                player.getPlane()
        );
    }

    boolean enter(
            final boolean buildingMode,
            final Location spawnTile
    ) {
        if (!GameConstants.isOwner(player)) {
            player.sendMessage(
                    "Construction is incomplete, therefore disabled."
            );
            return false;
        }

        try {
            updateEntryAchievements();
            prepareSession(buildingMode);
            allocateRegion();
            preparePlayer(spawnTile);
            renderHouse();
            waitForRegion();
        } catch (final Exception exception) {
            log.error(
                    "Unable to enter player-owned house for {}.",
                    player.getUsername(),
                    exception
            );
        }

        return true;
    }

    void leave() {
        construction.buildService().cancel(false);
        destroyAllocatedArea();

        player.setLocation(
                new Location(construction.getHouse().getLocation())
        );

        construction.setBuildingMode(false);
        construction.refreshHouseOptions();

        if (construction.getCatsOnBlanket().remove(player) != null
                && player.getFollower() != null) {
            player.getFollower().unlock();
        }
    }

    private void updateEntryAchievements() {
        if (construction.getHouse() == House.YANILLE) {
            player.getAchievementDiaries().update(
                    ArdougneDiary.ENTER_YOUR_POH
            );
        }
    }

    private void prepareSession(final boolean buildingMode) {
        player.getTemporaryAttributes().put(
                VISITING_HOUSE_ATTRIBUTE,
                construction
        );

        construction.buildService().cancel(false);
        destroyAllocatedArea();

        construction.setBuildingMode(buildingMode);
        construction.refreshHouseOptions();
        construction.setPortal(null);

        player.getPacketDispatcher().sendComponentText(
                HOUSE_OPTIONS_INTERFACE,
                ROOM_COUNT_COMPONENT,
                "Number of rooms: " + construction.getAmountOfRooms()
        );

        final ConstructionRuntimeState runtime =
                construction.runtimeState();

        runtime.setYardSpace(construction.generateYardSpace());
        runtime.setYardOffset(construction.generateYardOffset());

        player.getTemporaryAttributes().put(
                YARD_ATTRIBUTE,
                construction.getYardOffset()
        );

        player.getControllerManager().startController(
                new ConstructionController()
        );

        ConstructionStarterHouse.ensurePresent(construction);
    }

    private void allocateRegion() throws OutOfSpaceException {
        final ConstructionRuntimeState runtime =
                construction.runtimeState();

        final AllocatedArea allocatedArea = MapBuilder.findEmptyChunk(
                construction.getYardSpace(),
                construction.getYardSpace()
        );

        runtime.setAllocatedArea(allocatedArea);
        runtime.setChunkX(allocatedArea.getChunkX());
        runtime.setChunkY(allocatedArea.getChunkY());
    }

    private void preparePlayer(final Location spawnTile) {
        player.getInterfaceHandler().sendInterface(
                InterfacePosition.OVERLAY,
                HOUSE_LOADING_OVERLAY
        );
        player.getPacketDispatcher().sendMinimapState(
                MinimapState.MAP_DISABLED
        );

        final Location center = construction.getCenter();

        if (spawnTile != null) {
            player.setLocation(
                    new Location(
                            construction.getChunkX() * 8 + spawnTile.getX(),
                            construction.getChunkY() * 8 + spawnTile.getY(),
                            spawnTile.getPlane()
                    )
            );
        } else {
            player.setLocation(
                    construction.getWorldTile(
                            center.getX(),
                            center.getY(),
                            1
                    )
            );
        }
    }

    private void renderHouse() {
        construction.createLandscape();
        construction.createRooms();

        player.lock();

        final Location center = construction.getCenter();
        if (construction.getPortal() == null) {
            construction.setPortal(
                    construction.getWorldTile(
                            center.getX(),
                            center.getY(),
                            1
                    )
            );
        }

        construction.fillRooms();

        if (!construction.isBuildingMode()
                && !construction.isRenderDoorsHidden()) {
            construction.addDoors();
        }
    }

    private void waitForRegion() {
        final int regionId =
                (((construction.getChunkX() * 8) >> 6) << 8)
                        + ((construction.getChunkY() * 8) >> 6);

        final Region region = World.getRegion(regionId, true);

        WorldTasksManager.schedule(
                new ConstructionRegionReadyTask(
                        construction,
                        region
                ),
                0,
                0
        );
    }

    private void destroyAllocatedArea() {
        final ConstructionRuntimeState runtime =
                construction.runtimeState();
        final AllocatedArea allocatedArea = runtime.getAllocatedArea();

        if (allocatedArea != null) {
            MapBuilder.destroy(allocatedArea);
        }

        runtime.clearDynamicRegion();
    }
}
