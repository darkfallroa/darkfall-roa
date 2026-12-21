package dfhost.world;

import dfhost.webgate.Json;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.*;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class Blackjack {
    public static final int MIN=100, MAX=10000, SIDE_MAX=500;
    public static byte[] hmac(String algorithm,byte[] key,String message){
        try {
            Mac mac=Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key,algorithm));
            return mac.doFinal(message.getBytes(StandardCharsets.UTF_8));
        }catch(GeneralSecurityException e){throw new IllegalStateException(e);}
    }
    public static String commitment(String seed){
        try{return Plinko.hex(MessageDigest.getInstance("SHA-256").digest(seed.getBytes(StandardCharsets.UTF_8)));}
        catch(GeneralSecurityException e){throw new IllegalStateException(e);}
    }
    public static int[] shoe(String seed,String client,long nonce){
        byte[] key=seed.getBytes(StandardCharsets.UTF_8);
        String message=client+":"+nonce+":blackjack:";
        int[] deck=new int[416], drawn=new int[416];
        for(int i=0;i<deck.length;i++)deck[i]=i;
        ByteBuffer block=ByteBuffer.allocate(0);int step=0;
        for(int remaining=deck.length;remaining>0;remaining--){
            long ceiling=(1L<<32)-((1L<<32)%remaining),word;
            do {
                if(!block.hasRemaining())block=ByteBuffer.wrap(hmac("HmacSHA512",key,message+(step++)));
                word=Integer.toUnsignedLong(block.getInt());
            } while(word>=ceiling);
            int index=(int)(word%remaining),last=remaining-1;
            drawn[deck.length-remaining]=deck[index];deck[index]=deck[last];
        }
        return drawn;
    }
    private static final class Card {
        final int id,order;
        Card(int id,int order){this.id=id;this.order=order;}
        Map<String,Object> view(boolean hidden){return Json.obj("id",hidden?null:id,"order",order);}
    }
    private static final class Hand {
        final List<Card> cards=new ArrayList<>();
        int stake,payout;boolean split;String result;
        Hand(int stake,boolean split){this.stake=stake;this.split=split;}
        Map<String,Object> view(){
            List<Object> faces=new ArrayList<>();
            for(Card card:cards)faces.add(card.view(false));
            Map<String,Object> view=Json.obj("cards",faces,"stake",stake,"split",split);
            if(result!=null){view.put("result",result);view.put("payout",payout);}
            return view;
        }
    }
    private static int rank(int id){return id%13;}
    private static int suit(int id){return (id%52)/13;}
    private static boolean red(int suit){return suit==1||suit==2;}
    private static int total(List<Card> cards){
        int low=0;boolean ace=false;
        for(Card c:cards){low+=Math.min(rank(c.id)+1,10);ace|=rank(c.id)==0;}
        return low+(ace&&low<=11?10:0);
    }
    private static boolean natural(List<Card> cards){return cards.size()==2&&total(cards)==21;}

    public static final class Round {
        final int[] shoe;
        final int stake,pair,three;
        private final List<Card> dealer=new ArrayList<>();
        private final List<Hand> hands=new ArrayList<>();
        private final List<String> actions=new ArrayList<>();
        private final int pairPayout,threePayout;
        private int drawn,active,insurance;
        public int totalStake,payout;
        private String phase="player";
        public Round(int[] shoe,int stake,int pair,int three){
            if(stake<MIN||stake>MAX||pair<0||pair>SIDE_MAX||three<0||three>SIDE_MAX)
                throw new IllegalArgumentException("Wager outside the table limits.");
            this.shoe=shoe;this.stake=stake;this.pair=pair;this.three=three;
            totalStake=stake+pair+three;
            Hand p=new Hand(stake,false);hands.add(p);
            draw(p.cards);draw(dealer);draw(p.cards);draw(dealer);
            int a=p.cards.get(0).id,b=p.cards.get(1).id,up=dealer.get(0).id;
            boolean matched=rank(a)==rank(b),sameSuit=suit(a)==suit(b),flush=sameSuit&&suit(a)==suit(up);
            boolean trio=matched&&rank(a)==rank(up);
            int[] order={rank(a),rank(b),rank(up)};Arrays.sort(order);
            boolean straight=order[1]==order[0]+1&&order[2]==order[1]+1||order[0]==0&&order[1]==11&&order[2]==12;
            pairPayout=matched?pair*(sameSuit?26:red(suit(a))==red(suit(b))?13:7):0;
            threePayout=three*(trio&&flush?101:flush&&straight?41:trio?31:straight?11:flush?6:0);
            if(rank(up)==0)phase="insurance";else peek();
        }
        private void draw(List<Card> hand){hand.add(new Card(shoe[drawn],drawn++));}
        public boolean settled(){return phase.equals("settled");}
        public List<String> actions(){return Collections.unmodifiableList(actions);}
        public Map<String,Integer> legal(long available){
            Map<String,Integer> result=new LinkedHashMap<>();
            if(phase.equals("insurance")){
                if(available>=stake/2)result.put("insure",stake/2);
                result.put("decline",0);
            }else if(phase.equals("player")){
                Hand p=hands.get(active);
                result.put("hit",0);result.put("stand",0);
                if(p.cards.size()==2&&available>=p.stake){
                    result.put("double",p.stake);
                    if(hands.size()==1&&rank(p.cards.get(0).id)==rank(p.cards.get(1).id))result.put("split",p.stake);
                }
            }
            return result;
        }
        private void peek(){if(natural(dealer)||natural(hands.get(0).cards))finish();else phase="player";}
        private void advance(){while(++active<hands.size())if(total(hands.get(active).cards)<21)return;finish();}
        private void finish(){
            boolean dealerNatural=natural(dealer);
            if(!dealerNatural)for(Hand p:hands)if(total(p.cards)<=21&&(p.split||!natural(p.cards))){
                while(total(dealer)<17)draw(dealer);
                break;
            }
            int d=total(dealer);payout=pairPayout+threePayout+(dealerNatural?insurance*3:0);
            for(Hand p:hands){
                int points=total(p.cards);boolean bj=!p.split&&natural(p.cards);
                if(points>21)p.result="Bust";
                else if(bj&&!dealerNatural){p.result="Blackjack";p.payout=p.stake*5/2;}
                else if(dealerNatural&&!bj)p.result="Dealer blackjack";
                else if(points==d){p.result="Push";p.payout=p.stake;}
                else if(d>21||points>d){p.result="Win";p.payout=p.stake*2;}
                else p.result="Loss";
                payout+=p.payout;
            }
            phase="settled";
        }
        public int act(String action,long available){
            Integer cost=legal(available).get(action);
            if(cost==null)throw new IllegalArgumentException("That action is not available.");
            totalStake+=cost;actions.add(action);
            if(phase.equals("insurance")){insurance=cost;peek();return cost;}
            Hand p=hands.get(active);
            if(action.equals("split")){
                Card card=p.cards.remove(1);
                Hand other=new Hand(p.stake,true);other.cards.add(card);
                p.split=true;hands.add(other);draw(p.cards);draw(other.cards);
                if(rank(card.id)==0)finish();else if(total(p.cards)==21)advance();
            }else{
                if(action.equals("double"))p.stake+=cost;
                if(!action.equals("stand"))draw(p.cards);
                if(!action.equals("hit")||total(p.cards)>=21)advance();
            }
            return cost;
        }
        public Map<String,Object> view(long available){
            List<Object> d=new ArrayList<>(),p=new ArrayList<>();
            for(int i=0;i<dealer.size();i++)d.add(dealer.get(i).view(i==1&&!settled()));
            for(Hand h:hands)p.add(h.view());
            return Json.obj("phase",phase,"active",active,"hands",p,"dealer",d,"payout",payout,
                "totalStake",totalStake,"side",Json.obj("pair",pairPayout,"three",threePayout),
                "insurance",insurance,"choices",legal(available));
        }
    }
    private Blackjack(){}
}
