public class TwitchApp {
    public static void main(String[] args) {
        TwitchStreamer streamer=new TwitchStreamer();

        GameViewer gameFan=new GameViewer(streamer);
        ViewerCountViewer viewerTracker=new ViewerCountViewer(streamer);
        TitleViewer titleFan=new TitleViewer(streamer);

        System.out.println("=== Stream goes live ===");
        streamer.setStreamData("Elden Ring", "Let's beat this boss!", 1200);

        System.out.println("\n=== Stream updated ===");
        streamer.setStreamData("Hades", "Speedrun practice!", 1800);
        System.out.println("\n=== Stream updated ===");
        streamer.setStreamData("Doom","Surviving Ultra Nightemer difficulty", 2000);
    }
}