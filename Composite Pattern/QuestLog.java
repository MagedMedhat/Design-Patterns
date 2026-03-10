import java.util.ArrayList;
import java.util.List;

public class QuestLog {
    private final List<QuestComponent> quests=new ArrayList<>();

    public void addQuest(QuestComponent qc){
        quests.add(qc);
    }

    public void removeQuest(QuestComponent qc){
        quests.remove(qc);
    }

    public void showAll(){
        System.out.println("=== Quest Log ===");
        for(QuestComponent qc:quests){
            qc.showProgress("");
        }
    }
}
