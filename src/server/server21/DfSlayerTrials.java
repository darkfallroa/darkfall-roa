import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.util.SFVector3;


final class DfSlayerTrials {
    static final int ACTIVE=4103, SWAPPED=4113, TRIAL=4837;
    static final int PRICE=10, COOLDOWN=1800, CAST_MILLIS=7000;
    private static final String[] NAMES={"Berserker","Cutthroat","Vanguard","","Oracle","","Deadeye"};
    private static final Map<beo,Swap> swaps=new WeakHashMap<beo,Swap>();
    private static final class Swap {
        final int path,node;
        final long end;
        final SFVector3 position;
        final float health;
        Swap(beo body,int path,long now){
            this.path=path;node=body.Kw().uD();end=now+CAST_MILLIS;
            SFVector3 p=body.bu().getPosition();
            position=new SFVector3(p.x,p.y,p.z);health=body.aup().q(352);
        }
    }
    static final int[] XP={4104,4105,4106,4107,4121,4122,4123};
    static final int[] TIER={4108,4109,4110,4111,4124,4125,4126};
    static final int[] THRESHOLDS={0,3200,6630,10305,14245,18470,22995,27845,33045,38620,
        44595,50995,57855,65210,73090,81540,90595,100300,110700,121845,
        133790,146595,160320,175030,190795,207690,225800,245205,266005,288300,
        312195,337805,365250,394665,426190,459980,496195,535010,576610,621195,
        668980,720195,775090,833920,896975,964555,1036985,1114615,1197815,1286990};
    static final int[][] COSTS={{1,0},{3,0},{9,2},{27,5}};
    private static final String[] ORBS={"r_Mastery Orb","r_Ancient Orb"};

    static int cap(int tier){return THRESHOLDS[tier*10-1];}
    static int progress(int previous,int tier,float hp,float bonus){
        if(!Float.isFinite(hp)||hp<=0||tier<1||tier>5)return previous;
        double multiplier=hp>700?2.6:hp>400?2.3:2.0;

        double points=hp*multiplier/10.0*Math.max(0,1.0+(Float.isFinite(bonus)?bonus:0)/100.0);
        return Math.min(cap(tier),DfSlayer.plus(previous,(int)points));
    }
    static boolean ready(int tier,int xp){return tier>=1&&tier<=4&&xp>=cap(tier);}
    static int trialId(int path,int tier){return path*10+tier;}
    static boolean known(beo body,int path){
        return DfSlayerSouls.eligiblePath(path)&&DfSlayer.get(body,TIER[path-1])>0;
    }
    static int active(beo body){
        int path=DfSlayer.get(body,ACTIVE);
        return known(body,path)?path:0;
    }
    static int level(beo body,int path){
        if(!known(body,path))return 0;
        int xp=DfSlayer.get(body,XP[path-1]);
        int limit=Math.min(5,DfSlayer.get(body,TIER[path-1]))*10;
        int level=1;
        while(level<limit&&xp>=THRESHOLDS[level])level++;
        return level;
    }

