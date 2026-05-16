package srpfacadelab;

public class RpgPlayer {
    public static final int MAX_CARRYING_CAPACITY = 1000;

    private final PlayerStats playerStats;
    private final Inventory inventory;
    private final InventoryService inventoryService;
    private final DamageService damageService;
    private final ItemUseService itemUseService;

    public RpgPlayer(IGameEngine gameEngine) {
        playerStats = new PlayerStats();
        inventory = new Inventory();
        ItemEffectService itemEffectService = new ItemEffectService(gameEngine);
        inventoryService = new InventoryService(inventory, playerStats, itemEffectService);
        damageService = new DamageService(gameEngine, inventory, playerStats);
        itemUseService = new ItemUseService(gameEngine);
    }

    public void useItem(Item item) {
        itemUseService.useItem(this, item);
    }

    public boolean pickUpItem(Item item) {
        return inventoryService.pickUpItem(item);
    }

    public void takeDamage(int damage) {
        damageService.takeDamage(damage);
    }

    public int getHealth() {
        return playerStats.getHealth();
    }

    public void setHealth(int health) {
        playerStats.setHealth(health);
    }

    public int getMaxHealth() {
        return playerStats.getMaxHealth();
    }

    public void setMaxHealth(int maxHealth) {
        playerStats.setMaxHealth(maxHealth);
    }

    public int getArmour() {
        return playerStats.getArmour();
    }

    public int getCarryingCapacity() {
        return playerStats.getCarryingCapacity();
    }
}
