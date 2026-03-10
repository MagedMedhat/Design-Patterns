import java.util.Random;

public class BigMap implements GameMap {
    private final int width;
    private final int height;
    private final String[][] tiles;

    public BigMap(String levelName){
        System.out.println("[BigMap] Loading level '"+levelName+"' (this will take a bit)...");
        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException ignored){}
        this.width=40;
        this.height=10;
        this.tiles=new String[height][width];
        Random r=new Random();
        for(int y=0;y<height;y++){
            for(int x=0;x<width;x++){
                tiles[y][x]=(r.nextInt(10)<2)?"#":"."; // pretend terrain
            }
        }
        System.out.println("[BigMap] Level loaded.");
    }


    @Override
    public void render(){
        for(int y=0;y<height;y++){
            StringBuilder sb=new StringBuilder();
            for(int x=0;x<width;x++){
                sb.append(tiles[y][x]);
            }
            System.out.println(sb.toString());
        }
    }

    @Override
    public int getWidth(){
        return width;
    }
    @Override
    public int getHeight(){
        return height;
    }
}
