public class Main {
    public static void main(String[] args) {
        SimpleQuest findKey=new SimpleQuest("Find the Key",10);
        SimpleQuest unlockCell=new SimpleQuest("Unlock the Cell",15);
        SimpleQuest defeatGuard =new SimpleQuest("Defeat the Guard",20);
        SimpleQuest escortMayor=new SimpleQuest("Escort the Mayor to Safety",25);

        QuestGroup freeMayor=new QuestGroup("Free the Mayor",50);
        freeMayor.add(findKey);
        freeMayor.add(unlockCell);
        freeMayor.add(defeatGuard);

        QuestGroup mainQuestline=new QuestGroup("Main Questline",100);
        mainQuestline.add(freeMayor);
        mainQuestline.add(escortMayor);

        QuestLog log=new QuestLog();
        log.addQuest(mainQuestline);

        log.showAll();

        System.out.println("\n--- Player progresses ---\n");
        findKey.markComplete();
        unlockCell.markComplete();
        defeatGuard.markComplete();

        System.out.println();

        log.showAll();

        System.out.println("\n--- Now finishing escort task ---\n");

        escortMayor.markComplete();

        log.showAll();

        if(freeMayor.isCompleted()){
            freeMayor.giveReward();
        }

        if(mainQuestline.isCompleted()){
            mainQuestline.giveReward();
        }
    }
}
