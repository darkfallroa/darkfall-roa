import java.util.*;
import dfhost.proxy.Roa64Inventory;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;


public final class DfRoa64GroundDrops {
    public static final int DROP_SLOT=-2147483548;
    private static final Map<SFGUID,List<SFGUID>> bags=new HashMap<SFGUID,List<SFGUID>>();
    private static final Set<SFGUID> splitBags=Collections.newSetFromMap(new WeakHashMap<SFGUID,Boolean>());
    private DfRoa64GroundDrops() { }
    static boolean allowedBinding(String value) { return value==null || "FULL_DROP".equalsIgnoreCase(value); }
    static boolean allowed(buk item,int depth) {
        if(item==null || depth>5 || item.Xa() || item.Xb() || lft.Km(item.br()))return false;
        dsy binding=item.js(4100);
        if(binding!=null && (!(binding instanceof eme) || !allowedBinding(((eme)binding).getStringValue())))return false;

        if(item.bVU()!=null && item.bVU().xB())for(Object child:item.bVU().xz()) {
            jyq value=((aji)child).xA();
            if(!(value instanceof buk) || !allowed((buk)value,depth+1))return false;
        }
        return true;
    }
    private static void refuse(fba manager,ctc request) {
        exv messages=manager.getMessageDelegator();
        hqm reply=(hqm)messages.a(7961,manager.getGUID(),request.cC());
        reply.eAN=false;reply.dZf=request.dZf;reply.dZg=request.dZg;
        reply.bu=request.ac();reply.b(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE);
        messages.w(reply);
    }
    private static void refuse(fba manager,ivt request) {
        exv messages=manager.getMessageDelegator();
        jvs reply=(jvs)messages.a(7970,manager.getGUID(),request.cC());
        messages.a(request,reply);
        reply.FO=request.FO;reply.eAN=false;reply.dZf=request.dZf;reply.dZg=request.dZg;
        reply.b(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE);
        messages.w(reply);
    }
    private static boolean valid(fba manager,SFGUID client,SFGUID source,SFGUID item) {
        return "roa64".equals(System.getProperty("dfhost.clientProfile"))
                && manager.aKg() instanceof beo && manager.rK() instanceof jua && manager.bro
                && client!=null && source!=null && item!=null
                && manager.aKg().getGUID().getObjectSpaceGUID()==client.getObjectSpaceGUID()
                && !manager.aKi();
    }
    static boolean validSplit(int available,int keep,int drop) {
        return keep>0 && drop>0 && (long)keep+drop==available;
    }
    static boolean isSplitDrop(SFGUID target) { return splitBags.contains(target); }

    private static duc prepare(fba manager,beo owner,buk item,SFGUID container) {
        if(item==null || !container.equals(item.rL()) || !allowed(item,0)
                || owner.bu()==null || !owner.bbg())return null;
        exv messages=manager.getMessageDelegator();
        List<SFGUID> active=bags.get(owner.getGUID());
        if(active==null){active=new ArrayList<SFGUID>();bags.put(owner.getGUID(),active);}
        for(Iterator<SFGUID> i=active.iterator();i.hasNext();)if(messages.aKm().bkz().br(i.next())==null)i.remove();
        if(active.size()>=8)return null;

        duc bag=DfRoa64DroppedItem.create(messages,item.getResourceName());
        bag.bu().setPosition(new SFVector3(owner.bu().getPosition()));
        bag.bu().setRotation(owner.bu().getRotation());
        messages.a(bag);
        if(bag.eR().rK()==null || !bag.eR().rK().isInitialized())return null;
        manager.fGT=messages.yx().TotalTime;
        active.add(bag.getGUID());
        return bag;
    }

    public static boolean handle(fba manager,ctc request) {
        if(request.GU!=DROP_SLOT)return false;
        if(request.dZh!=null || !valid(manager,request.cC(),request.dZf,request.dZg)) {
            refuse(manager,request);return true;
        }
        beo owner=(beo)manager.aKg();gxu inventory=(gxu)manager.rK();
        SFGUID itemId=bvd.d(manager.getGUID().getNodeID(),request.dZg);
        SFGUID container=bvd.d(manager.getGUID().getNodeID(),request.dZf);
        buk item=inventory.e(itemId);
        duc bag=prepare(manager,owner,item,container);
        if(bag==null){refuse(manager,request);return true;}
        request.dZf=container;request.dZg=itemId;request.GU=-1;request.dZj=null;
        request.dZh=bag.eR().rK().getGUID();request.dZi=request.dZh;
        manager.aLP().a(request.cC(),request);
        dkh.c(3,"Roa64GroundDrops","Queued existing-item transfer to public bag "+bag.getGUID()+" resource="+item.br()+" quantity="+item.eo());
        return true;
    }

    public static boolean handle(fba manager,ivt request) {
        if(request.FO!=Roa64Inventory.SPLIT_GROUND_DROP ||
                !"roa64".equals(System.getProperty("dfhost.clientProfile")))return false;
        if(request.dZh!=null || request.dZi!=null || request.jjm!=null || request.jjn!=null ||
                !valid(manager,request.cC(),request.dZf,request.dZg) || manager.aKj()) {
            refuse(manager,request);return true;
        }
        int node=manager.getGUID().getNodeID();
        SFGUID container=bvd.d(node,request.dZf);
        SFGUID itemId=bvd.d(node,request.dZg);
        buk item=((gxu)manager.rK()).e(itemId);
        if(item==null || !item.zu() || !validSplit(item.eo(),request.jjl,request.eKO)) {
            refuse(manager,request);return true;
        }
        duc bag=prepare(manager,(beo)manager.aKg(),item,container);
        if(bag==null){refuse(manager,request);return true;}
        request.FO=2;
        request.dZf=container;request.dZg=itemId;request.GU=-1;
        request.dZh=bag.eR().rK().getGUID();request.dZi=request.dZh;
        splitBags.add(request.dZh);
        manager.aLP().a(request.cC(),request);
        dkh.c(3,"Roa64GroundDrops","Queued stack split to public bag "+bag.getGUID()+" resource="+item.br()+" quantity="+request.eKO);
        return true;
    }
}
