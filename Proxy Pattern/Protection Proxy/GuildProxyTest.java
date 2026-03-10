import java.lang.reflect.Proxy;
import java.util.List;

public class GuildProxyTest {
    public static void main(String[] args) {
        GuildImpl realGuild=new GuildImpl("KnightOfByte", "owner123");

        Guild ownerProxy=(Guild) Proxy.newProxyInstance(
            realGuild.getClass().getClassLoader(),
            new Class[]{Guild.class},
            new GuildInvocationHandler(realGuild, "owner123")
            );

        Guild memberProxy=(Guild) Proxy.newProxyInstance(
            realGuild.getClass().getClassLoader(),
            new Class[]{Guild.class},
            new GuildInvocationHandler(realGuild, "memberA")
            );

        Guild guestProxy=(Guild) Proxy.newProxyInstance(
            realGuild.getClass().getClassLoader(),
            new Class[]{Guild.class},
            new GuildInvocationHandler(realGuild, "guestX")
            );
        ownerProxy.addMember("owner123", "memberA");

        memberProxy.addMember("memberA", "memberB");

        try{
            guestProxy.addMember("guestX", "memberC");
        }
        catch(Exception e){
            System.out.println("Guest add failed: "+e.getCause().getMessage());
        }

        ownerProxy.setDescription("We code and fight dragons","owner123");

        try{
            memberProxy.setDescription("I hacked description","memberA");
        }
        catch(Exception e){
            System.out.println("Member setDescription failed: "+e.getCause().getMessage());
        }

        ownerProxy.kickMember("owner123", "memberB");

        List<String> members=ownerProxy.getMembers();
        System.out.println("Members: "+members);
    }
}
