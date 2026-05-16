package srpfacadelab;

public class ItemEffectService {
    private final IGameEngine gameEngine;

    public ItemEffectService(IGameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public void playPickUpEffect(Item item) {
        if (item.isRare() && item.isUnique()) {
            gameEngine.playSpecialEffect("blue_swirly");
        }
        else if (item.isRare()) {
            gameEngine.playSpecialEffect("cool_swirly_particles");
        }
    }

    public void playHealingEffect(Item item) {
        if (item.getHeal() > 500) {
            gameEngine.playSpecialEffect("green_swirly");
        }
    }
}
