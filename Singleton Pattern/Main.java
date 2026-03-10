public class Main {
    public static void main(String[] args) {
        GameSetting setting=GameSetting.getInstance();

        setting.printSettings();

        setting.setDifficulty("Hard");
        setting.setResolution("1280x720");
        setting.setLanguage("Arabic");

        System.out.println("\nUpdated Settings:");
        setting.printSettings();

        GameSetting anotherRef=GameSetting.getInstance();
        System.out.println("\nChecking from another reference:");
        anotherRef.printSettings();
    }
}
