package com.zenyte.game.content.skills.construction;

import com.zenyte.game.world.entity.pathfinding.events.player.ObjectEvent;
import com.zenyte.game.world.entity.pathfinding.strategy.ObjectStrategy;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.object.ObjectAction;
import com.zenyte.game.world.object.ObjectHandler;
import com.zenyte.game.world.object.WorldObject;

/**
 * Construction-specific object interaction contract.
 *
 * <p>The normal {@link ObjectAction} entry point is routed to the owning
 * player's active POH only after the object has been reached and validated.</p>
 */
public interface ObjectInteraction extends ObjectAction {

	/**
	 * Construction interactions are handled through the routed overload below.
	 */
	@Override
	default void handleObjectAction(
			final Player player,
			final WorldObject object,
			final String name,
			final int optionId,
			final String option
	) {
		// Intentionally empty. The route-aware handle method invokes the
		// Construction-specific overload after resolving the active room.
	}

	void handleObjectAction(
			Player player,
			Construction construction,
			RoomReference reference,
			WorldObject object,
			int optionId,
			String option
	);

	@Override
	default void handle(
			final Player player,
			final WorldObject object,
			final String name,
			final int optionId,
			final String option
	) {
		if (player == null || object == null) {
			return;
		}

		player.setRouteEvent(
				new ObjectEvent(
						player,
						new ObjectStrategy(object),
						() -> {
							player.stopAll();
							player.faceObject(object);

							if (!ObjectHandler.handleOptionClick(player, optionId, object)) {
								return;
							}

							if (!(player.getControllerManager().getController()
									instanceof ConstructionController)) {
								return;
							}

							final Construction construction = player.getConstruction();
							if (construction == null) {
								return;
							}

							final RoomReference reference =
									construction.getReference(object);
							if (reference == null) {
								return;
							}

							handleObjectAction(
									player,
									construction,
									reference,
									object,
									optionId,
									option
							);
						}
				)
		);
	}
}