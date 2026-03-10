public class GameTest {
    public static void main(String[] args) {
        
        Player player=new Player(new WalkBehavior(), new PunchBehavior());
        player.display();

        System.out.println("\n-- Initial Behavior --");
        player.performMove();
        player.performAttack();

        System.out.println("\n-- Power-up Collected! Changing Behaviors --");
        player.setMoveBehavior(new FlyBehavior());
        player.setAttackBehavior(new ShootBehavior());

        player.performMove();
        player.performAttack();

        System.out.println("\n-- Final Upgrade --");
        player.setMoveBehavior(new TeleportBehavior());
        player.setAttackBehavior(new MagicSpellBehavior());

        player.performMove();
        player.performAttack();
    }
}
