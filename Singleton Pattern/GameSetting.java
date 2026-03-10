public class GameSetting {
    private static GameSetting instance;

    private String difficulty;
    private String resolution;
    private String language;

    private GameSetting(){
        this.difficulty="Easy";
        this.resolution="1920x1080";
        this.language="English";

    }

    public static GameSetting getInstance(){
        if(instance==null){
            instance=new GameSetting();
        }
        return instance;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void printSettings(){
        System.out.println("Game Settings:");
        System.out.println("Difficulty: "+ difficulty);
        System.out.println("Resolution: "+ resolution);
        System.out.println("Language: "+language);
    }
}
