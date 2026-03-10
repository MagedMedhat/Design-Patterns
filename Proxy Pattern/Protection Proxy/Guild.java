import java.util.List;

public interface Guild {

    String getName();
    String getDescription();
    void setDescription(String desc,String userId);
    List<String> getMembers();
    void addMember(String userId,String targetId);
    void kickMember(String userId,String targetId);
    void disband(String userId);

}
