public class Game {
    public static void main(String[] args) {
        RespawnRoutine warrior=new WarriorRespawn();
        RespawnRoutine mage=new MageRespawn();
        RespawnRoutine rogue=new RogueRespawn();
        
        System.out.println("== Warrior Respawn ==");
        warrior.respawn();
        
        System.out.println("== Mage Respawn ==");
        mage.respawn();

        System.out.println("== Rogue Respawn ==");
        rogue.respawn();
    }
}
