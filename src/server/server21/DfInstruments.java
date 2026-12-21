import java.util.Map;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.util.SFVector3;


public final class DfInstruments {
    private static final Map<beo,Long> notes=new WeakHashMap<beo,Long>();
    private static final Map<beo,Integer> playing=new WeakHashMap<beo,Integer>();
    private DfInstruments() { }
    public static boolean valid(int instrument,int note) {
        if(instrument==1||instrument==3)return note>=48&&note<=84;
        if(instrument==2)return note>=60&&note<=96;
        if(instrument==4)for(int n:new int[]{36,41,45,48,38,37})if(n==note)return true;
        return false;
    }
    static int equipped(beo body) {
        return equipped(body,true);
    }
    static int equipped(beo body,boolean drawn) {
        if(body==null||!body.bbg()||body.KB()||body.eR()==null||!(body.eR().rK() instanceof jua))return 0;
        buk item=((jua)body.eR().rK()).c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if(item==null||drawn&&!item.Xc())return 0;
        for(int i=1;i<=4;i++)if(item.br()==990100+i)return i;
        return 0;
    }
    public static void register() {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))return;
        DfChatCommands.register("instrument","note ID NOTE | anim STATE","play an equipped instrument",
            new String[0],DfChatCommands.PLAYER,new DfChatCommands.Handler(){
                public void run(DfChatCommands.Ctx c)throws Exception{command(DfChatCommands.body(c.pso),c.args);}
            });
    }
    static void command(beo body,String[] args)throws Exception {
        if(args.length==1&&(args[0].equals("ready")||args[0].equals("stop"))) {
            int held=equipped(body,false);if(held==0)return;
            jua inventory=(jua)body.eR().rK();buk item=inventory.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
            if(args[0].equals("ready")) {
                if(item.Xc())return;
                java.lang.reflect.Method draw=jua.class.getDeclaredMethod("h",buk.class,boolean.class);draw.setAccessible(true);
                draw.invoke(inventory,item,true);
            }else {
                playing.remove(body);body.iH().pW().bBG();
                if(item.Xc())((DfAutoAmmoHost)inventory).dfAutoAmmoSheathe(item,true,false,false);
            }
            return;
        }
        int instrument=equipped(body);if(instrument==0)return;
        if(args.length==2&&args[0].equals("anim")) {
            int animation=Integer.parseInt(args[1]);
            if(animation!=83886583+instrument&&animation!=83886579+instrument&&animation!=0)return;
            if(animation==0){playing.remove(body);body.iH().pW().bBG();}
            else{playing.put(body,instrument);body.iH().pW().EQ(animation);}
            return;
        }
        if(args.length!=3||!args[0].equals("note"))return;
        int requested=Integer.parseInt(args[1]),note=Integer.parseInt(args[2]);
        if(requested!=instrument||!valid(instrument,note))return;
        long now=System.nanoTime();Long before=notes.get(body);
        if(before!=null&&now-before<30000000L)return;
        notes.put(body,now);
        if(body.bu()==null||body.bu().getPosition()==null)return;
        SFVector3 position=body.bu().getPosition();
        for(beo listener:DfSkillExt.onlineBodies()) {
            if(listener==body||listener.Kw()==null||listener.bu()==null)continue;
            SFVector3 other=listener.bu().getPosition();if(other==null)continue;
            double dx=position.x-other.x,dy=position.y-other.y,dz=position.z-other.z;
            if(dx*dx+dy*dy+dz*dz>70*70)continue;
            exv messages=body.getMessageDelegator();
            ccc message=(ccc)messages.a(13062,body.getGUID(),
                bvd.e(bvd.cZc,listener.Kw().uD(),listener.Kw().getGUID().getObjectSpaceGUID()));
            SFSpecialEffectConfig config=new SFSpecialEffectConfig();
            config.SpecialEffectType=Math.abs("se_instrument_note".hashCode());
            config.TargetPosition=new SFVector3(position);config.TargetObjectGUID=body.bu().getGUID();


            config.SourcePosition=new SFVector3(instrument,note,0);config.ConfigType=2;
            config.StartTime=messages.yx().TotalTime;message.dxf=config;message.kl=messages.DT();messages.w(message);
        }
    }
    public static void tick() {
        java.util.Iterator<Map.Entry<beo,Integer>> it=playing.entrySet().iterator();
        while(it.hasNext()) {
            Map.Entry<beo,Integer> entry=it.next();
            if(equipped(entry.getKey())!=entry.getValue()) {
                if(entry.getKey().iH()!=null)entry.getKey().iH().pW().bBG();it.remove();
            }
        }
    }
}
