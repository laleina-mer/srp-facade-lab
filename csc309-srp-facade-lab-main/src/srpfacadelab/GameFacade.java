package srpfacadelab;

public class GameFacade {
    private final RpgPlayer player;

    public GameFacade(IGameEngine gameEngine) {
        player = new RpgPlayer(gameEngine);
    }

    public RpgPlayer getPlayer() {
        return player;
    }

    public boolean pickUpItem(Item item) {
        return player.pickUpItem(item);
    }

    public void useItem(Item item) {
        player.useItem(item);
    }

    public void takeDamage(int damage) {
        player.takeDamage(damage);
    }

    public int getHealth() {
        return player.getHealth();
    }

    public void setHealth(int health) {
        player.setHealth(health);
    }

    public int getMaxHealth() {
        return player.getMaxHealth();
    }

    public void setMaxHealth(int maxHealth) {
        player.setMaxHealth(maxHealth);
    }

    public int getArmour() {
        return player.getArmour();
    }

    public int getCarryingCapacity() {
        return player.getCarryingCapacity();
    }
}
