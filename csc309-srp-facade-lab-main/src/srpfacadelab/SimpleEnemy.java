package srpfacadelab;

public class SimpleEnemy implements IEnemy {

    private int health;
    private String name;

    public SimpleEnemy(String name){
        this.name = name;
    }

    @Override
    public void takeDamage(int amount){
        // meant to be the simplest
        // allowing negative health
        health -= amount;
    }

    public String getName(){
        return name;
    }

}
