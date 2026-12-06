package il.ac.tau.cs.software1.inventory;

import java.util.Arrays;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] items;
	private int size;

	public NaiveInventory() {
		this.items = new Collectible[INITIAL_CAPACITY];
		this.size = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (size == items.length) {
			int newCapacity = items.length == 0 ? INITIAL_CAPACITY : items.length * 2;
			items = Arrays.copyOf(items, newCapacity);
		}
		items[size++] = collectible;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.0f;
		for (int i = 0; i < size; i++) {
			Collectible item = items[i];
			if (item != null) {
				totalWeight += item.getWeight();
			}
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return size;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
