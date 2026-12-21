import java.io.File;
import java.util.Map;
import java.util.TreeMap;
import dfhost.world.WalletTransfer;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;


public final class DfVendorSkillExtensions {
    private static final boolean ROA="roa64".equals(System.getProperty("dfhost.clientProfile"));

    private static final class Catalog {
        static final SkillExtensionPrices PRICES=load();
        private static SkillExtensionPrices load() {
            File root=new File(System.getProperty("dfhost.dataRoot",dfhost.Home.win("data\\dev\\dfdata")));
            try{return SkillExtensionPrices.read(new File(root,"xml-files/gamelogicinfo/skillextensions.xml"));}
            catch(Exception error){dfhost.HostBridge.hostLog("skill extension price catalog not loaded: "+error);return null;}
        }
    }

    static int looseCost(int cost,long balance,int loose) {
        if(cost<1 || balance<0 || loose<0)return -1;
        int needed=(int)Math.max(0,cost-balance);
        return loose>=needed?needed:-1;
    }

    private static int carried(fec inventory,int gold) {
        iup resources=inventory.sK(gold);
        return resources==null?0:resources.eo();
    }

    interface Funds {
        long wallet();
        void wallet(long amount);
        int loose();
        boolean spendLoose(int amount);
    }

    static boolean charge(final Funds funds,int cost)throws Exception {
        final long before=funds.wallet();
        final int loose=before>=cost?0:funds.loose();
        final int spend=looseCost(cost,before,loose);
        if(spend<0)return false;
        final long after=before-(cost-spend);
        WalletTransfer.execute(new WalletTransfer.Operation(){
            public long balance(){return funds.wallet();}
            public void balance(long value){if(funds.wallet()!=value)funds.wallet(value);}
            public void move(){if(spend>0 && !funds.spendLoose(spend))throw new IllegalStateException("Backpack payment failed");}
            public boolean committed(){return spend==0?balance()==after:funds.loose()==loose-spend;}
        },before,after);
        return true;
    }

    public static boolean pay(final fec inventory,final int gold,int clientPrice,beo body,jde request) {
        if(!ROA)return inventory.aU(gold,clientPrice);
        SFSkillExtension$ExtensionType type=SFSkillExtension$ExtensionType.getExtensionType(request.hnG);
        SkillExtensionPrices prices=Catalog.PRICES;
        int cost=type==null || prices==null?-1:prices.price(DfSkillExt.tree().getName(request.SkillType),type.name());
        if(request.jwu || cost<1 || !DfSkillExt.has(body,request.SkillType))return false;
        final eme wallet=DfRoa64Wallet.currency(body);
        try {
            if(!charge(new Funds(){
                public long wallet(){return DfRoa64Wallet.balance(wallet);}
                public void wallet(long amount){wallet.ib(Long.toString(amount));}
                public int loose(){return carried(inventory,gold);}
                public boolean spendLoose(int amount){return inventory.aU(gold,amount);}
            },cost)) {
                DfFigurinePlacement.say(body,"[wallet-ui] error|This skill extension costs "+cost+" gold.");
                return false;
            }
            request.fVV=cost;
            return true;
        } catch(Exception error) {
            dfhost.HostBridge.hostLog("skill extension payment refused: "+error);
            return false;
        }
    }

    public static void purchased(beo body,jde request) {
        if(!ROA)return;
        SFSkillExtension$ExtensionType type=SFSkillExtension$ExtensionType.getExtensionType(request.hnG);
        if(type!=null && body.aty().e(request.SkillType,type)) {
            dfhost.HostBridge.hostLog("skill extension purchased: "+DfSkillExt.label(request.SkillType)+" "+type+" for "+request.fVV+" gold");
            try{DfRoa64Wallet.reply(body);}catch(RuntimeException error){
                dfhost.HostBridge.hostLog("skill extension wallet display refresh failed: "+error);
            }
        }
    }


    public static void reply(beo body) {
        if(!ROA || body==null || body.Kw()==null || body.aty()==null)return;
        try {
            StringBuilder text=new StringBuilder("[perk-state] ").append(body.getGUID().getObjectSpaceGUID());
            Map<Integer,efc> owned=new TreeMap<>();
            for(Object value:body.aty().bWS().values()) {
                efc pick=(efc)value;
                if(pick!=null && pick.fil!=null && pick.fil.length>0)owned.put(pick.SkillType,pick);
            }
            for(efc pick:owned.values()) {
                text.append(';').append(pick.SkillType);
                for(int type:pick.aBE())text.append(',').append(type);
            }
            if(text.length()>4096)throw new IllegalStateException("Skill extension snapshot exceeds limit");
            DfFigurinePlacement.say(body,text.toString());
        }catch(RuntimeException error){dfhost.HostBridge.hostLog("skill extension display refresh failed: "+error);}
    }

    private DfVendorSkillExtensions() {}
}
