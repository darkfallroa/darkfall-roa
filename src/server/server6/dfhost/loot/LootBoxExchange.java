package dfhost.loot;


public final class LootBoxExchange {
    public interface Inventory {
        boolean hasInput();
        boolean add(int index) throws Exception;
        boolean hasReward(int index);
        boolean removeReward(int index) throws Exception;
        boolean consume() throws Exception;
    }
    public static boolean execute(Inventory inv,int count) throws Exception {
        if(!inv.hasInput())return false;
        boolean success=false;
        try {
            for(int i=0;i<count;i++)if(!inv.add(i) || !inv.hasReward(i))return false;
            try {
                if(!inv.consume())return false;
            } catch(Exception error) {


                if(inv.hasInput())throw error;
            }
            success=true; return true;
        } finally {
            if(!success) {
                boolean clean=true;

                for(int i=count-1;i>=0;i--) {
                    try { if(inv.hasReward(i) && (!inv.removeReward(i) || inv.hasReward(i)))clean=false; }
                    catch(Exception error) { clean=false; }
                }
                if(!clean)throw new IllegalStateException("Loot rollback incomplete; operator review required");
            }
        }
    }
    private LootBoxExchange() { }
}
