public class RogueRespawn extends RespawnRoutine {
    @Override
    protected void resetHealth() {
        System.out.println("Rogue's health restored to 50% (high risk, high reward).");
    }

    @Override
    protected void placeAtCheckpoint() {
        System.out.println("Rogue respawns at the shadow outpost.");
    }

    @Override
    protected void restoreInventory() {
        System.out.println("Restoring daggers and smoke bombs.");
    }

    @Override
    protected void respawnEffect() {
        System.out.println("A puff of smoke — the rogue reappears in stealth.");
    }
}
