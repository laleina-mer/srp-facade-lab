package srpfacadelab;

public class DamageService {
    private final IGameEngine gameEngine;
    private final Inventory inventory;
    private final PlayerStats playerStats;

    public DamageService(IGameEngine gameEngine, Inventory inventory, PlayerStats playerStats) {
        this.gameEngine = gameEngine;
        this.inventory = inventory;
        this.playerStats = playerStats;
    }

    public void takeDamage(int damage) {
        int adjustedDamage = damage;

        if (isUnencumbered()) {
            adjustedDamage = (int) Math.ceil(adjustedDamage * 0.75);
        }

        if (adjustedDamage < playerStats.getArmour()) {
            gameEngine.playSpecialEffect("parry");
        }

        int damageToDeal = adjustedDamage - playerStats.getArmour();

        if (damageToDeal < 0) {
            damageToDeal = 0;
        }

        playerStats.takeDamage(damageToDeal);
        gameEngine.playSpecialEffect("lots_of_gore");
    }

    private boolean isUnencumbered() {
        return inventory.getTotalWeight() < playerStats.getCarryingCapacity() / 2;
    }
}
