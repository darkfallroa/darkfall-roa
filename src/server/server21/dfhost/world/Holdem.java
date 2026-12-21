package dfhost.world;

import cz.matfyz.rudad.joker.evaluator.Evaluator;
import java.security.SecureRandom;
import java.util.*;
import java.util.function.IntPredicate;


public final class Holdem {
    public static final int SIZE=9, SB=50, BB=100, MIN=2000, MAX=20000;
    public static final long CLOCK=25_000;
    public static final String[] STREETS={"Pre-flop","Flop","Turn","River"};
    public final Seat[] seats=new Seat[SIZE];
    public final List<Integer> board=new ArrayList<>(5);
    public int dealer=-1, small=-1, big=-1, turn=-1, street=-1, price, raise=BB;
    public long hand, revision, actionVersion, deadline, pot, resultPot;
    public boolean playing, showdown;
    public long[] awards;
    private int[] deck;
    private int cursor;

    public static final class Seat {
        public final String id,name;
        public long stack,paid,bet;
        public int first=-1, second=-1, actedAt=-1;
        public boolean folded, away;
        public String last="";
        public Seat(String id,String name,long stack){this.id=id;this.name=name;this.stack=stack;}
        public boolean dealt(){return first>=0;}
        boolean live(){return dealt()&&!folded;}
        boolean acts(){return live()&&stack>0;}
    }

