package com.zenyte.game.content.skills.construction;

import com.zenyte.game.model.MinimapState;
import com.zenyte.game.model.ui.InterfacePosition;
import com.zenyte.game.task.WorldTask;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.region.Region;

import static com.zenyte.game.content.skills.construction.ConstructionConstants.ENTER_SOUND;

/**
 * Completes the transition into a POH after its dynamic region is available.
 */
final class ConstructionRegionReadyTask implements WorldTask {

    private final Construction construction;
    private final Player player;
    private final Region region;

    ConstructionRegionReadyTask(
            final Construction construction,
            final Region region
    ) {
        this.construction = construction;
        this.player = construction.getPlayer();
        this.region = region;
    }

    @Override
    public void run() {
        if (player.isLoadingRegion() || region.getLoadStage() != 2) {
            return;
        }

        player.unlock();
        player.getInterfaceHandler().closeInterface(
                InterfacePosition.OVERLAY
        );
        player.getPacketDispatcher().sendSoundEffect(ENTER_SOUND);
        player.getPacketDispatcher().sendMinimapState(
                MinimapState.ENABLED
        );
        construction.refreshHouseOptions();
        stop();
    }
}
