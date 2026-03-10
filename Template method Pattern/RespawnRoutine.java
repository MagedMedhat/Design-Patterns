public abstract class RespawnRoutine {
    public final void respawn(){
        resetHealth();
        placeAtCheckpoint();
        restoreInventory();
        respawnEffect();
        System.out.println("Respawn complete!\n");
    }


    protected abstract void resetHealth();
    protected abstract void placeAtCheckpoint();
    protected abstract void restoreInventory();

    protected void respawnEffect(){}

}
