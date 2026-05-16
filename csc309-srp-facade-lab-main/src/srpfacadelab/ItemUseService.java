package srpfacadelab;

import java.util.List;

public class ItemUseService {
    private final IGameEngine gameEngine;

    public ItemUseService(IGameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public void useItem(RpgPlayer player, Item item) {
        if (item.getName().equals("Stink Bomb")) {
            List<IEnemy> enemies = gameEngine.getEnemiesNear(player);

            if (enemies == null) {
                return;
            }

            for (IEnemy enemy: enemies) {
                enemy.takeDamage(100);
            }
        }
    }
}
