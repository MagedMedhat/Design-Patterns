public class Main {
    public static void main(String[] args) {
        GameStartupFacade gameFacade=new GameStartupFacade();
        gameFacade.startGame();
        System.out.println();
        gameFacade.shutdownGame();
    }
}