    public static int[] shuffle(SecureRandom random){
        int[] cards=new int[52];for(int i=0;i<52;i++)cards[i]=i;
        for(int i=51;i>0;i--){int j=random.nextInt(i+1),old=cards[i];cards[i]=cards[j];cards[j]=old;}
        return cards;
    }
    public void start(Set<Integer> ready,int[] shoe,long now){
        if(playing||awards!=null||ready.size()<2)throw new IllegalStateException("Table cannot deal");
        board.clear();deck=shoe;cursor=0;dealer=next(dealer,ready::contains);
        small=ready.size()==2?dealer:next(dealer,ready::contains);
        big=next(small,ready::contains);
        for(Seat s:seats)if(s!=null){s.folded=false;s.first=s.second=s.actedAt=-1;s.last="";s.bet=s.paid=0;}
        for(int pass=0;pass<2;pass++){
            int i=dealer;
            for(int count=0;count<ready.size();count++){
                i=next(i,ready::contains);
                if(pass==0)seats[i].first=deck[cursor++];else seats[i].second=deck[cursor++];
            }
        }
        pot=resultPot=0;price=BB;raise=BB;street=0;showdown=false;hand++;revision++;actionVersion++;
        pay(seats[small],Math.min(SB,seats[small].stack));seats[small].last="Small blind";
        pay(seats[big],Math.min(BB,seats[big].stack));seats[big].last="Big blind";
        playing=true;advance(big,now);
    }
    public int find(String id){for(int i=0;i<SIZE;i++)if(seats[i]!=null&&seats[i].id.equals(id))return i;return -1;}
    public long call(int i){
        long required=price;
        if(actors()==1){
            required=0;
            for(Seat s:seats)if(s!=null&&s!=seats[i]&&s.live())required=Math.max(required,s.bet);
        }
        return Math.max(0,required-seats[i].bet);
    }
    public long minRaise(){return (long)price+raise;}
    public boolean canRaise(int i){
        Seat s=seats[i];
        return playing&&turn==i&&s.bet+s.stack>price&&actors()>1&&
            (s.actedAt<0||price-s.actedAt>=raise);
    }
    public void action(int i,String type,long amount,long now){
        if(!playing||turn!=i)throw new IllegalArgumentException("It is not your turn.");
        Seat s=seats[i];long owed=call(i),max=s.bet+s.stack;
        switch(type){
            case "fold":s.folded=true;s.last="Fold";break;
            case "check":
                if(owed!=0)throw new IllegalArgumentException("Call or fold.");
                s.last="Check";break;
            case "call":
                if(owed==0)throw new IllegalArgumentException("Check instead.");
                pay(s,Math.min(owed,s.stack));s.last=s.stack==0?"All-in":"Call";break;
            case "raise":
                if(!canRaise(i)||amount<=price||amount>max||(amount<minRaise()&&amount!=max)||amount>Integer.MAX_VALUE)
                    throw new IllegalArgumentException("Invalid raise for the current bet.");
                int increment=(int)amount-price;
                if(increment>=raise)raise=increment;
                pay(s,amount-s.bet);s.last=s.stack==0?"All-in":price==0?"Bet":"Raise";price=(int)amount;break;
            default:throw new IllegalArgumentException("Unknown action.");
        }
        s.actedAt=price;revision++;actionVersion++;advance(i,now);
    }
    public void foldDeparting(int i,long now){
        Seat s=seats[i];if(!playing||!s.acts())return;
        if(turn==i){action(i,"fold",0,now);return;}
        s.folded=true;s.last="Fold";revision++;
        if(live()==1)finish(false);
        else if(!needs(turn))advance(turn,now);
    }
    private boolean needs(int i){
        Seat s=i<0?null:seats[i];
        if(s==null||!s.acts())return false;
        if(actors()==1){
            long highest=0;for(Seat other:seats)if(other!=null&&other!=s&&other.live())highest=Math.max(highest,other.bet);
            return s.bet<highest;
        }
        return s.bet<price||s.actedAt<0;
    }
    private void advance(int after,long now){
        for(;;){
            if(live()==1){finish(false);return;}
            int next=next(after,this::needs);
            if(next>=0){turn=next;deadline=now+CLOCK;return;}
            if(street==3){finish(true);return;}
            street++;cursor++;
            do{board.add(deck[cursor++]);}while(street==1&&board.size()<3);
            price=0;raise=BB;
            for(Seat s:seats)if(s!=null){s.bet=0;s.actedAt=-1;if(s.acts())s.last="";}
            after=dealer;
        }
    }
    private static int next(int from,IntPredicate include){
        for(int step=1;step<=SIZE;step++){int p=(from+step)%SIZE;if(include.test(p))return p;}
        return -1;
    }
    private int live(){int n=0;for(Seat s:seats)if(s!=null&&s.live())n++;return n;}
    private int actors(){int n=0;for(Seat s:seats)if(s!=null&&s.acts())n++;return n;}
    private void pay(Seat s,long value){s.stack-=value;s.bet+=value;s.paid+=value;pot+=value;}
    private void finish(boolean reveal){
        long[] result=new long[SIZE];short[] rank=new short[SIZE];
        TreeSet<Long> limits=new TreeSet<>();
        for(int i=0;i<SIZE;i++){
            Seat s=seats[i];
            if(s==null||!s.dealt())continue;
            if(s.paid>0)limits.add(s.paid);
            if(reveal&&s.live())rank[i]=Evaluator.evaluate7Cards(s.first,s.second,board.get(0),board.get(1),board.get(2),board.get(3),board.get(4));
        }
        long low=0;
        for(long high:limits){
            List<Integer> eligible=new ArrayList<>(), contributors=new ArrayList<>();
            int best=Integer.MAX_VALUE;
            for(int step=1;step<=SIZE;step++){
                int i=(dealer+step)%SIZE;Seat s=seats[i];
                if(s==null||s.paid<high)continue;
                contributors.add(i);
                if(!s.live())continue;
                if(rank[i]<best){eligible.clear();best=rank[i];}
                if(rank[i]==best)eligible.add(i);
            }
            long slice=(high-low)*contributors.size();
            if(contributors.size()==1||eligible.isEmpty()){
                for(int i:contributors)result[i]+=high-low;
            }else{
                long share=slice/eligible.size(), odd=slice%eligible.size();
                for(int i:eligible)result[i]+=share+(odd-->0?1:0);
            }
            low=high;
        }
        if(Arrays.stream(result).sum()!=pot)throw new IllegalStateException("Unbalanced pot");
        resultPot=pot;playing=false;showdown=reveal;turn=-1;awards=result;revision++;
    }
    public void distribute(){
        if(awards==null)throw new IllegalStateException("No payouts ready");
        for(int i=0;i<SIZE;i++)if(seats[i]!=null){seats[i].stack+=awards[i];seats[i].paid=seats[i].bet=0;}
        pot=0;
    }
    public void clearResult(){awards=null;showdown=false;resultPot=0;street=-1;board.clear();
        for(Seat s:seats)if(s!=null){s.first=s.second=-1;s.folded=false;s.last="";}revision++;}
}
