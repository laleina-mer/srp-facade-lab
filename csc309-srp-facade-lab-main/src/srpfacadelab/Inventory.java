package srpfacadelab;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventory {
    private final List<Item> items;

    public Inventory() {
        items = new ArrayList<Item>();
    }

    public boolean canCarry(Item item, int carryingCapacity) {
        return getTotalWeight() + item.getWeight() <= carryingCapacity;
    }

    public boolean alreadyContainsUniqueItem(Item item) {
        if (!item.isUnique()) {
            return false;
        }

        for (Item inventoryItem: items) {
            if (inventoryItem.getId() == item.getId()) {
                return true;
            }
        }

        return false;
    }

    public void add(Item item) {
        items.add(item);
    }

    public int getTotalWeight() {
        int sum = 0;

        for (Item item: items) {
            sum += item.getWeight();
        }

        return sum;
    }

    public int calculateArmour() {
        int armour = 0;

        for (Item item: items) {
            armour += item.getArmour();
        }

        return armour;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }
}
