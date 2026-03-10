public class ViewerCountViewer implements Observer , DisplayElement {
    private TwitchStreamer streamer;
    private int latestCount;
    public ViewerCountViewer(TwitchStreamer streamer){
        this.streamer=streamer;
        streamer.registerObserver(this);
    }


    @Override
    public void update(){
        this.latestCount=streamer.getViewerCount();
        display();
    }
    
    public void display(){
        System.out.println("[ViewerCountViewer] Current viewers: " + latestCount);
    }
}
