import java.util.*;
import spenefett.util.SFGUID;


public final class DfMountRecovery {
    private static final Map<khe,State> mounts=new WeakHashMap<khe,State>();
    private static final Map<Integer,Long> ownerDamage=new HashMap<Integer,Long>();
    private static final class State {long tick,damage;float health;State(long now,float hp){tick=damage=now;health=hp;}}
    static void damage(gcu target){
        if(target instanceof beo){beo player=(beo)target;ownerDamage.put(player.Kw().getGUID().getObjectSpaceGUID(),now());}
        else if(target instanceof khe){State state=mounts.get(target);if(state!=null)state.damage=now();}
    }
    private static long now(){return System.nanoTime()/1000000L;}
    public static void tick(khe mount){
        DfMountAbilities.tick(mount);
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||mount.aup()==null)return;
        float hp=mount.aup().q(352),max=mount.aup().q(354);long now=now();
        State state=mounts.get(mount);
        if(state==null){mounts.put(mount,new State(now,hp));return;}
        if(hp<state.health-.001f)state.damage=now;
        state.health=hp;
        if(now-state.tick<1000)return;
        long elapsed=Math.min(1000,now-state.tick);state.tick=now;
        SFGUID owner=mount.jG();Long hit=owner==null?null:ownerDamage.get(owner.getObjectSpaceGUID());
        long damaged=Math.max(state.damage,hit==null?0:hit);
        float heal=healing(hp,max,now-damaged,elapsed);
        if(heal>0){mount.aup().j(352,heal);state.health=mount.aup().q(352);}
    }
    static float healing(float hp,float max,long quietMs,long elapsedMs){
        if(hp<=0||max<=hp||quietMs<120000)return 0;
        return Math.min(max-hp,max*.005f*Math.max(0,Math.min(1000,elapsedMs))/1000f);
    }
}
