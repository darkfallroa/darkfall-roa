import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


final class DfSlayerSouls {
    static final int ESSENCE=4112, CAP=2_500_000;
    private static final String[] EXCLUDED={"r_Pets","r_Pets Flying","r_Companions"};
    private static final Map<beo,RecentKills> recent=new WeakHashMap<beo,RecentKills>();

    static boolean eligiblePath(int path){
        return path==1||path==2||path==3||path==5||path==7;
    }

    static int gain(float hp,float bonus,int balance,float roll){
        if(!Float.isFinite(hp)||hp<=0)return 0;

        double raw=Math.max(1,0.004f*Math.pow(hp,1.3f))*(1+(Float.isFinite(bonus)?Math.max(0,bonus):0)/100.0);
        int room=CAP-Math.max(0,balance);
        if(room<=0)return 0;
        if(raw>=room)return room;
        int whole=(int)raw;
        return whole+(roll<raw-whole?1:0);
    }

    static boolean monster(int resource){
        if(resource<=0||!hsj.bvJ().isDescendant(resource,lft.kYd))return false;
        for(String name:EXCLUDED){
            int root=hsj.bvJ().getType(name);
            if(root>0&&hsj.bvJ().isDescendant(resource,root))return false;
        }
        return true;
    }

    static void award(beo body,SFGUID victim,int resource,SFVector3 at){
        if(!monster(resource))return;
        int path=DfSlayerTrials.learnPath(body);
        if(path==0||!recent.computeIfAbsent(body,b->new RecentKills()).first(victim,System.nanoTime()))return;
        DfMasteryAbilities.killed(body);
        float hp=DfSlayerResources.bry(resource);
        DfSlayerTrials.award(body,path,hp);
        int balance=DfSlayer.get(body,ESSENCE);
        int amount=gain(hp,DfSlayer.stat(body,3),balance,
                java.util.concurrent.ThreadLocalRandom.current().nextFloat());
        if(amount<=0)return;
        int total=Math.max(0,balance)+amount;
        DfSlayer.set(body,ESSENCE,total);
        DfFigurinePlacement.say(body,"[slayer-soul] "+total+"|"+amount+(at==null?"":"|"+at.x+"|"+at.y+"|"+at.z));
        dfhost.HostBridge.hostLog("slayer soul: resource="+resource+" gain="+amount+" pool="+total);
    }

    static final class RecentKills {
        private final LinkedHashMap<SFGUID,Long> ids=new LinkedHashMap<SFGUID,Long>();
        boolean first(SFGUID victim,long now){
            Long previous=ids.get(victim);
            if(previous!=null&&now-previous<5_000_000_000L)return false;
            ids.remove(victim);
            ids.put(victim,now);
            if(ids.size()>64)ids.remove(ids.keySet().iterator().next());
            return true;
        }
    }
}
