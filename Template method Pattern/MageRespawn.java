public class MageRespawn extends RespawnRoutine {
    @Override
    protected void resetHealth(){
        System.out.println("Mage's health restored to 70%.");
    }

    @Override
    protected void placeAtCheckpoint(){
        System.out.println("Mage respawn at the enchanted tower.");
    }

    @Override
    protected void restoreInventory(){
        System.out.println("Restoring staff and mana potions.");
    }

    @Override
    protected void respawnEffect(){
        System.out.println("Magical sparkles surround the mage as arcane runes glow.");
    }
}
