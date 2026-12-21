import java.util.*;
import spenefett.util.SFVector3;
import dfhost.world.WorldEditStore;


public final class DfPortalGem {
    static final String RESOURCE="r_Sanguine Portal Gem";
    static final long LIFETIME=60000L;
    static final int MAX_PORTALS=128;
    static final class Entry { dqt portal;long expires; }
    private static final Map<String,Entry> live=new LinkedHashMap<String,Entry>();
    private static long serial;
    static Map<String,dqt> portals(){
        Map<String,dqt> result=new TreeMap<String,dqt>();
        for(Map.Entry<String,Entry> e:live.entrySet())result.put(e.getKey(),e.getValue().portal);
        return result;
    }
    public static ayz onUse(yr function,ayz message){
        if(!(message instanceof ghu) || message.caC()!=9239 || message.SourceObjectGUID==null
                || !message.SourceObjectGUID.equalsObjectSpace(function.GUID))return message;
        kof object=function.MessageDelegator.br(message.SourceObjectGUID);
        if(!(object instanceof beo))return message;
        beo body=(beo)object;
        gxu inventory=body.eR()==null?null:(gxu)body.eR().rK();
        buk gem=inventory==null?null:inventory.e(((ghu)message).hoB);
        if(gem==null || !RESOURCE.equals(hsj.bvJ().getName(gem.br())))return message;
        boolean ok=false;
        try{ok=use(body,inventory,gem);}
        catch(Exception error){dfhost.HostBridge.hostLog("portal-gem: use failed: "+error);DfFigurinePlacement.say(body,"The portal could not open. Please try again.");}
        if(message.Cq())DfTesterToken.reply(function,message,ok);
        return null;
    }
    static boolean use(beo body,gxu inventory,buk gem)throws Exception{
        keb state=body.iH()==null?null:body.iH().LI();
        if(body.Kw()==null || body.bu()==null || state==null || !state.isAlive() || state.bXY()
                || body.KB() || !inventory.ccX().ix(gem.getGUID()) || gem.eo()!=1
                || live.size()>=MAX_PORTALS){
            DfFigurinePlacement.say(body,"You cannot open a portal right now. The gem was not consumed.");return false;
        }
        SFVector3 destination=DfRecall.bindstoneSpawn("Sanguine");
        if(destination==null){DfFigurinePlacement.say(body,"Sanguine is unavailable. The gem was not consumed.");return false;}
        SFVector3 position=body.bu().getPosition();
        String key="temporary-gem-"+(++serial);

        String spec=WorldEditStore.position(position.x,position.y,position.z)+"|"
            +WorldEditStore.position(destination.x,destination.y,destination.z)+"|Sanguine Bindstone";
        dqt portal=DfWorldEditor.createPortal(key,spec);

        if(!inventory.it(gem.getGUID())){portal.selfDestruct();return false;}
        Entry entry=new Entry();entry.portal=portal;entry.expires=System.currentTimeMillis()+LIFETIME;
        live.put(key,entry);DfWorldEditor.refreshTravel();
        DfFigurinePlacement.say(body,"Portal opened to Sanguine for 60 seconds. Step clear, then walk through.");
        dfhost.HostBridge.hostLog("portal-gem: created "+key+" owner="+body.Kw().getGUID().getObjectSpaceGUID()+" expires="+entry.expires+" destination="+destination);
        return true;
    }
    static boolean expired(long now,long deadline){return now>=deadline;}
    public static void tick(){
        long now=System.currentTimeMillis();boolean changed=false;
        for(Iterator<Map.Entry<String,Entry>> i=live.entrySet().iterator();i.hasNext();){
            Map.Entry<String,Entry> e=i.next();if(!expired(now,e.getValue().expires))continue;
            e.getValue().portal.selfDestruct();i.remove();changed=true;
            dfhost.HostBridge.hostLog("portal-gem: expired "+e.getKey());
        }
        if(changed)DfWorldEditor.refreshTravel();
    }
}
