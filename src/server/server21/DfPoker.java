import dfhost.HostBridge;
import dfhost.webgate.Json;
import dfhost.world.Holdem;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.*;


final class DfPoker {
    private static final int SAVE=9493;
    private static final long IDLE=18_000, DEAL_DELAY=4200, RESULT_DELAY=6500;
    private static final SecureRandom RNG=new SecureRandom();
    private static final Holdem game=new Holdem();
    private static final Map<String,Presence> patrons=new HashMap<>();
    private static final Map<beo,Long> applied=new WeakHashMap<>();
    private static Map<String,Record> records=new HashMap<>();
    private static Path file;
    private static long seq, nextDeal, nextTick, clearAt;
    private static boolean distributed;

    private static final class Record {
        final long stamp,gold,writs,chips;
        Record(long stamp,long gold,long writs,long chips){this.stamp=stamp;this.gold=gold;this.writs=writs;this.chips=chips;}
        Record chips(long next){return new Record(stamp,gold,writs,next);}
    }
    private static final class Presence {
        jis player;long seen;
        Presence(jis player,long seen){this.player=player;this.seen=seen;}
    }
    static void configure(Path root)throws IOException{
        Path target=root.resolve("holdem-wallet-v1.txt");
        Map<String,Record> loaded=new HashMap<>();
        long last=0;
        if(Files.exists(target)){
            if(Files.size(target)>4_000_000)throw new IOException("Poker journal size");
            for(String line:Files.readAllLines(target,StandardCharsets.US_ASCII)){
                String[] row=line.split("\\|",-1);
                if(row.length!=5||!row[0].matches("-?[0-9]+:-?[0-9]+"))throw new IOException("Invalid poker journal row");
                long[] n=new long[4];
                for(int i=0;i<4;i++){
                    if(!row[i+1].matches("[0-9]{1,16}"))throw new IOException("Invalid poker journal amount");
                    n[i]=Long.parseLong(row[i+1]);
                }
                if(n[0]<1||n[1]>DfRoa64Wallet.MAX||n[2]>DfRoa64Wallet.MAX||n[3]>DfRoa64Wallet.MAX||
                    loaded.put(row[0],new Record(n[0],n[1],n[2],n[3]))!=null)throw new IOException("Invalid poker journal");
                last=Math.max(last,n[0]);
            }
        }
        records=loaded;seq=last;file=target;
    }
    private static String id(jis player){return player.getGUID().getObjectSpaceGUID()+":"+player.getGUID().getObjectGUID();}

