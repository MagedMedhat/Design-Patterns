public class HealthSystemDemo {
    public static void main(String[] args) {
        PlayerHealth model=new PlayerHealth(100);
        HealthController controller=new HealthController(model);

        HealthBarView bar=new HealthBarView();
        GameOverView gameOver=new GameOverView();

        model.registerObserver(bar);
        model.registerObserver(gameOver);

        controller.playerTakesDamage(30);
        controller.playerHeals(15);
        controller.playerTakesDamage(70);
        controller.playerTakesDamage(20);
    }
}
