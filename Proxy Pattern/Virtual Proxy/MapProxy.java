public class MapProxy implements GameMap{
    private volatile BigMap realMap;
    private final String levelName;
    private volatile boolean loading =false;

    public MapProxy(String levelName){
        this.levelName=levelName;
    }

    @Override
    public void render(){
        if(realMap!=null){
            realMap.render();
            return;
        }

        System.out.println("[MapProxy] Map is loading... showing minimap placeholder:");
        System.out.println("[MapPrody] ~~~ MINIMAP (placeholder) ~~~");

        if(!loading){
            loading=true;
            new Thread(()->{
                realMap=new BigMap(levelName);
            }).start();
        }
    }

    @Override
    public int getWidth(){
        return (realMap!=null)?realMap.getWidth():10;
    }

    @Override
    public int getHeight(){
        return (realMap!=null)?realMap.getHeight():4;
    }
}
