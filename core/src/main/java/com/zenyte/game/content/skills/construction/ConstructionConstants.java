package com.zenyte.game.content.skills.construction;

import com.zenyte.game.item.Item;
import com.zenyte.game.world.entity.Location;
import com.zenyte.game.world.entity.SoundEffect;
import com.zenyte.game.world.entity.masks.Animation;
import com.zenyte.game.world.object.WorldObject;


/**
 * Shared immutable values and small helpers used by the Construction system.
 *
 * <p>The public array constants are retained for compatibility with the
 * existing house-generation code. New code should prefer the guarded helper
 * methods when selecting decoration-specific values.</p>
 *
 * @author Kris | 7. march 2018 : 2:43.08
 * @see <a href="https://www.rune-server.ee/members/kris/">Rune-Server profile</a>
 * @see <a href="https://rune-status.net/members/kris.354/">Rune-Status profile</a>
 */
public final class ConstructionConstants {

	private static final String DOOR_HOTSPOT_NAME = "Door hotspot";

	public static final Location CENTER = new Location(26, 27, 1);
	public static final Location SMALL_CENTER = new Location(18, 20, 1);
	public static final Location MEDIUM_CENTER = new Location(26, 28, 1);
	public static final Location LARGE_CENTER = new Location(34, 36, 1);

	public static final int EXIT_PORTAL = 4525;

	public static final Item WATERING_CAN = new Item(5331);

	public static final SoundEffect ENTER_SOUND = new SoundEffect(984);

	public static final Animation REG_ANIM = new Animation(3676);
	public static final Animation FLOOR_ANIM = new Animation(3683);
	public static final Animation SHELF_ANIM = new Animation(3684);
	public static final Animation WATERING_ANIM = new Animation(2293);

	/**
	 * Each entry contains:
	 * x, y, rotation, opposite x, opposite y.
	 */
	public static final int[][] DOOR_POSITIONS = {
			{3, 0, 3, 3, -1},
			{4, 0, 3, 4, -1},
			{0, 4, 0, -1, 4},
			{0, 3, 0, -1, 3},
			{7, 3, 2, 8, 3},
			{7, 4, 2, 8, 4},
			{4, 7, 1, 4, 8},
			{3, 7, 1, 3, 8}
	};

	/**
	 * Nail priority from strongest to weakest.
	 */
	public static final int[] NAILS = {
			4824,
			4823,
			4822,
			4821,
			1539,
			4820,
			4819
	};

	public static final int[] DOOR_IDS = {
			13100,
			13118,
			13118,
			13107,
			13118,
			14751,
			27084
	};

	public static final int[] WALL_IDS = {
			13098,
			1902,
			1415,
			13111,
			13011,
			13116,
			27082
	};

	private ConstructionConstants() {
		throw new IllegalStateException("Utility class");
	}

	/**
	 * Returns whether the supplied object is a Construction door hotspot.
	 */
	public static boolean isDoor(final WorldObject object) {
		if (object == null || object.getDefinitions() == null) {
			return false;
		}
		final String name = object.getDefinitions().getName();
		return name != null && DOOR_HOTSPOT_NAME.equalsIgnoreCase(name);
	}

	/**
	 * Returns whether the item ID is one of the supported Construction nails.
	 */
	public static boolean isNail(final int itemId) {
		for (final int nailId : NAILS) {
			if (nailId == itemId) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Returns the base door object for the selected house decoration.
	 */
	public static int getDoorId(final int decoration) {
		return DOOR_IDS[requireDecorationIndex(decoration)];
	}

	/**
	 * Returns the wall object for the selected house decoration.
	 */
	public static int getWallId(final int decoration) {
		return WALL_IDS[requireDecorationIndex(decoration)];
	}

	/**
	 * Returns a defensive copy of one door-position definition.
	 */
	public static int[] getDoorPosition(final int index) {
		if (index < 0 || index >= DOOR_POSITIONS.length) {
			throw new IndexOutOfBoundsException("Invalid door-position index: " + index);
		}
		return DOOR_POSITIONS[index].clone();
	}

	private static int requireDecorationIndex(final int decoration) {
		if (decoration < 0 || decoration >= DOOR_IDS.length || decoration >= WALL_IDS.length) {
			throw new IllegalArgumentException("Invalid house decoration index: " + decoration);
		}
		return decoration;
	}
}