import spenefett.util.SFGUID;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;


public final class DfGridInventory {
    private static int weightReports;
    static boolean storage(SFInventoryConstants$InventoryType type){return type!=null && (type==SFInventoryConstants$InventoryType.INVENTORY_BACKPACK || type.name().startsWith("INVENTORY_BANK"));}
    private static boolean eligible(kna inventory){return "roa64".equals(System.getProperty("dfhost.clientProfile")) && storage(inventory.ccU());}
    public static int capacity(int type){
        return 0;
    }
    public static float scale(boolean eligible,float normal){return eligible && normal>0 && Float.isFinite(normal)?normal*2:normal;}
    public static float weight(kna inventory,float normal){
        boolean eligible="roa64".equals(System.getProperty("dfhost.clientProfile")) && inventory.isServerObject() && inventory.ccU()==SFInventoryConstants$InventoryType.INVENTORY_BACKPACK;
        float changed=scale(eligible,normal);
        if(changed!=normal && weightReports++<4)dfhost.HostBridge.hostLog("grid inventory: backpack carry limit "+normal+" -> "+changed);
        return changed;
    }
    public static boolean transfer(gxu inventory,SFGUID parent){
        if(!eligible(inventory))return true;
        aji node=inventory.ccW().fp(parent);return room(node,null);
    }
    public static boolean accept(gxu inventory,SFGUID parent,int type){
        if(!eligible(inventory))return true;
        aji node=inventory.ccW().fp(parent);
        boolean allowed=!special(node) || ((!satchel(node) || !lft.Km(type)) && room(node,null));
        if(!allowed && !room(node,null))tell(inventory,null);return allowed;
    }
    public static boolean split(gxu inventory,fah request){
        if(!eligible(inventory) || request.Mc==null)return true;
        aji target=inventory.ccW().fp(request.Mc);
        if(room(target,request.Mb==null?null:inventory.fo(request.Mb)))return true;
        tell(inventory,request.cC());inventory.b(request.cC(),10,false,request.ac());return false;
    }
    public static boolean move(jua inventory,dao request){
        if(!eligible(inventory) || request.dZi==null || request.Mb==null)return true;
        aji target=inventory.ccW().fp(request.dZi);jyq item=inventory.fo(request.Mb);
        if(item!=null && item.bVU()!=null && item.bVU().xy()==target)return true;
        if(room(target,item))return true;
        tell(inventory,request.cC());inventory.b(request.cC(),12,false,request.ac());return false;
    }
    public static boolean add(kna inventory,jyq item,aji parent){
        if(inventory.isServerObject())DfTalismans.prepare(item);
        if(!eligible(inventory) || !inventory.Initialized)return true;
        boolean allowed=room(parent,item);if(!allowed && !room(parent,null))tell(inventory,null);return allowed;
    }
    static boolean room(aji parent,jyq item){
        if(parent==null || parent.xA() instanceof cip || !(parent.xA() instanceof buk))return true;
        int slots=capacity(((buk)parent.xA()).br());if(slots==0)return true;
        if(satchel(parent) && item instanceof buk && lft.Km(((buk)item).br()))return false;
        return (parent.xB()?parent.xz().size():0)<slots;
    }
    private static final java.util.Map<kna,Long> notices=new java.util.WeakHashMap<kna,Long>();
    private static void tell(kna inventory,SFGUID requester){
        long now=System.currentTimeMillis();Long previous=notices.get(inventory);if(previous!=null && now-previous<1000)return;notices.put(inventory,now);
        if(inventory.aKg() instanceof beo){DfFigurinePlacement.say(inventory.aKg(),"Bag is full.");return;}
        SFGUID id=inventory.getGUID();
        if(id!=null){kof owner=inventory.getMessageDelegator().br(new SFGUID(id.getNodeID(),id.getObjectSpaceGUID(),50));if(owner instanceof beo){DfFigurinePlacement.say(owner,"Bag is full.");return;}}
        if(requester!=null){
            heu note=(heu)inventory.getMessageDelegator().a(2305,inventory.getGUID(),bvd.i(bvd.cXO,requester.getNodeID()));
            note.a(spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);note.aKO=new hbe[]{new lns("Bag is full.")};inventory.getMessageDelegator().w(note);
        }
    }
    private static boolean special(aji node){return node!=null && !(node.xA() instanceof cip) && node.xA() instanceof buk && capacity(((buk)node.xA()).br())>0;}
    private static boolean satchel(aji node){return node!=null && node.xA() instanceof buk && ((buk)node.xA()).br()>=104470 && ((buk)node.xA()).br()<=104474;}
    private DfGridInventory(){}
}
