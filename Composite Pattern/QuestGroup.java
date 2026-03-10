import java.util.ArrayList;
import java.util.List;

public class QuestGroup extends QuestComponent {
    private final List<QuestComponent> children=new ArrayList<>();
    private final int xpBonus;

    public QuestGroup(String name,int xpBonus){
        super(name);
        this.xpBonus=xpBonus;
    }

    @Override
    public void add(QuestComponent qc){
        children.add(qc);
    }

    @Override
    public void remove(QuestComponent qc){
        children.remove(qc);
    }

    @Override
    public QuestComponent getChild(int i){
        return children.get(i);
    }

    @Override
    public boolean isCompleted(){
        for(QuestComponent qc:children){
            if(!qc.isCompleted()){
                return false;
            }
        }
        return true;
    }

    @Override
    public void showProgress(String indent){
        String status=isCompleted()?"[✓]":"[ ]";
        System.out.println(indent+status+" "+name);
        for(QuestComponent qc:children){
            qc.showProgress(indent+"  ");
        }
        if(isCompleted()){
            System.out.println(indent+" Group reward: "+xpBonus+ " XP available.");
        }
    }

    @Override
    public void giveReward(){
        if(isCompleted()){
            System.out.println("Grorup completed: "+name+" (+" +xpBonus+" XP bouns)");
        }
        else{
            throw new IllegalStateException("Cannot give reward: group not completed.");
        }
    }
}
