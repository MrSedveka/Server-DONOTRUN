package com.zenyte.game.content.skills.construction.dialogue;

import com.zenyte.game.content.skills.construction.RoomReference;
import com.zenyte.game.world.entity.player.Player;
import com.zenyte.game.world.entity.player.dialogue.Dialogue;
import com.zenyte.game.world.object.WorldObject;

/**
 * Confirms removal of one built furniture placement.
 *
 * @author Kris | 22. nov 2017 : 5:22.29
 */
public final class RemoveObjectD extends Dialogue {

	private final WorldObject object;

	public RemoveObjectD(
			final Player player,
			final WorldObject object
	) {
		super(player);
		this.object = object;
	}

	@Override
	public void buildDialogue() {
		options(
				"Remove the " + object.getName() + "?",
				"Remove it.",
				"No, keep it."
		).onOptionOne(() -> {
			finish();
			final RoomReference room =
					player.getConstruction().getReference(object);
			if (room != null) {
				player.getConstruction().removeObject(room, object);
			}
		}).onOptionTwo(this::finish);
	}
}
