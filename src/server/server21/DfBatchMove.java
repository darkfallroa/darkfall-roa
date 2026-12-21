import java.util.*;
import spenefett.util.SFGUID;
import dfhost.world.BatchDestroyPlan;
import dfhost.world.BatchMovePlan;


public final class DfBatchMove {
    private static boolean registered;
    public static void register(){
        if(registered||!"roa64".equals(System.getProperty("dfhost.clientProfile")))return;
        registered=true;
        DfChatCommands.register("movebatch","TOKEN SOURCE INVENTORY TARGET INVENTORY TYPE COUNT HASH","matching-item storage transfer",
            new String[]{"Used by Alt-drag between your bags, backpack and open personal bank."},DfChatCommands.PLAYER,
            new DfChatCommands.Handler(){public void run(DfChatCommands.Ctx c){runBatch(c);}});
    }
    private static boolean same(SFGUID a,SFGUID b){return a!=null&&b!=null&&(a.getGUID()&0x0000ffffffffffffL)==(b.getGUID()&0x0000ffffffffffffL);}
    private static boolean identifies(fba manager,SFGUID request){
        return manager!=null&&manager.rK()!=null&&(same(manager.rK().getGUID(),request)||same(manager.getGUID(),request)||same(manager.aKg().getGUID(),request));
    }
    private static aji container(gxu inventory,SFGUID requested){
        aji node=inventory.ccW().fp(bvd.d(inventory.getGUID().getNodeID(),requested));
        if(node==null||node!=inventory.ccW().api()&&(!(node.xA() instanceof buk)||!((buk)node.xA()).zv()||((buk)node.xA()).Xa()||((buk)node.xA()).Xb()))
            throw new IllegalArgumentException("Choose a normal storage container.");
        return node;
    }
    private static void reply(beo body,String token,String result){DfFigurinePlacement.say(body,"[move-ui] "+token+"|"+result.replace('\n',' '));}
    static void runBatch(DfChatCommands.Ctx c){
        final beo body=DfChatCommands.body(c.pso);if(body==null)return;
        String token=c.args.length>0?c.args[0]:"invalid";if(!token.matches("[a-z0-9]{1,20}"))return;
        final Map<Long,buk> matches=new LinkedHashMap<Long,buk>();
        gxu destination=null;
        SFGUID destinationParent=null;
        try{
            if(c.args.length!=8||!body.bbg())throw new IllegalArgumentException("Storage transfer is unavailable.");
            hnd player=body.Kx();hty bank=player==null?null:player.bsI();
            if(!(body.eR() instanceof fba))throw new IllegalArgumentException("Your inventory is unavailable.");
            fba backpack=(fba)body.eR(),storage=bank!=null&&bank.eR() instanceof fba?(fba)bank.eR():null;
            SFGUID sourceId=new SFGUID(Long.parseLong(c.args[2])),targetId=new SFGUID(Long.parseLong(c.args[4]));
            final fba from=identifies(backpack,sourceId)?backpack:identifies(storage,sourceId)?storage:null;
            final fba to=identifies(backpack,targetId)?backpack:identifies(storage,targetId)?storage:null;
            if(from==null||to==null)throw new IllegalArgumentException("Choose your own bags, backpack or bank.");
            if(from==storage||to==storage)DfRoa64Wallet.requireBank(body);
            if(!from.bro||!to.bro||from.aKj()||to.aKj())throw new IllegalArgumentException("An inventory action is already running.");
            final gxu source=(gxu)from.rK(),target=(gxu)to.rK();destination=target;
            if(source.getGUID().getNodeID()!=target.getGUID().getNodeID())throw new IllegalArgumentException("Bank storage is changing servers. Reopen it before transferring a batch.");
            final aji origin=container(source,new SFGUID(Long.parseLong(c.args[1])));
            final aji arrival=container(target,new SFGUID(Long.parseLong(c.args[3])));
            if(origin==arrival)throw new IllegalArgumentException("The items are already in that container.");
            destinationParent=arrival.xA().getGUID();
            final boolean within=source==target;
            final SFGUID sourceLock=within?source.getGUID():origin.xA().getGUID();
            final int type=Integer.parseInt(c.args[5]);int count=Integer.parseInt(c.args[6]);String hash=c.args[7];
            if(type<=0||count<1||count>BatchDestroyPlan.MAX||!hash.matches("[a-f0-9]{64}"))throw new IllegalArgumentException("Invalid transfer batch.");
            for(Object row:source.ccW().aoX().values()){
                jyq value=((aji)row).xA();
                if(value instanceof buk&&((buk)value).br()==type&&same(value.rL(),origin.xA().getGUID()))matches.put(value.getGUID().getGUID(),(buk)value);
            }
            int capacity=arrival.xA() instanceof buk?DfGridInventory.capacity(((buk)arrival.xA()).br()):0;
            if((capacity>0&&(arrival.xB()?arrival.xz().size():0)+count>capacity)||!within&&target.ccW().aoX().size()+count>2000)
                throw new IllegalArgumentException("There is not enough room for the whole batch.");
            if(arrival.xA() instanceof buk&&((buk)arrival.xA()).br()>=104470&&((buk)arrival.xA()).br()<=104474&&lft.Km(type))
                throw new IllegalArgumentException("That item cannot go in this bag.");
            double weight=target.ccW().apn();
            if(!within)for(buk item:matches.values())weight+=item.getWeight()*item.eo();
            if(!Double.isFinite(weight)||!within&&to==backpack&&target.ccV()>0&&weight>target.ccV()+.001)throw new IllegalArgumentException("The whole batch would exceed your carry limit.");
            final ajo[] locks=new ajo[2];
            long[] ids=new long[matches.size()];int index=0;for(Long id:matches.keySet())ids[index++]=id;
            long started=System.nanoTime();
            int moved=BatchMovePlan.execute(ids,count,hash,new BatchMovePlan.Backend(){
                public void validate(long id){
                    buk item=matches.get(id);
                    if(item==null||source.e(item.getGUID())!=item||!same(item.rL(),origin.xA().getGUID())||!from.gz(item.getGUID())
                            ||item.Xa()||item.Xb()||!source.ccX().ix(item.getGUID())||item.bVU()!=null&&item.bVU().xB()
                            ||!within&&target.e(item.getGUID())!=null||!DfGridInventory.accept(target,arrival.xA().getGUID(),item.br()))
                        throw new IllegalArgumentException("A matching item is locked, equipped, protected, or is a filled bag. Nothing moved.");
                    for(aji parent=arrival;parent!=null;parent=parent.xy())if(same(parent.xA().getGUID(),item.getGUID()))
                        throw new IllegalArgumentException("A bag cannot be placed inside itself.");
                    if(item.zv()&&arrival.getDepth()+item.bVU().xF()>5)throw new IllegalArgumentException("The bag nesting limit would be exceeded.");
                }
                public boolean lock(){
                    locks[0]=source.ccX().iA(sourceLock);if(locks[0]==null)return false;
                    if(within)return true;
                    locks[1]=target.ccX().iA(arrival.xA().getGUID());
                    if(locks[1]!=null)return true;
                    source.ccX().a(sourceLock,locks[0]);locks[0]=null;return false;
                }
                public void move(long id){
                    buk item=matches.get(id);
                    if(within){source.b(item,arrival);if(!same(item.rL(),arrival.xA().getGUID()))throw new IllegalStateException("The item could not be placed in the bag.");return;}
                    ng tree=new ng();tree.GT=item;tree.GU=-1;
                    if(!source.b(item,false)||source.e(item.getGUID())!=null)throw new IllegalStateException("The source item could not be moved.");
                    if(!target.a(tree,arrival.xA().getGUID(),false)||target.e(item.getGUID())!=item)throw new IllegalStateException("The destination refused an item.");
                }
                public void restore(long id){
                    buk item=matches.get(id);
                    if(within){if(!same(item.rL(),origin.xA().getGUID()))source.b(item,origin);return;}
                    if(source.e(item.getGUID())==item)return;
                    if(target.e(item.getGUID())==item&&!target.b(item,false))throw new IllegalStateException("Could not return an item from the destination.");
                    ng tree=new ng();tree.GT=item;tree.GU=-1;
                    if(!source.a(tree,origin.xA().getGUID(),false)||source.e(item.getGUID())!=item)throw new IllegalStateException("An item needs recovery; contact an admin.");
                }
                public void unlock(){
                    if(locks[1]!=null)target.ccX().a(arrival.xA().getGUID(),locks[1]);
                    if(locks[0]!=null)source.ccX().a(sourceLock,locks[0]);
                }
            });
            from.fGU=to.fGU=from.getMessageDelegator().yx().TotalTime;
            reply(body,token,"ok|"+moved);
            dfhost.HostBridge.hostLog("inventory: bulk moved "+moved+" matching stacks in "+((System.nanoTime()-started)/1000000)+" ms");
        }catch(Exception failure){
            int moved=0;if(destination!=null)for(buk item:matches.values())if(destination.e(item.getGUID())==item&&same(item.rL(),destinationParent))moved++;
            reply(body,token,"error|"+moved+" stacks moved. "+String.valueOf(failure.getMessage()).replace('|',' '));
            if(failure.getSuppressed().length>0)dfhost.HostBridge.hostLog("inventory: bulk move recovery failure: "+failure+" "+Arrays.toString(failure.getSuppressed()));
        }
    }
    private DfBatchMove(){}
}
