public class MapProxyTest {
    public static void main(String[] args) throws Exception {
        System.out.println("Player starting. Creating map Proxy...");
        GameMap map=new MapProxy("DungeonOfDoom");
        map.render();

        System.out.println("Player explores other UI...");
        Thread.sleep(2500);

        System.out.println("\nPlayer returns to map screen:");
        map.render();
    }
}
