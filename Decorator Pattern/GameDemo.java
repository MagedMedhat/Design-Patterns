public class GameDemo {
    public static void main(String[] args) {
        Enemy goblin=new HugeGoblin();
        goblin=new PowerUp(goblin);
        goblin=new ArmorUp(goblin);
        goblin=new PoisonEffect(goblin);

        System.out.println("=== HugeGoblin Stats ===");
        System.out.println("Description: " + goblin.getDescription());
        System.out.println("Attack: " + goblin.getAttack());
        System.out.println("Defense: " + goblin.getDefense());

        System.out.println();

        Enemy skeleton=new SkeletonKing();
        skeleton=new RageMode(skeleton);
        skeleton=new PoisonEffect(skeleton);

        System.out.println("=== SkeletonKing Stats ===");
        System.out.println("Description: " + skeleton.getDescription());
        System.out.println("Attack: " + skeleton.getAttack());
        System.out.println("Defense: " + skeleton.getDefense());
    }
}
