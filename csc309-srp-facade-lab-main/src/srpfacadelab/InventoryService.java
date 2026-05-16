package srpfacadelab;

public class InventoryService {
    private final Inventory inventory;
    private final PlayerStats playerStats;
    private final ItemEffectService itemEffectService;

    public InventoryService(Inventory inventory, PlayerStats playerStats, ItemEffectService itemEffectService) {
        this.inventory = inventory;
        this.playerStats = playerStats;
        this.itemEffectService = itemEffectService;
    }

    public boolean pickUpItem(Item item) {
        if (!inventory.canCarry(item, playerStats.getCarryingCapacity())) {
            return false;
        }

        if (inventory.alreadyContainsUniqueItem(item)) {
            return false;
        }

        if (item.getHeal() > 0) {
            playerStats.heal(item.getHeal());
            itemEffectService.playHealingEffect(item);
            return true;
        }

        itemEffectService.playPickUpEffect(item);
        inventory.add(item);
        playerStats.setArmour(inventory.calculateArmour());

        return true;
    }
}
