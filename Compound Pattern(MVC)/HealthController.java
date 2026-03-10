public class HealthController {
    private HealthModel model;
    public HealthController(HealthModel model){
        this.model=model;
    }

    public void playerTakesDamage(int dmg){
        model.takeDamage(dmg);
    }

    public void playerHeals(int hp){
        model.heal(hp);
    }
}
