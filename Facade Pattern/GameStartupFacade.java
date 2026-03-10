public class GameStartupFacade {
    private GraphicsEngin graphics;
    private SoundEngine sound;
    private PhysicsEngine physics;
    private AIEngine ai;

    public GameStartupFacade(){
        graphics=new GraphicsEngin();
        sound=new SoundEngine();
        physics=new PhysicsEngine();
        ai=new AIEngine();
    }

    public void startGame(){
        System.out.println("=== Starting Game ===");
        graphics.loadGraphics();
        sound.loadSounds();
        physics.initPhysics();
        ai.initAI();
        System.out.println("Game started successfully");
    }

    public void shutdownGame(){
        System.out.println("=== Shutting Down Game ===");
        graphics.releaseGraphics();
        sound.muteSounds();
        physics.stopPhysics();
        ai.disableAI();
        System.out.println("Game shutdown complete!");
    }
}
