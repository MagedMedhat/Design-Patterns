public class GameOverView implements HealthObserver {
    @Override
    public void updateHealth(int health,int maxHealth){
        if(health<=0){
            System.out.println("[GAME OVER] Player has died. Respawn?");
            System.exit(0);
        }
    }
}
