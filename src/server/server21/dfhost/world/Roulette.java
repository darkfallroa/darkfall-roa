package dfhost.world;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class Roulette {
    public static final int MIN=100, MAX=100000;
    private static final Set<Integer> RED=new HashSet<>(Arrays.asList(1,3,5,7,9,12,14,16,18,19,21,23,25,27,30,32,34,36));

    public static int draw(String server,String client,long nonce){
        final long ceiling=(1L<<32)-((1L<<32)%37);
        byte[] key=server.getBytes(StandardCharsets.UTF_8);
        for(int step=0;;step++){
            ByteBuffer words=ByteBuffer.wrap(Blackjack.hmac("HmacSHA256",key,client+":"+nonce+":roulette:"+step));
            while(words.hasRemaining()){
                long word=Integer.toUnsignedLong(words.getInt());
                if(word<ceiling)return (int)(word%37);
            }
        }
    }

    public static int multiplier(String key,int n){
        if(key.matches("n(?:[0-9]|[12][0-9]|3[0-6])"))return n==Integer.parseInt(key.substring(1))?36:0;
        if(key.matches("d[1-3]"))return n>0&&(n-1)/12+1==key.charAt(1)-'0'?3:0;
        if(key.matches("c[1-3]"))return n>0&&(n-1)%3+1==key.charAt(1)-'0'?3:0;
        switch(key){
            case "red":return RED.contains(n)?2:0;
            case "black":return n>0&&!RED.contains(n)?2:0;
            case "even":return n>0&&n%2==0?2:0;
            case "odd":return n%2==1?2:0;
            case "low":return n>0&&n<=18?2:0;
            case "high":return n>=19?2:0;
            default:throw new IllegalArgumentException("Invalid roulette spot.");
        }
    }
    public static Map<String,Integer> bets(String slip){
        Map<String,Integer> bets=new LinkedHashMap<>();
        int sum=0;
        for(String part:slip.split(",",-1)){
            String[] entry=part.split(":",-1);
            if(entry.length!=2||!entry[1].matches("[0-9]{3,6}"))throw new IllegalArgumentException("Invalid roulette wager.");
            multiplier(entry[0],0);
            int stake=Integer.parseInt(entry[1]);sum+=stake;
            if(stake<MIN||sum>MAX||bets.put(entry[0],stake)!=null)throw new IllegalArgumentException("Wager outside the table limits.");
        }
        return bets;
    }
    public static int payout(Map<String,Integer> bets,int number){
        int payout=0;
        for(Map.Entry<String,Integer> bet:bets.entrySet())payout+=bet.getValue()*multiplier(bet.getKey(),number);
        return payout;
    }
    private Roulette(){}
}
