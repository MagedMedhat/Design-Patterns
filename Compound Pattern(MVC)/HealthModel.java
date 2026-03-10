public interface HealthModel {
    int getHealth();
    void takeDamage(int amount);
    void heal(int amount);
    void registerObserver(HealthObserver o);
    void removeObserver(HealthObserver o);
    void notifyObservers();
}
