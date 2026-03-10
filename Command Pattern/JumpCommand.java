public class JumpCommand implements Command {
    Player player;

    public JumpCommand(Player player){
        this.player=player;
    }

    public void execute(){
        player.jump();
    }
}
