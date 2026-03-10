import java.util.ArrayList;
import java.util.List;

public class PlayerHealth implements HealthModel{
    private int health;
    private int maxHealth;
    private List<HealthObserver> observers=new ArrayList<>();

    public PlayerHealth(int maxHealth){
        this.maxHealth=maxHealth;
        this.health=maxHealth;
    }

    @Override
    public int getHealth(){
        return health;
    }

    @Override
    public void takeDamage(int amount){
        health=Math.max(0, health-amount);
        notifyObservers();
    }

    @Override
    public void heal(int amount){
        health=Math.min(maxHealth, health+amount);
        notifyObservers();
    }

    @Override
    public void registerObserver(HealthObserver o){
        observers.add(o);
    }

    @Override
    public void removeObserver(HealthObserver o){
        observers.remove(o);
    }

    @Override
    public void notifyObservers(){
        for(HealthObserver o:observers){
            o.updateHealth(health,maxHealth);
        }
    }
}
