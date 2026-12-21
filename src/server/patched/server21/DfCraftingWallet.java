import java.util.*;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;


public final class DfCraftingWallet {
    private static int traces;
    private static int entries;
    static int shortfall(int cost,int carried,long bank){
        if(cost<0||carried<0||bank<0)throw new IllegalArgumentException("Invalid crafting currency");
        int missing=Math.max(0,cost-carried);return bank>=missing?missing:-1;
    }
    private static boolean complete(iup[] result,int length){
        if(result==null||result.length!=length)return false;
        for(iup item:result)if(item==null)return false;
        return true;
    }
    public static iup[] query(fec query,hou[] ingredients,SFInventoryConstants$ItemStateTypes state,boolean lock,kor skill){
        if(entries++<4){
            StringBuilder needs=new StringBuilder();for(hou item:ingredients)needs.append(item.ResourceType).append(':').append(item.jW).append(' ');
            dfhost.HostBridge.hostLog("crafting gold adapter: "+skill.getName()+" owner="+skill.aty().bWI().getClass().getName()+" ingredients="+needs);
        }
        if(!DfRoa64CraftingBatch.active()||!(skill.aty().bWI() instanceof beo))return query.a(ingredients,state,lock);
        synchronized(DfRoa64Wallet.class){
            beo player=(beo)skill.aty().bWI();gxu inventory=(gxu)player.eR().rK();buk funded=null;
            int gold=hsj.bvJ().getType("r_Gold"),cost=0;List<hou> other=new ArrayList<hou>();
            for(hou need:ingredients){if(need.ResourceType==gold)cost=Math.addExact(cost,need.jW);else other.add(need);}
            try{
                if(cost>0){
                    iup available=query.sK(gold);int carried=available==null?0:available.eo();
                    int missing=shortfall(cost,carried,DfRoa64Wallet.balance(DfRoa64Wallet.currency(player)));
                    if(traces++<12)dfhost.HostBridge.hostLog("crafting gold: cost="+cost+" carried="+carried+" wallet="+DfRoa64Wallet.balance(DfRoa64Wallet.currency(player))+" shortfall="+missing+" lock="+lock);
                    if(missing>0&&(other.isEmpty()||complete(query.a(other.toArray(new hou[other.size()]),state,false),other.size())))
                        funded=DfRoa64Wallet.withdrawStack(player,inventory,missing);
                }
                iup[] result=query.a(ingredients,state,lock);
                if(funded!=null&&!complete(result,ingredients.length))refund(player,inventory,funded);
                return result;
            }catch(Exception error){
                if(funded!=null)try{refund(player,inventory,funded);}catch(Exception rollback){error.addSuppressed(rollback);}
                throw new IllegalStateException("Crafting gold transfer failed without bypassing ingredient checks",error);
            }finally{if(funded!=null)DfRoa64Wallet.reply(player);}
        }
    }
    private static void refund(final beo player,final gxu inventory,final buk stack)throws Exception{
        if(inventory.e(stack.getGUID())==null)return;
        if(!inventory.ccX().ix(stack.getGUID()))return;
        final eme currency=DfRoa64Wallet.currency(player);long before=DfRoa64Wallet.balance(currency),after=Math.addExact(before,stack.eo());
        dfhost.world.WalletTransfer.execute(new dfhost.world.WalletTransfer.Operation(){
            public long balance(){return DfRoa64Wallet.balance(currency);}public void balance(long value){currency.ib(Long.toString(value));}
            public void move(){inventory.it(stack.getGUID());}public boolean committed(){return inventory.e(stack.getGUID())==null;}
        },before,after);
    }
}
