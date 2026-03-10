public class TitleViewer implements Observer , DisplayElement {
    private TwitchStreamer streamer;
    private String latestTitle;

    public TitleViewer(TwitchStreamer streamer){
        this.streamer=streamer;
        streamer.registerObserver(this);
    }

    @Override
    public void update(){
        this.latestTitle=streamer.getTitle();
        display();
    }
    
    public void display(){
        System.out.println("[TitleViewer] Stream title: \"" + latestTitle + "\"");
    }
}
