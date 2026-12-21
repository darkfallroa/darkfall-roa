package dfhost.world;

public final class WalletTransfer {
    public interface Operation {
        long balance();
        void balance(long value);
        void move() throws Exception;
        boolean committed();
    }
    public static void execute(Operation op,long before,long after)throws Exception{
        if(before<0 || after<0 || before!=op.balance())throw new IllegalArgumentException("Wallet balance changed");
        try{
            op.balance(after);op.move();
            if(!op.committed())throw new IllegalStateException("Gold transfer failed");
        }catch(Exception error){if(!op.committed())throw error;}
        finally{
            long wanted=op.committed()?after:before;
            if(op.balance()!=wanted){try{op.balance(wanted);}catch(RuntimeException error){if(op.balance()!=wanted)throw error;}}
            if(op.balance()!=wanted)throw new IllegalStateException("Wallet transfer requires operator review");
        }
    }
    private WalletTransfer(){}
}
