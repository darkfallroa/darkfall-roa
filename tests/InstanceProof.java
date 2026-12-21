import java.lang.reflect.Field;
public final class InstanceProof {
    static void check(String cls,String key) throws Exception {
        Field f=Class.forName(cls).getDeclaredField(key);
        f.setAccessible(true);
        if(!f.getBoolean(null))throw new AssertionError(cls+" "+key);
        System.out.println(cls+" "+key+" enabled");
    }
    public static void main(String[] args)throws Exception{
        System.setProperty("dfhost.df64instance","roa");
        System.setProperty("dfhost.df64host","gl300");
        System.setProperty("dfhost.df64private","1");
        System.setProperty("dfhost.plinko.dir",args[0]);
        for(String k:new String[]{"combat.arrowReplay","combat.clientRayReports","movementClock.mobPlayback","movementClock.playerPlayback","ai.patrolIdleRecovery"})
            System.setProperty("dfhost."+k,"true");
        check("dfhost.services.ArrowReplay","ENABLED");
        check("dfhost.cluster.RayContact","ENABLED");
        check("dfhost.services.CastMotion","MOB_SMOOTH");
        check("dfhost.frontend.FrontendHost","PLAYER_PLAYBACK");
        check("dfhost.frontend.FrontendHost","MOB_SMOOTH");
        check("dfhost.frontend.FrontendHost","MOB_PLAYBACK");
        DfPlinko.register();
        check("DfPlinko","registered");
        if(DfDiscordChat.class.getDeclaredFields().length!=0)throw new AssertionError();
        System.out.println("DfDiscordChat inert");
    }
}
