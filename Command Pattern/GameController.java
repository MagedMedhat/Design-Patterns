public class GameController {
    Command[] buttonCommands;

    public GameController(){
        buttonCommands=new Command[4];
    

    Command noCommand=new NoCommand();
    for(int i=0;i<buttonCommands.length;i++){
        buttonCommands[i]=noCommand;
    }
}

public void setCommand(int button,Command command){
    buttonCommands[button]=command;
}

public void pressButton(int button){
    System.out.println("Button "+button+": ");
    buttonCommands[button].execute();
}

}
