import java.util.*;
import spenefett.util.SFGUID;
import dfhost.world.BatchDestroyPlan;


public final class DfBatchDestroy {
    private static boolean registered;
    public static void register(){
        if(registered||!"roa64".equals(System.getProperty("dfhost.clientProfile")))return;
        registered=true;
        DfChatCommands.register("destroybatch","TOKEN CONTAINER INVENTORY TYPE COUNT HASH","confirmed matching-item destruction",
            new String[]{"Used by the inventory's confirmed bulk-destroy action."},DfChatCommands.PLAYER,
            new DfChatCommands.Handler(){public void run(DfChatCommands.Ctx c){runBatch(c);}});
    }
    private static boolean same(SFGUID a,SFGUID b){return a!=null&&b!=null&&(a.getGUID()&0x0000ffffffffffffL)==(b.getGUID()&0x0000ffffffffffffL);}
    private static boolean ownedInventory(gxu inventory,fba manager,SFGUID requested){
        return inventory!=null&&(same(inventory.getGUID(),requested)||same(manager.getGUID(),requested)
                ||same(manager.aKg().getGUID(),requested));
    }
    private static void reply(beo body,String token,String result){DfFigurinePlacement.say(body,"[destroy-ui] "+token+"|"+result.replace('\n',' '));}
    static void runBatch(DfChatCommands.Ctx c){
        final beo body=DfChatCommands.body(c.pso);
        if(body==null)return;
        String token=c.args.length>0?c.args[0]:"invalid";
        if(!token.matches("[a-z0-9]{1,20}"))return;
        final int[] removed={0};
        try{
            if(c.args.length!=6||!body.bbg())throw new IllegalArgumentException("Bulk destruction is unavailable.");
            SFGUID requestedContainer=new SFGUID(Long.parseLong(c.args[1]));
            SFGUID requestedInventory=new SFGUID(Long.parseLong(c.args[2]));
            final int type=Integer.parseInt(c.args[3]);int count=Integer.parseInt(c.args[4]);String hash=c.args[5];
            if(type<=0||count<1||count>BatchDestroyPlan.MAX||!hash.matches("[a-f0-9]{64}"))throw new IllegalArgumentException("Invalid destruction batch.");
            gxu selected=DfLootBoxes.inventory(body);
            fba selectedManager=(fba)body.eR();
            if(!ownedInventory(selected,selectedManager,requestedInventory)){
                DfRoa64Wallet.requireBank(body);
                hnd player=body.Kx();hty bank=player==null?null:player.bsI();
                if(bank==null||bank.eR()==null||!(bank.eR() instanceof fba))throw new IllegalArgumentException("Open your own bank first.");
                selected=(gxu)bank.eR().rK();selectedManager=(fba)bank.eR();
                if(!ownedInventory(selected,selectedManager,requestedInventory))throw new IllegalArgumentException("That inventory is not yours.");
            }
            final gxu inventory=selected;final fba manager=selectedManager;
            if(!manager.bro||manager.aKi())throw new IllegalArgumentException("Inventory destruction is temporarily blocked.");
            final SFGUID container=bvd.d(manager.getGUID().getNodeID(),requestedContainer);
            if(inventory.fo(container)==null)throw new IllegalArgumentException("The source container is no longer available.");
            final Map<Long,buk> matches=new LinkedHashMap<Long,buk>();
            for(Object raw:inventory.ccW().aoX().values()){
                jyq item=((aji)raw).xA();
                if(item instanceof buk&&((buk)item).br()==type&&same(((buk)item).rL(),container))matches.put(item.getGUID().getGUID(),(buk)item);
            }
            long[] ids=new long[matches.size()];int index=0;for(Long id:matches.keySet())ids[index++]=id;
            final ajo[] lock={null};long started=System.nanoTime();
            BatchDestroyPlan.execute(ids,count,hash,new BatchDestroyPlan.Backend(){
                public void validate(long id){
                    buk item=matches.get(id);
                    if(item==null||inventory.e(item.getGUID())!=item||!same(item.rL(),container)
                            ||!DfRoa64GroundDrops.allowed(item,0)||!inventory.ccX().ix(item.getGUID())
                            ||item.bVU()!=null&&item.bVU().xB())
                        throw new IllegalArgumentException("A matching item is protected, equipped, locked, or contains other items.");
                }
                public boolean lock(){lock[0]=inventory.ccX().iA(container);return lock[0]!=null;}
                public void remove(long id){
                    buk item=matches.get(id);
                    try{if(!inventory.it(item.getGUID()))throw new IllegalStateException("An item could not be removed.");}
                    finally{if(inventory.e(item.getGUID())==null)removed[0]++;}
                }
                public void unlock(){inventory.ccX().a(container,lock[0]);}
            });
            manager.fGT=manager.getMessageDelegator().yx().TotalTime;
            reply(body,token,"ok|"+removed[0]);
            dfhost.HostBridge.hostLog("inventory: bulk destroyed "+removed[0]+" matching stacks in "+((System.nanoTime()-started)/1000000)+" ms");
        }catch(Exception error){reply(body,token,"error|Removed "+removed[0]+" stacks. "+String.valueOf(error.getMessage()).replace('|',' '));}
    }
    private DfBatchDestroy(){}
}
