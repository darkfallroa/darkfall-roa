import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;


public final class DfRoa64DroppedItem extends duc {
    private boolean populated,picking;
    private double retryAfter;
    private int diagnostics;
    @Override protected boolean awaitingInitialLoot() { return !populated; }
    private void diagnostic(String reason) {
        if(diagnostics++<8)dkh.c(3,"Roa64GroundDrops","Pickup "+reason+" bag="+getGUID());
    }

    public static DfRoa64DroppedItem create(exv messages,String label) {
        DfRoa64DroppedItem bag=new DfRoa64DroppedItem();
        bag.setGUID(messages.bk(bvd.cVs));bag.ad(600.0);bag.S(lft.kYc);bag.gn(true);
        eme name=new eme();name.setType(1328);name.ib(label);bag.aup().d(name);
        kbz mesh=(kbz)jqf.a(SFMeshObjectConstants$MeshTypes.MESH_FOR_CORPSE);
        mesh.setGUID(messages.bk(bag.getGUID()));mesh.setFileName("special\\player_dropped_item_001.xml");
        mesh.nw(true);bag.b(mesh);
        le inventory=new le();inventory.setGUID(messages.bk(bag.getGUID()));inventory.ya(1);
        inventory.d(SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER);
        bag.eR().setGUID(messages.bk(bag.getGUID()));bag.eR().a(inventory);inventory.setObjectType(95);
        return bag;
    }

    static boolean inReach(SFVector3 player,SFVector3 bag) {
        return player!=null && bag!=null && SFVector3.distanceSquared(player,bag)<=6.5f*6.5f;
    }

    @Override public void receiveMessage(SFMessageBase message) {
        if(message.caC()==9988) {
            diagnostic("use received");
            pickup((hxd)message);

            akt reply=(akt)MessageDelegator.a(9989,getGUID(),message.cC());
            reply.aEY=false;MessageDelegator.w(reply);return;
        }
        if(message.caC()==4878)return;
        if(message.caC()==7961) {
            picking=false;retryAfter=MessageDelegator.yx().TotalTime+.25;
            hqm reply=(hqm)message;
            dkh.c(3,"Roa64GroundDrops","Direct pickup transaction completed success="+reply.eAN+" bag="+getGUID());
            return;
        }
        super.receiveMessage(message);
    }

    private void pickup(hxd request) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")) || picking
                || MessageDelegator.yx().TotalTime<retryAfter || request.my==null || request.ano<=0)return;
        Object session=MessageDelegator.aKm().bkz().br(request.my);
        if(!(session instanceof jis)){diagnostic("player session not found");return;}
        jis persistent=(jis)session;beo player=persistent.bQR();
        if(player==null || player.Kw().kP()==null || player.Kw().kP().getNodeID()!=request.ano
                || !player.bbg() || player.bu()==null || bu()==null
                || !inReach(player.bu().getPosition(),bu().getPosition())
                || !(player.eR().rK() instanceof jua) || eR().rK().ccX().bnt()){diagnostic("session/range/busy validation refused");return;}
        kna inventory=eR().rK();aji root=inventory.ccW().api();
        if(root==null || !root.xB()){diagnostic("inventory root empty");return;}
        buk item=null;
        for(Object child:root.xz()) {
            jyq value=((aji)child).xA();
            if(value instanceof buk){item=(buk)value;break;}
        }
        if(item==null){diagnostic("no inventory item");return;}
        jua target=(jua)player.eR().rK();
        ctc move=(ctc)MessageDelegator.a(7960,getGUID(),eR().getGUID());
        move.dZf=item.rL();move.dZg=item.getGUID();move.dZh=target.getGUID();
        move.dZi=target.getGUID();move.GU=-1;
        populated=true;picking=true;
        diagnostic("transfer queued");
        ((fba)eR()).aLP().a(getGUID(),move);
    }

    @Override public void doTick(SFGameTime time) {
        super.doTick(time);
        if(eR().rK()==null)return;
        if(!eR().rK().isEmpty())populated=true;
        if(populated && !picking && eR().rK().isEmpty() && !eR().rK().ccX().bnt()) {
            MessageDelegator.bv(eR().getGUID());MessageDelegator.bv(getGUID());
        }
    }
}
