public class WarriorRespawn extends RespawnRoutine {
    @Override
    protected void resetHealth(){
        System.out.println("Warrior's health restored to FULL!");
    }

    @Override
    protected void placeAtCheckpoint(){
        System.out.println("Warrior respawns at the frontline camp.");
    }

    @Override
    protected void restoreInventory(){
        System.out.println("Restoring heavy armor and broadsword.");
    }

    @Override
    protected void respawnEffect(){
        System.out.println("The warrior lets out a battle cry,sword glows brightly!");
    }
}
