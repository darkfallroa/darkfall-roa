import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import dfhost.loot.ScratchTickets;
import dfhost.world.WalletTransfer;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


final class DfScratchTickets {
    private static final long TTL=10*60*1000L;
    private static final SecureRandom RANDOM=new SecureRandom();
    private static final Map<Integer,Session> sessions=new HashMap<>();
    private static final Map<Integer,Visit> shops=new HashMap<>();
    private static final class Visit {
        final SFGUID vendor;
        final String token=UUID.randomUUID().toString().replace("-","");
        final long expires;
        int lastSequence;
        Visit(SFGUID vendor,long now){this.vendor=vendor;expires=now+TTL;}
    }
    private static long nextSweep;

    private static final class Session {
        final String token=UUID.randomUUID().toString().replace("-","");
        final long item,expires;
        final int tier;
        int prize=-2;
        String board;
        boolean paid;
        Session(long item,int tier,long now){this.item=item;this.tier=tier;expires=now+TTL;}
    }

    static void register(){
        DfChatCommands.register("scratch","reveal TOKEN | buy TOKEN TIER SEQUENCE","native Agon Scratch-Off",new String[0],DfChatCommands.PLAYER,DfScratchTickets::command);
    }
    private static void send(beo player,String message){DfFigurinePlacement.say(player,"[scratch-ui] "+message);}
    private static boolean near(beo player,gcu vendor) {
        if(!player.bbg()||player.bu()==null||vendor.bu()==null)return false;
        SFVector3 p=player.bu().getPosition(),q=vendor.bu().getPosition();
        float x=p.x-q.x,y=p.y-q.y,z=p.z-q.z;
        return x*x+y*y+z*z<=36;
    }
    private static boolean vendor(gcu target){return target instanceof jlu&&"r_NPC Mr Snickers".equals(hsj.bvJ().getName(target.br()));}
    static synchronized boolean useShop(SFGUID source,gcu target) {
        if(!vendor(target))return false;
        kof raw=source==null?null:jej.gcl.br(source);
        beo player=raw instanceof beo?(beo)raw:raw instanceof jis?((jis)raw).bQR():null;
        if(player==null||player.Kw()==null||!near(player,target))return true;
        long now=System.currentTimeMillis();shops.values().removeIf(v->v.expires<=now);
        Visit visit=new Visit(target.getGUID(),now);
        shops.put(player.Kw().getGUID().getObjectSpaceGUID(),visit);
        send(player,"shop|"+visit.token+"|"+DfRoa64Wallet.balance(DfRoa64Wallet.currency(player)));
        dfhost.HostBridge.hostLog("scratch: opened Mr Snickers shop for character="+player.Kw().getGUID().getObjectSpaceGUID());
        return true;
    }
    private static void command(DfChatCommands.Ctx c){
        if(c.args.length==4&&"buy".equals(c.args[0]))buy(c);else reveal(c);
    }
    private static synchronized void buy(DfChatCommands.Ctx c){
        beo player=DfChatCommands.body(c.pso);
        if(player==null||player.Kw()==null||!c.args[2].matches("[012]")||!c.args[3].matches("[1-9][0-9]{0,8}"))return;
        Visit visit=shops.get(player.Kw().getGUID().getObjectSpaceGUID());
        String token=c.args[1];if(!token.matches("[0-9a-f]{32}"))return;
        if(visit==null||!visit.token.equals(token)||visit.expires<=System.currentTimeMillis()){
            send(player,"shopError|"+token+"|Talk to Mr Snickers to reopen the shop.");return;
        }
        kof target=jej.gcl.br(visit.vendor);
        if(!(target instanceof gcu)||!vendor((gcu)target)||!near(player,(gcu)target)){
            send(player,"shopError|"+token+"|Move closer to Mr Snickers.");return;
        }
        int sequence=Integer.parseInt(c.args[3]);
        if(sequence<=visit.lastSequence)return;
        visit.lastSequence=sequence;
        int tier=Integer.parseInt(c.args[2]),price=ScratchTickets.price(tier);
        try{
            gxu inv=DfLootBoxes.inventory(player);
            if(inv==null||inv.ccW().aoX().size()>=1900)throw new IllegalArgumentException("Make room in your backpack.");
            eme wallet=DfRoa64Wallet.currency(player);long before=DfRoa64Wallet.balance(wallet);
            int type=hsj.bvJ().getType(ScratchTickets.TICKETS[tier]);
            if(type<=0)throw new IllegalStateException("Ticket resource unavailable");
            buk ticket=new buk();ticket.setGUID(player.getMessageDelegator().DT());ticket.S(type);
            ticket.a(((cex)hsj.bvJ().pi(type)).zr());ticket.aa(1);
            efr weight=new efr();weight.setType(1104);weight.cL(DfTalismans.unitWeight(type));ticket.c(weight);
            buk coins=null;
            if(before<price){
                for(Object entry:inv.ccW().aoX().values()){
                    jyq item=((aji)entry).xA();
                    if(item instanceof buk && "r_Gold".equals(hsj.bvJ().getName(((buk)item).br())) &&
                            ((buk)item).eo()>=price&&inv.ccX().ix(item.getGUID())){coins=(buk)item;break;}
                }
                if(coins==null)throw new IllegalArgumentException("Need "+price+" gold in your wallet or one unlocked backpack stack.");
                if(!DfLootBoxes.exchange(player,inv,coins,new dfhost.loot.LootBoxTable.Reward[]{
                    new dfhost.loot.LootBoxTable.Reward(ScratchTickets.TICKETS[tier],1)},price))
                    throw new IllegalArgumentException("Purchase failed. Your gold was kept.");
            }else{
                WalletTransfer.execute(new WalletTransfer.Operation(){
                    public long balance(){return DfRoa64Wallet.balance(wallet);}
                    public void balance(long value){wallet.ib(Long.toString(value));}
                    public void move(){inv.x(ticket);}
                    public boolean committed(){return inv.e(ticket.getGUID())!=null;}
                },before,before-price);
                DfRoa64Wallet.reply(player);
            }
            send(player,"bought|"+token+"|"+DfRoa64Wallet.balance(wallet));
            dfhost.HostBridge.hostLog("scratch: ticket purchased tier="+tier+" price="+price+" from="+(coins==null?"wallet":"backpack"));
        }catch(Exception error){
            send(player,"shopError|"+token+"|"+(error instanceof IllegalArgumentException?error.getMessage():"Purchase could not complete."));
            dfhost.HostBridge.hostLog("scratch: purchase refused: "+error);
        }
    }
    static synchronized boolean open(beo player,gxu inventory,buk ticket,int tier){
        if(player.Kw()==null || !DfLootBoxes.usable(player,inventory,ticket)){
            DfFigurinePlacement.say(player,"You cannot scratch this ticket right now.");return false;
        }
        long now=System.currentTimeMillis();
        int owner=player.Kw().getGUID().getObjectSpaceGUID();
        if(now>=nextSweep){sessions.values().removeIf(s->s.expires<=now);nextSweep=now+TTL;}
        long item=ticket.getGUID().getGUID();
        Session s=sessions.get(owner);
        if(s==null || s.paid || s.expires<=now || s.item!=item){
            s=new Session(item,tier,now);sessions.put(owner,s);
        }
        send(player,"open|"+s.token+"|"+s.tier);
        return true;
    }
    private static synchronized void reveal(DfChatCommands.Ctx command){
        beo player=DfChatCommands.body(command.pso);
        if(player==null || player.Kw()==null || command.args.length!=2 || !"reveal".equals(command.args[0]))return;
        Session s=sessions.get(player.Kw().getGUID().getObjectSpaceGUID());
        String token=command.args[1];
        if(!token.matches("[0-9a-f]{32}"))return;
        if(s==null || s.expires<=System.currentTimeMillis() || !s.token.equals(token)){
            send(player,"error|"+token+"|Reopen the ticket to scratch it.");return;
        }
        try{
            if(!s.paid){
                gxu inv=DfLootBoxes.inventory(player);
                buk ticket=inv==null?null:DfLootBoxes.owned(inv,new SFGUID(s.item));
                if(!DfLootBoxes.usable(player,inv,ticket) || ScratchTickets.tier(hsj.bvJ().getName(ticket.br()))!=s.tier)
                    throw new IllegalStateException("That ticket is no longer available in your backpack.");
                if(s.prize==-2){s.prize=ScratchTickets.winner(RANDOM.nextInt(10000));s.board=ScratchTickets.board(s.prize,RANDOM);}
                if(!DfLootBoxes.exchange(player,inv,ticket,ScratchTickets.reward(s.prize,s.tier)))
                    throw new IllegalStateException("The ticket was kept. Make room in your backpack and try again.");
                s.paid=true;
            }
            send(player,"result|"+s.token+"|"+s.board+"|"+s.prize);
        }catch(Exception error){
            dfhost.HostBridge.hostLog("scratch: settlement refused: "+error);
            send(player,"error|"+s.token+"|"+(error instanceof IllegalStateException && error.getMessage()!=null?
                error.getMessage().replace('|',' '):"Could not settle this ticket. Try again."));
        }
    }
    private DfScratchTickets() {}
}
