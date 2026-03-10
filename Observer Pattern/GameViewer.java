public class GameViewer implements Observer , DisplayElement {
    private TwitchStreamer streamer;
    private String gameName;

    public GameViewer(TwitchStreamer streamer){
        this.streamer=streamer;
        streamer.registerObserver(this);
    }

    @Override
    public void update(){
        this.gameName=streamer.getGame();
        display();
    }

    public void display(){
    System.out.println("[GameViewer] Streamer is now playing: " + gameName);
    }
}
