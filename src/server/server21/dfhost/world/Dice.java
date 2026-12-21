package dfhost.world;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;


public final class Dice {
    public static final int MIN=100, MAX=10000, SIDES=10000, RETURN=9900, LIMIT=200;

    public static int draw(String seed,String client,long nonce){
        long limit=(1L<<32)-((1L<<32)%SIDES);
        byte[] key=seed.getBytes(StandardCharsets.UTF_8);
        for(int step=0;;step++){
            ByteBuffer words=ByteBuffer.wrap(Blackjack.hmac("HmacSHA256",key,client+":"+nonce+":dice:"+step));
            while(words.hasRemaining()){
                long word=Integer.toUnsignedLong(words.getInt());
                if(word<limit)return (int)(word%SIDES);
            }
        }
    }

    public static int chance(int target,boolean over){
        if(target<LIMIT||target>SIDES-LIMIT)throw new IllegalArgumentException("Target must be between 2.00 and 98.00.");
        return over?SIDES-target:target;
    }

    public static int payout(int stake,int target,boolean over,int roll){
        int chance=chance(target,over);
        return (over?roll>=target:roll<target)?stake*RETURN/chance:0;
    }

    private Dice(){}
}