    private static void commit(Map<String,Record> updates){
        Map<String,Record> next=new TreeMap<>(records);next.putAll(updates);
        StringBuilder contents=new StringBuilder();
        next.forEach((key,v)->contents.append(key).append('|').append(v.stamp).append('|')
                .append(v.gold).append('|').append(v.writs).append('|').append(v.chips).append('\n'));
        Path tmp=file.resolveSibling(file.getFileName()+".tmp");
        try {
            ByteBuffer bytes=StandardCharsets.US_ASCII.encode(contents.toString());
            try(FileChannel out=FileChannel.open(tmp,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING,StandardOpenOption.WRITE)){
                while(bytes.hasRemaining())out.write(bytes);
                out.force(true);
            }
            Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);
        }catch(IOException failed){
            HostBridge.hostLog("holdem: wallet checkpoint failed: "+failed.getClass().getSimpleName());
            throw new IllegalStateException("The table could not save. No new wager was taken.");
        }
        records=next;
    }
    private static Record mutation(beo body,long goldDelta,long writDelta,long chips){
        long gold=DfRoa64Wallet.balance(DfRoa64Wallet.currency(body))+goldDelta,writs=DfRoa64Wallet.writs(body)+writDelta;
        if(gold<0||gold>DfRoa64Wallet.MAX)throw new IllegalArgumentException("Not enough room or gold in the wallet.");
        if(writs<0||writs>DfRoa64Wallet.MAX)throw new IllegalArgumentException("You need a Writ of Fortune.");
        return new Record(++seq,gold,writs,chips);
    }
    private static void apply(beo body,Record v){
        DfRoa64Wallet.assignPoker(body,v.gold,v.writs);
        applied.put(body,v.stamp);
    }
    private static void notifyWallet(beo body){try{DfRoa64Wallet.reply(body);}catch(RuntimeException ignored){}}
    static void capture(gf saved,beo body){
        Long stamp=applied.get(body);
        if(stamp!=null){eme attr=new eme();attr.setType(SAVE);attr.ib(Long.toString(stamp));DfRoa64Wallet.putSaved(saved,attr);}
    }
    static void restore(gf saved,jis player,beo body){
        long mark=0;
        for(dsy a:saved.jZ)if(a.getType()==SAVE&&a instanceof eme)mark=Long.parseLong(((eme)a).getStringValue());
        if(mark>0)applied.put(body,mark);else applied.remove(body);
        if(file==null)return;
        Record v=records.get(id(player));
        if(v!=null&&v.stamp>mark)apply(body,v);
        if(v!=null&&v.chips>0&&game.find(id(player))<0){
            try{refundOrphan(id(player),body);}catch(RuntimeException deferred){ }
        }
    }
    private static void refundOrphan(String key,beo body){
        Record v=records.get(key);
        if(v==null||v.chips==0||game.find(key)>=0)return;
        Record refunded=mutation(body,v.chips,0,0);
        commit(Collections.singletonMap(key,refunded));apply(body,refunded);notifyWallet(body);
    }
    static void closed(jis player,long now){
        synchronized(DfBlackjack.class){
            Presence p=patrons.get(id(player));if(p!=null)p.seen=now-IDLE-1;
        }
    }
    static void tick(long now){
        if(file==null||now<nextTick)return;
        synchronized(DfBlackjack.class){
            nextTick=now+250;
            try{update(now);}
            catch(RuntimeException failed){nextTick=now+5000;}
        }
    }
    private static boolean present(Presence p,long now){
        return p!=null&&now-p.seen<IDLE&&DfPlinko.atTable(p.player)!=null;
    }
    private static void update(long now){
        if(game.playing&&now>=game.deadline){
            int turn=game.turn;Holdem.Seat seat=game.seats[turn];
            boolean automatic=!present(patrons.get(seat.id),now)||seat.away;
            if(automatic)seat.away=true;
            game.action(turn,game.call(turn)==0?"check":"fold",0,now);
        }
        if(game.awards!=null&&!distributed){
            Map<String,Record> updates=new HashMap<>();
            for(int i=0;i<Holdem.SIZE;i++){
                Holdem.Seat s=game.seats[i];
                if(s!=null&&s.dealt())updates.put(s.id,records.get(s.id).chips(s.stack+game.awards[i]));
            }
            commit(updates);game.distribute();distributed=true;clearAt=now+RESULT_DELAY;
        }
        if(game.awards!=null&&now>=clearAt){
            game.clearResult();distributed=false;nextDeal=0;
        }
        if(!game.playing&&game.awards==null){
            Set<Integer> ready=new HashSet<>();
            for(int i=0;i<Holdem.SIZE;i++){
                Holdem.Seat seat=game.seats[i];if(seat==null)continue;
                Presence p=patrons.get(seat.id);
                boolean active=present(p,now);
                if(!active||seat.away||seat.stack==0){
                    cashOut(i,p==null?null:DfPlinko.live(p.player));continue;
                }
                if(DfRoa64Wallet.writs(DfPlinko.atTable(p.player))>0)ready.add(i);
            }
            if(ready.size()<2){nextDeal=0;}
            else if(nextDeal==0){nextDeal=now+DEAL_DELAY;}
            else if(now>=nextDeal){
                int[] deck=Holdem.shuffle(RNG);
                Map<String,Record> ops=new HashMap<>();
                Map<String,beo> bodies=new HashMap<>();
                for(int index:ready){
                    Holdem.Seat s=game.seats[index];beo b=DfPlinko.atTable(patrons.get(s.id).player);
                    if(b==null)return;
                    bodies.put(s.id,b);
                    ops.put(s.id,mutation(b,0,-1,s.stack));
                }
                commit(ops);
                for(int index:ready){
                    Holdem.Seat s=game.seats[index];beo b=bodies.get(s.id);
                    apply(b,ops.get(s.id));notifyWallet(b);
                }
                game.start(ready,deck,now);nextDeal=0;
            }
        }
        if(patrons.size()>Holdem.SIZE*4)
            patrons.entrySet().removeIf(e->now-e.getValue().seen>IDLE&&game.find(e.getKey())<0);
    }
    private static void cashOut(int i,beo body){
        Holdem.Seat s=game.seats[i];
        if(body!=null&&s.stack>0&&DfRoa64Wallet.balance(DfRoa64Wallet.currency(body))<=DfRoa64Wallet.MAX-s.stack){
            Record credited=mutation(body,s.stack,0,0);
            commit(Collections.singletonMap(s.id,credited));apply(body,credited);notifyWallet(body);
        }
        game.seats[i]=null;game.revision++;
    }
    static Map<String,Object> request(jis player,beo body,String[] a,long now){
        if(file==null)throw new IllegalArgumentException("Hold'em is unavailable.");
        synchronized(DfBlackjack.class){
            String key=id(player);
            patrons.put(key,new Presence(player,now));
            refundOrphan(key,body);
            update(now);
            int mine=game.find(key);
            if(a[0].equals("psit")&&a.length==5){
                int seat=Integer.parseInt(a[3]);long amount=Long.parseLong(a[4]);
                if(mine>=0||seat<0||seat>=Holdem.SIZE||game.seats[seat]!=null)throw new IllegalArgumentException("That seat is not available.");
                if(amount<Holdem.MIN||amount>Holdem.MAX)throw new IllegalArgumentException("Buy-in must be 2,000 to 20,000 gold.");
                if(!DfRoa64Wallet.canWager(body,1))throw new IllegalArgumentException(DfRoa64Wallet.writError(1));
                Record paid=mutation(body,-amount,0,amount);
                commit(Collections.singletonMap(key,paid));apply(body,paid);
                game.seats[seat]=new Holdem.Seat(key,player.kQ(),amount);game.revision++;notifyWallet(body);
            }else if(a[0].equals("pleave")&&a.length==3){
                if(mine>=0){
                    if(game.playing&&game.seats[mine].dealt()||game.awards!=null&&game.seats[mine].dealt()){
                        game.seats[mine].away=true;
                        if(game.turn==mine)game.foldDeparting(mine,now);
                    }else cashOut(mine,body);
                }
            }else if(a[0].equals("pact")&&a.length==7){
                if(game.hand!=Long.parseLong(a[3])||game.actionVersion!=Long.parseLong(a[4])||
                    game.turn!=mine||mine<0||game.seats[mine].away)
                    throw new IllegalArgumentException("The turn changed. Review the table.");
                game.action(mine,a[5],Long.parseLong(a[6]),now);
            }else if(!a[0].equals("pstate")||a.length!=2)throw new IllegalArgumentException("Invalid table action.");
            update(now);
            return snapshot(key,body,now);
        }
    }
    private static Map<String,Object> snapshot(String key,beo body,long now){
        List<Object> seats=new ArrayList<>();
        int mine=game.find(key);
        for(int i=0;i<Holdem.SIZE;i++){
            Holdem.Seat s=game.seats[i];
            if(s==null){seats.add(null);continue;}
            boolean done=distributed&&game.awards!=null;
            boolean show=i==mine||game.showdown&&done&&!s.folded;
            seats.add(Json.obj("name",s.name,"stack",s.stack,"bet",s.bet,"folded",s.folded,"away",s.away,
                "dealt",s.dealt(),"last",s.last,"gain",done?game.awards[i]:0L,
                "cards",show&&s.dealt()?Arrays.asList(s.first,s.second):Collections.emptyList()));
        }
        Holdem.Seat s=mine<0?null:game.seats[mine];
        boolean moves=game.playing&&mine>=0&&game.turn==mine&&s!=null&&!s.away;
        return Json.obj("seat",mine,"seats",seats,"balance",DfRoa64Wallet.balance(DfRoa64Wallet.currency(body)),
            "writs",DfRoa64Wallet.writs(body),"hand",game.hand,"revision",game.actionVersion,"dealer",game.dealer,
            "turn",game.turn,"leftMs",Math.max(0,(game.playing?game.deadline:nextDeal)-now),
            "board",game.board,"street",distributed?"Showdown":game.street<0?"Waiting for players":Holdem.STREETS[game.street],
            "paying",distributed,"showdown",game.showdown,"pot",distributed?game.resultPot:game.pot,
            "moves",moves,"price",game.price,"call",moves?Math.min(s.stack,game.call(mine)):0L,
            "minRaise",moves&&game.canRaise(mine)?Math.min(game.minRaise(),s.stack+s.bet):0L,
            "maxRaise",moves&&game.canRaise(mine)?s.stack+s.bet:0L,
            "minBuy",Holdem.MIN,"maxBuy",Holdem.MAX,"blinds",Arrays.asList(Holdem.SB,Holdem.BB));
    }
    private DfPoker(){}
}