    static int learnPath(beo body){
        int path=DfSlayer.get(body,DfSlayer.PATH);
        if(DfSlayer.get(body,DfSlayer.GUIDE)<2||!DfSlayerSouls.eligiblePath(path))return 0;
        if(DfSlayer.get(body,TIER[path-1])==0)DfSlayer.set(body,TIER[path-1],1);
        if(active(body)==0)DfSlayer.set(body,ACTIVE,path);
        return active(body);
    }
    static void buy(beo body,int path){
        if(!DfSlayerSouls.eligiblePath(path))return;
        if(learnPath(body)==0){DfSlayer.say(body,"Choose your free Slayer mastery first.");return;}
        if(known(body,path)){DfSlayer.say(body,"You already know "+NAMES[path-1]+".");return;}
        if(DfRecall.blocker(body,true)!=null){DfSlayer.say(body,"Stand safely at Aero to learn a mastery.");return;}
        eme wallet=DfRoa64Wallet.currency(body);
        long balance=DfRoa64Wallet.balance(wallet);
        if(balance>=PRICE){
            wallet.ib(Long.toString(balance-PRICE));
            DfRoa64Wallet.reply(body);
        }else if(!pay(body,new String[]{"r_Gold"},new int[]{PRICE})){
            DfSlayer.say(body,"Learning "+NAMES[path-1]+" requires 10 gold in your wallet or backpack.");return;
        }
        DfSlayer.set(body,TIER[path-1],1);
        DfSlayer.publish(body);
        DfSlayer.say(body,"You learned "+NAMES[path-1]+" for 10 gold.");
        dfhost.HostBridge.hostLog("slayer mastery: purchased character="+body.getGUID().getObjectSpaceGUID()+" path="+path);
    }
    static int cooldown(int last,long now){
        if(last<=0)return 0;
        return (int)Math.max(0,COOLDOWN-Math.max(0,now/1000-last));
    }
    private static String blocked(beo body,int path,long now){
        if(!known(body,path))return "That mastery has not been learned.";
        if(active(body)==path)return "That mastery is already active.";
        if(DfRecall.blocker(body,true)!=null||DfTalismanCombat.suppressed(body))return "You cannot switch mastery in combat or while incapacitated.";
        int left=cooldown(DfSlayer.get(body,SWAPPED),now);
        return left==0?null:"Mastery switching is on cooldown for "+left+" seconds.";
    }
    static void beginSwap(beo body,int path){
        long now=System.currentTimeMillis();
        String reason=blocked(body,path,now);
        if(reason!=null){DfSlayer.say(body,reason);return;}
        if(swaps.containsKey(body)){DfSlayer.say(body,"A mastery switch is already in progress.");return;}
        swaps.put(body,new Swap(body,path,now));
        DfSlayer.say(body,"Switching to "+NAMES[path-1]+". Remain still for 7 seconds.");
    }
    static void tickSwap(beo body,long now){
        Swap swap=swaps.get(body);if(swap==null)return;
        String reason=blocked(body,swap.path,now);
        SFVector3 current=body.bu()==null?null:body.bu().getPosition();
        if(reason!=null||body.Kw()==null||body.Kw().uD()!=swap.node||current==null
                ||SFVector3.distance(swap.position,current)>0.75f||body.aup().q(352)<swap.health){
            swaps.remove(body);DfSlayer.say(body,"Mastery switch interrupted.");return;
        }
        if(now<swap.end)return;
        swaps.remove(body);
        DfSlayer.set(body,ACTIVE,swap.path);
        DfSlayer.set(body,SWAPPED,(int)(now/1000));
        DfSlayer.publish(body);
        DfSlayer.say(body,NAMES[swap.path-1]+" is now active.");
        dfhost.HostBridge.hostLog("slayer mastery: activated character="+body.getGUID().getObjectSpaceGUID()+" path="+swap.path);
    }
    static void award(beo body,int path,float hp){
        int i=path-1,previous=DfSlayer.get(body,XP[i]),tier=DfSlayer.get(body,TIER[i]);
        int next=progress(previous,tier,hp,DfSlayer.stat(body,2));
        if(next>previous){
            DfSlayer.set(body,XP[i],next);
            if(ready(tier,next))DfSlayer.say(body,"Mastery level "+(tier*10)+" reached. Visit Aero's Trials tab.");
        }
    }
    static void publish(beo body){
        StringBuilder record=new StringBuilder("[slayer-masteries] ").append(active(body))
            .append('|').append(DfSlayer.get(body,TRIAL)).append('|').append(DfSlayer.get(body,SWAPPED));
        for(int i=0;i<XP.length;i++)record.append('|').append(DfSlayer.get(body,XP[i])).append('|').append(DfSlayer.get(body,TIER[i]));
        record.append('|').append(DfSlayer.encodeText(DfSlayer.getText(body,DfMasteryAbilities.RANK_CHOICE)));
        DfFigurinePlacement.say(body,record.toString());
    }
    static void interact(beo body,boolean complete){
        int path=learnPath(body);
        if(path==0){DfSlayer.say(body,"Choose a Slayer path before taking a Mastery Trial.");return;}
        int tier=DfSlayer.get(body,TIER[path-1]),xp=DfSlayer.get(body,XP[path-1]);
        if(!ready(tier,xp)){DfSlayer.say(body,tier>=5?"All Mastery Trials are complete.":"Reach mastery level "+tier*10+" first.");return;}
        int id=trialId(path,tier);
        if(!complete){
            DfSlayer.set(body,TRIAL,id);
            DfSlayer.say(body,"Mastery Trial "+tier+" accepted. Bring the required orbs to complete it.");
        }else{
            if(DfSlayer.get(body,TRIAL)!=id){DfSlayer.say(body,"Accept the trial first.");return;}
            int[] cost=COSTS[tier-1];
            if(!pay(body,ORBS,cost)){
                DfSlayer.say(body,"Bring "+cost[0]+" Mastery Orbs and "+cost[1]+" Ancient Orbs in your backpack.");
                return;
            }
            DfSlayer.set(body,TIER[path-1],tier+1);
            DfSlayer.set(body,TRIAL,0);
            DfSlayer.say(body,"Trial complete. Your mastery can now reach level "+((tier+1)*10)+".");
        }
        DfSlayer.publish(body);
    }

    private static boolean pay(beo body,String[] names,int[] cost){
        gxu inventory=DfLootBoxes.inventory(body);
        if(inventory==null)return false;
        int[] remaining=cost.clone(),paid=new int[cost.length];
        int[] types=new int[names.length];
        for(int i=0;i<types.length;i++){types[i]=hsj.bvJ().getType(names[i]);if(types[i]<=0)return false;}
        Map<buk,Integer> plan=new LinkedHashMap<buk,Integer>();
        for(Object value:inventory.ccW().aoX().values()){
            jyq object=((aji)value).xA();
            if(!(object instanceof buk))continue;
            buk item=(buk)object;
            for(int i=0;i<types.length;i++){
                if(remaining[i]==0||item.br()!=types[i]||item.eo()<=0||!inventory.ccX().ix(item.getGUID()))continue;
                int count=Math.min(remaining[i],item.eo());
                if(!item.zu()&&count!=item.eo())continue;
                plan.put(item,count);remaining[i]-=count;
            }
        }
        for(int count:remaining)if(count!=0)return false;
        boolean success=false;
        try{
            for(Map.Entry<buk,Integer> entry:plan.entrySet()){
                buk item=entry.getKey();int count=entry.getValue();
                int kind=0;
                while(types[kind]!=item.br())kind++;
                if(!(item.zu()?inventory.A(item.getGUID(),count):inventory.it(item.getGUID())))return false;
                paid[kind]+=count;
            }
            success=true;
            return true;
        }finally{
            if(!success)for(int i=0;i<paid.length;i++)while(paid[i]>0){
                int count=Math.min(20,paid[i]);
                if(!DfSlayer.grant(body,names[i],count)){
                    dfhost.HostBridge.hostLog("slayer purchase: failed to refund "+paid[i]+" "+names[i]);
                    break;
                }
                paid[i]-=count;
            }
        }
    }
}
