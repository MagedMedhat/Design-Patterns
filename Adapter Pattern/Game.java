public class Game {
    public static void main(String[] args) {
        System.out.println("=== New Game Engine Starting ===");
        ModernMonster dragon=new RetorDragonAdapter(new RetroDragon());

        dragon.attack();
        dragon.move();
    }
}
