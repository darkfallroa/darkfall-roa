package dfhost.world;

import java.util.*;


public final class BatchMovePlan {
    public interface Backend {
        void validate(long id);
        boolean lock();
        void move(long id);
        void restore(long id);
        void unlock();
    }
    public static int execute(long[] ids,int expected,String hash,Backend backend){
        if(ids==null||ids.length!=expected||expected<1||expected>BatchDestroyPlan.MAX
                ||!BatchDestroyPlan.fingerprint(ids).equals(hash))throw new IllegalArgumentException("The matching items changed. Drag the batch again.");
        Set<Long> unique=new HashSet<Long>();
        for(long id:ids){if(!unique.add(id&0x0000ffffffffffffL))throw new IllegalArgumentException("Duplicate item in batch.");backend.validate(id);}
        if(!backend.lock())throw new IllegalArgumentException("An inventory is busy. Try again when the current action finishes.");
        List<Long> attempted=new ArrayList<Long>();
        try{
            for(long id:ids){attempted.add(id);backend.move(id);}
            return ids.length;
        }catch(RuntimeException failure){
            for(int i=attempted.size()-1;i>=0;i--)try{backend.restore(attempted.get(i));}
            catch(RuntimeException recovery){failure.addSuppressed(recovery);}
            throw failure;
        }finally{backend.unlock();}
    }
    private BatchMovePlan(){}
}
