import java.util.ArrayList;
import java.util.List;

public class TwitchStreamer implements Subject{
    private List<Observer> observers;
    private String game;
    private String title;
    private int viewerCount;

    public TwitchStreamer(){
        observers=new ArrayList<>();
    }

    public void registerObserver(Observer o){
        observers.add(o);
    }

    public void removeObserver(Observer o){
        observers.remove(o);
    }

    public void notifyObservers(){
        for (Observer o : observers) {
        o.update();
        }
    }

    public void setStreamData(String game,String title,int viewerCount){
        this.game=game;
        this.title=title;
        this.viewerCount=viewerCount;
        notifyObservers();
    }

    public String getGame(){
        return game;
    }

    public String getTitle(){
        return title;
    }

    public int getViewerCount(){
        return viewerCount;
    }
}
