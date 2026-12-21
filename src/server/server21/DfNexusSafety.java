import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.util.SFGUID;


public final class DfNexusSafety {
    private static final Map<hxe,Reservation> pending=new WeakHashMap<hxe,Reservation>();
    private static int serial=1000;
    private static final class Reservation {
        beo body; gxu inventory; buk item; ajo lease; long started; boolean expired; int phase,tag;
    }
    private DfNexusSafety() { }
    private static Object field(hxe owner,String name)throws Exception {
        Field f=hxe.class.getDeclaredField(name);f.setAccessible(true);return f.get(owner);
    }
    private static void flag(hxe owner,String name,boolean value)throws Exception {
        Field f=hxe.class.getDeclaredField(name);f.setAccessible(true);f.setBoolean(owner,value);
    }
    private static void clearPair(hxe owner)throws Exception {
        for(String name:new String[]{"iDZ","iEa"}){Field f=hxe.class.getDeclaredField(name);f.setAccessible(true);f.set(owner,null);}
        Field count=hxe.class.getDeclaredField("iEg");count.setAccessible(true);count.setInt(owner,0);
    }
    private static void remove(hxe owner,htk object)throws Exception {
        if(object==null)return;
        Method m=hxe.class.getDeclaredMethod("c",htk.class);m.setAccessible(true);m.invoke(owner,object);
    }
    private static void release(Reservation r) {
        if(r!=null&&r.inventory.ccX().b(r.item.getGUID(),r.lease))
            r.inventory.ccX().a(r.item.getGUID(),r.lease);
    }
    public static boolean ready(hxe owner) { return !pending.containsKey(owner); }
    public static int tag(hxe owner,int phase) {
        Reservation r=pending.get(owner);
        if(r==null||phase<1||phase>3)throw new IllegalStateException("Unreserved Nexus creation");
        if(serial==Integer.MAX_VALUE)serial=1000;
        r.phase=phase;r.tag=++serial;r.started=System.currentTimeMillis();return r.tag;
    }
    public static void reserve(jis player,kja request,hxe owner) {
        Reservation r=null;
        try {
            beo body=player.bQR();gxu inventory=body==null?null:DfLootBoxes.inventory(body);
            if(inventory==null||pending.containsKey(owner))throw new IllegalStateException("Placement already pending");
            buk item=null;
            for(Object entry:inventory.ccW().aoX().values()) {
                jyq value=((aji)entry).xA();
                if(value instanceof buk&&((buk)value).br()==request.ResourceType&&((buk)value).eo()>0
                        &&inventory.ccX().ix(value.getGUID())){item=(buk)value;break;}
            }
            if(item==null)throw new IllegalStateException("Nexus item is unavailable");
            ajo lease=inventory.ccX().iA(item.getGUID());
            if(lease==null)throw new IllegalStateException("Nexus item is busy");
            r=new Reservation();r.body=body;r.inventory=inventory;r.item=item;r.lease=lease;
            r.started=System.currentTimeMillis();pending.put(owner,r);

            dmz reply=new dmz();reply.ewz=true;owner.receiveMessage(reply);
        } catch(Exception error) {
            release(r);pending.remove(owner);
            try{flag(owner,"iEn",false);flag(owner,"iEk",false);flag(owner,"iEl",false);}catch(Exception ignored){}
            if(player.bQR()!=null)DfFigurinePlacement.say(player.bQR(),"Nexus placement failed; your item was kept.");
            dfhost.HostBridge.hostLog("nexus: reservation refused: "+error);
        }
    }
    public static boolean created(hxe owner,hvc reply) {
        try {
            Reservation r=pending.get(owner);

            if(r==null||reply.ac()!=r.tag){remove(owner,reply.iBx);return false;}
            int phase=r.phase;reply.j(phase);
            boolean success=r!=null&&!r.expired&&reply.iBx!=null
                &&r.body.Kw()!=null&&r.body.Kw().bQR()==r.body&&DfLootBoxes.inventory(r.body)==r.inventory
                &&r.inventory.e(r.item.getGUID())==r.item&&r.item.eo()>0
                &&r.inventory.ccX().b(r.item.getGUID(),r.lease);

            if(phase==2&&success)return true;
            pending.remove(owner);
            release(r);
            if(success)success=r.inventory.A(r.item.getGUID(),1);
            if(success) {
                DfFigurinePlacement.say(r.body,phase==1?"Nexus entrance placed. Place its exit at least 10 metres away."
                    :"Nexus pair created. The entrance activates in 60 seconds; use the entrance unarmed to travel.");
                dfhost.HostBridge.hostLog("nexus: committed phase="+phase+" owner="+r.body.getGUID());return true;
            }
            if(phase==3) {
                boolean activating=(Boolean)field(owner,"iEm");
                remove(owner,reply.iBx);
                if(activating) {
                    remove(owner,(htk)field(owner,"iEa"));clearPair(owner);flag(owner,"iEm",false);

                    beo body=r.body;
                    if(body!=null){buk refund=DfTownProjects.make(body,"r_Nexus Entrance Item",1);
                        if(!DfLootBoxes.inventory(body).x(refund))throw new IllegalStateException("Nexus entrance refund failed");}
                }
                return false;
            }
            remove(owner,reply.iBx);flag(owner,"iEk",false);flag(owner,"iEl",false);
            if(r!=null)DfFigurinePlacement.say(r.body,"Nexus placement failed; your item was kept.");
            return false;
        } catch(Exception error) {
            dfhost.HostBridge.hostLog("nexus: creation recovery failed: "+error);return false;
        }
    }
    public static void tick(hxe owner) {
        Reservation r=pending.get(owner);
        if(r!=null&&!r.expired&&System.currentTimeMillis()-r.started>30000) {
            release(r);r.expired=true;
            DfFigurinePlacement.say(r.body,"Nexus placement timed out; your item was kept.");
            hvc failure=new hvc();failure.j(r.tag);created(owner,failure);
        }
    }
    public static void useResult(spenefett.gamelogic.message.SFMessageBase value) {
        if(value instanceof fbt){fbt reply=(fbt)value;
            dfhost.HostBridge.hostLog("nexus: use result="+reply.cW+" landing="+reply.fUx);}
    }
}
