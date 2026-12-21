package dfhost.world;

import java.security.MessageDigest;
import java.util.Arrays;


public final class BatchDestroyPlan {
    public static final int MAX=2000;
    public interface Backend {
        void validate(long id);
        boolean lock();
        void remove(long id);
        void unlock();
    }
    public static String fingerprint(long[] ids){
        if(ids==null||ids.length<1||ids.length>MAX)throw new IllegalArgumentException("Invalid batch size.");
        long[] sorted=ids.clone();
        for(int i=0;i<sorted.length;i++)sorted[i]&=0x0000ffffffffffffL;
        Arrays.sort(sorted);
        try{
            MessageDigest digest=MessageDigest.getInstance("SHA-256");
            for(int i=0;i<sorted.length;i++){
                if(sorted[i]==0||i>0&&sorted[i]==sorted[i-1])throw new IllegalArgumentException("Invalid or duplicate batch item.");
                for(int shift=56;shift>=0;shift-=8)digest.update((byte)(sorted[i]>>>shift));
            }
            StringBuilder out=new StringBuilder(64);
            for(byte value:digest.digest())out.append(String.format(java.util.Locale.ROOT,"%02x",value&255));
            return out.toString();
        }catch(java.security.NoSuchAlgorithmException error){throw new IllegalStateException(error);}
    }
    public static int execute(long[] ids,int expected,String hash,Backend backend){
        if(ids==null||ids.length!=expected||!fingerprint(ids).equals(hash))
            throw new IllegalArgumentException("The matching items changed. Confirm the batch again.");
        for(long id:ids)backend.validate(id);
        if(!backend.lock())throw new IllegalArgumentException("These items are currently in use.");
        int removed=0;
        try{for(long id:ids){backend.remove(id);removed++;}return removed;}
        finally{backend.unlock();}
    }
    private BatchDestroyPlan(){}
}
