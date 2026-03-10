import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class GuildImpl implements Guild {
    private final String name;
    private String description;
    private final String ownerId;
    private final List<String> members=new ArrayList<>();

    public GuildImpl(String name,String ownerId){
        this.name=name;
        this.ownerId=ownerId;
        members.add(ownerId);
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public String getDescription() {
        return description;
    }
    @Override
    public void setDescription(String desc,String userId) {
        this.description = desc;
        System.out.println("[GuildImpl] Description set by "+userId);
    }

    public List<String> getMembers() {
        return Collections.unmodifiableList(members);
    }

    @Override
    public void addMember(String userId,String newMemberId){
        members.add(newMemberId);
        System.out.println("[GuildImpl] "+newMemberId+" added by "+userId);

    }
    @Override
    public void kickMember(String userId,String targetId){
        members.remove(targetId);
        System.out.println("[GuildImpl] "+targetId+" kicked by "+userId);
    }
    @Override
    public void disband(String userId){
        members.clear();
        System.out.println("[GuildImpl] Guild disbanded by "+userId);
    }

    public String getOwnerId(){
        return ownerId;
    }


    
}
