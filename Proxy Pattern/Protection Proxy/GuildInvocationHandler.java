import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class GuildInvocationHandler implements InvocationHandler {
    private final GuildImpl guild;
    private final String actorId;

    public GuildInvocationHandler(GuildImpl guild,String actorId){
        this.guild=guild;
        this.actorId=actorId;
    }

    @Override
    public Object invoke(Object proxy,Method method,Object[] args) throws Throwable{
        String m=method.getName();
        if(m.startsWith("get")){
            return method.invoke(guild, args);
        }

        if(m.equals("setDescription")){
            if(!actorId.equals(guild.getOwnerId())){
                throw new IllegalAccessException("Only owner can change description.");
            }
            return method.invoke(guild, args);
        }

        if(m.equals("addMember")){
            if(!guild.getMembers().contains(actorId)){
                throw new IllegalAccessException("Only members may add.");
            }
            return method.invoke(guild, args);
        }

        if(m.equals("kickMember")){
            if(!actorId.equals(guild.getOwnerId())){
                throw new IllegalAccessException("Only owner can kick members.");
            }
            return method.invoke(guild, args);
        }

        if(m.equals("disband")){
            if(!actorId.equals(guild.getOwnerId())){
                throw new IllegalAccessException("Only owner can disband the guild.");
            }
            return method.invoke(guild, args);
        }
        return null;
    }
}
