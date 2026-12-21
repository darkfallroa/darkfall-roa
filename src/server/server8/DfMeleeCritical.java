import java.util.Map;
import java.util.WeakHashMap;


public final class DfMeleeCritical {
    static final class Streak {
        int count, last = -1;
        boolean critical;
        spenefett.util.SFGUID target;
        boolean ready() { return count == 4; }
        boolean landed(int session) {
            if(session==last)return critical;
            last=session;critical=ready();count=(count+1)%5;return critical;
        }
    }
    private static final Map<beo,Streak> states=new WeakHashMap<beo,Streak>();

    public static synchronized void initialize(beo player) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||player==null)return;
        biu power=player.aup().ju(10400);
        if(power==null){power=new biu();power.setType(10400);player.aup().d(power);}
        power.hT(0);
        states.remove(player);
    }

    public static synchronized void publishInitial(beo player) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||player==null)return;
        biu power=player.aup().ju(10400);
        if(power==null)return;
        awd update=(awd)player.getMessageDelegator().a(12045,player.getGUID(),bvd.cVY);
        update.RV=2;update.NQ=new int[]{1};update.jZ=new dsy[]{power.FF()};
        player.getMessageDelegator().d(update);
    }
    static Streak state(beo player) {
        Streak streak=states.get(player);
        if(streak==null){streak=new Streak();states.put(player,streak);}return streak;
    }
    public static synchronized boolean ready(boolean original,dcm skill,oe params) {

        return original;
    }
    public static synchronized boolean landed(beo player,fsm hit) {
        if(player==null||!ownHit(player.getGUID(),hit)||!arc.fj(hit.IY))return false;
        Streak streak=state(player);
        boolean critical=streak.landed(hit.hQ);
        biu power=player.aup().ju(10400);
        if(power==null){power=new biu();power.setType(10400);player.aup().d(power);}
        player.aup().az(10400,streak.count);
        return critical;
    }

    public static synchronized void resolved(beo player,fsp reply) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||player==null||reply==null
                ||!reply.gRa||reply.hQ<=0||!arc.fj(reply.SkillType))return;
        spenefett.util.SFGUID target=reply.cC();
        if(target==null||target.equalsObjectSpace(player.getGUID()))return;
        Streak streak=state(player);
        if(streak.last==reply.hQ)return;
        if(streak.target==null||!streak.target.equals(target))streak.count=0;
        streak.target=target;streak.landed(reply.hQ);
        if(player.aup().ju(10400)==null){biu power=new biu();power.setType(10400);player.aup().d(power);}
        player.aup().az(10400,streak.count);
    }
    public static void legacyAdvance(ajj counter,spenefett.util.SFGUID target) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))counter.bp(target);
    }
    public static synchronized void reset(beo player) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||player==null)return;
        states.remove(player);
        if(player.aup().ju(10400)!=null)player.aup().az(10400,0);
    }
    static boolean ownHit(spenefett.util.SFGUID player,fsm hit) {
        return healthDamage(hit)&&player!=null&&hit.IW!=null&&hit.IW.equalsObjectSpace(player);
    }
    static boolean healthDamage(fsm hit) {
        return hit!=null&&hit.Type==2&&hit.AttributeType==352&&hit.Magnitude<0
                &&Float.isFinite(hit.Magnitude)&&hit.hQ>0;
    }
    private DfMeleeCritical() { }
}
