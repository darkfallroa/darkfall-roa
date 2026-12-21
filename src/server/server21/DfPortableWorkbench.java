import java.nio.file.*;
import java.util.*;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class DfPortableWorkbench {
    static final int ITEM=990470, TABLE=990471, MAX_TABLES=128;
    private static final Map<SFGUID,Long> live=new HashMap<SFGUID,Long>();
    private static DfWorkbenchState state;
    private static long nextTick;
    private static final String MODEL="prop/imported/imported_model_b7774be41b2b.xml";
    private DfPortableWorkbench(){}
    private static DfWorkbenchState state(){
        if(state==null){
            String path=System.getProperty("dfhost.worldEdit.file");
            if(path==null)throw new IllegalStateException("Workbench state is not configured");
            state=new DfWorkbenchState(Paths.get(path).toAbsolutePath().resolveSibling("portable-workbenches.properties"));
        }
        return state;
    }
    static void register(){
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))return;
        DfChatCommands.register("workbench","summon","summon your equipped portable workbench",new String[0],
            DfChatCommands.PLAYER,c->{if(c.args.length==3&&c.args[0].equals("summon")){
                float[] direction=direction(Float.parseFloat(c.args[1]),Float.parseFloat(c.args[2]));
                if(direction!=null)summon(DfChatCommands.body(c.pso),direction[0],direction[1]);
            }});
    }
    static float[] direction(float x,float z){
        double length=Math.hypot(x,z);
        return !Float.isFinite(x)||!Float.isFinite(z)||length<.01||length>2?null:new float[]{(float)(x/length),(float)(z/length)};
    }
    private static boolean alive(beo p){
        return p!=null&&p.Kw()!=null&&p.bu()!=null&&p.bu().isReadyToRun()&&p.bbg()&&!p.KB()
            &&p.iH()!=null&&p.iH().LI()!=null&&p.iH().LI().isAlive()&&!p.iH().LI().bXY();
    }
    static void summon(beo p,float fx,float fz){
        if(!alive(p))return;
        DfQuestTargets.Entry entry=null;
        boolean committed=false;
        try{
            if(!(p.eR().rK() instanceof jua))throw new IllegalArgumentException("Equip a portable workbench first.");
            jua inventory=(jua)p.eR().rK();
            buk item=inventory.c(SFPaperdollConstants$LayerTypes.valueOf("LAYER_WORKBENCH"));
            if(item==null||item.br()!=ITEM||item.eo()!=1||!inventory.ccX().ix(item.getGUID()))
                throw new IllegalArgumentException("Equip a portable workbench in its paperdoll slot first.");
            long now=System.currentTimeMillis();int character=p.Kw().getGUID().getObjectSpaceGUID();
            long remaining=state().ready(character)-now;
            if(remaining>0)throw new IllegalArgumentException("Workbench ready in "+((remaining+59999)/60000)+" minute(s).");
            int used=state().used(item.getGUID().getGUID());
            if(used>=DfWorkbenchState.CHARGES)throw new IllegalArgumentException("This workbench is broken.");
            kof raw=jej.gcl.br(item.getGUID());
            if(!(raw instanceof gcu)||((gcu)raw).aup().jt(1232)==null)
                throw new IllegalStateException("Workbench durability resource is not ready");
            gcu physical=(gcu)raw;
            if(live.size()>=MAX_TABLES)throw new IllegalArgumentException("Too many workbenches are active. Try again shortly.");
            SFVector3 position=p.bu().getPosition();
            dfhost.services.DeployProbe.Result spot=dfhost.services.DeployProbe.mount(
                position.x,position.y+1.7f,position.z,fx,0,fz,fx,fz,3.5f);
            if(!spot.ok||spot.y>position.y+2||spot.y<position.y-3)
                throw new IllegalArgumentException("There is no clear ground for the workbench here.");
            for(float dx:new float[]{-1,1})for(float dz:new float[]{-.85f,.85f}){
                int[] status=new int[2];float floor=dfhost.services.FallProbe.support(spot.x+dx,spot.y+.5f,spot.z+dz,.5f,1.2f,status);
                if(!Float.isFinite(floor)||Math.abs(floor-spot.y)>.45f)
                    throw new IllegalArgumentException("The workbench needs a flatter, clear surface.");
            }
            entry=new DfQuestTargets.Entry();entry.type=TABLE;entry.resource="r_Portable Crafting Table";
            entry.description=MODEL;entry.display="Portable Workbench";entry.pos=new SFVector3(spot.x,spot.y,spot.z);
            entry.rot=new SFVector3(0,(float)Math.atan2(fx,fz),0);
            String error=DfQuestTargets.create(entry,jej.gcl,bvd.cWR.getOSGUID());
            if(error!=null)throw new IllegalStateException(error);

            state().commit(character,item.getGUID().getGUID(),now);committed=true;
            live.put(entry.guid,now+DfWorkbenchState.LIFETIME);
            if(used+1==DfWorkbenchState.CHARGES){
                inventory.it(item.getGUID());
                DfFigurinePlacement.say(p,"Workbench summoned for 1 minute. Your anvil has broken after its tenth summon.");
            }else{


                physical.aup().j(1232,Math.min(0,9-used-physical.aup().q(1232)));
                DfFigurinePlacement.say(p,"Workbench summoned for 1 minute. "+(9-used)+" summons remaining. Cooldown: 1 minute.");
            }
            announce(p,entry.pos);
        }catch(Exception error){
            if(!committed&&entry!=null&&entry.guid!=null)remove(entry.guid);
            dfhost.HostBridge.hostLog("workbench: summon refused: "+error);
            if(!(error instanceof IllegalArgumentException))error.printStackTrace();
            DfFigurinePlacement.say(p,error instanceof IllegalArgumentException?error.getMessage():
                committed?"Your workbench was summoned; its cooldown is active.":"The workbench could not be placed. No summon was spent.");
        }
    }
    private static void announce(beo owner,SFVector3 position){
        String name=owner.Kw().kQ();
        String encoded=Base64.getEncoder().encodeToString(name.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        for(beo player:DfSkillExt.onlineBodies()){
            if(!alive(player))continue;
            SFVector3 at=player.bu().getPosition();
            double dx=at.x-position.x,dy=at.y-position.y,dz=at.z-position.z;
            if(dx*dx+dy*dy+dz*dz<=2500)DfFigurinePlacement.say(player,"[workbench-ui] placed|"+encoded);
        }
    }
    static boolean use(SFGUID source,gcu table){
        if(table.br()!=TABLE)return false;
        kof raw=source==null?null:jej.gcl.br(source);
        beo p=raw instanceof beo?(beo)raw:raw instanceof jis?((jis)raw).bQR():null;
        Long until=live.get(table.getGUID());
        if(!alive(p))return true;
        SFVector3 a=p.bu().getPosition(),b=table.bu()==null?null:table.bu().getPosition();
        if(until==null||System.currentTimeMillis()>=until||b==null||!DfWorkbenchState.inRange(a.x,a.y,a.z,b.x,b.y,b.z)){
            DfFigurinePlacement.say(p,"Move within 10 metres of an active workbench.");return true;
        }
        DfFigurinePlacement.say(p,"[workbench-ui] open");return true;
    }
    private static void remove(SFGUID id){
        kof object=jej.gcl.br(id);if(object instanceof gcu)((gcu)object).selfDestruct();
    }
    static gcu nearby(beo player){
        if(!alive(player))return null;
        SFVector3 a=player.bu().getPosition();long now=System.currentTimeMillis();
        for(Map.Entry<SFGUID,Long> entry:live.entrySet()){
            if(now>=entry.getValue())continue;
            kof raw=jej.gcl.br(entry.getKey());if(!(raw instanceof gcu))continue;
            gcu table=(gcu)raw;SFVector3 b=table.bu()==null?null:table.bu().getPosition();
            if(b!=null&&DfWorkbenchState.inRange(a.x,a.y,a.z,b.x,b.y,b.z))return table;
        }
        return null;
    }
    static boolean active(SFGUID table,SFVector3 position){
        Long until=live.get(table);kof raw=table==null?null:jej.gcl.br(table);
        if(until==null||System.currentTimeMillis()>=until||!(raw instanceof gcu)||position==null||((gcu)raw).bu()==null)return false;
        SFVector3 b=((gcu)raw).bu().getPosition();return DfWorkbenchState.inRange(position.x,position.y,position.z,b.x,b.y,b.z);
    }
    static boolean prepareSession(beo player,adp request){
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))return true;
        if(request.akl!=200101&&request.akl!=TABLE)return true;
        if(request.akl==TABLE){
            gcu table=nearby(player);
            if(table==null){DfFigurinePlacement.say(player,"Move within 10 metres of an active workbench.");return false;}
            request.akn=table.getGUID();request.ako=new SFVector3(table.bu().getPosition());
            request.akk=euj.rB(TABLE);
        }else{
            request.akk=euj.rB(200101);
        }
        return true;
    }
    public static boolean craftAllowed(kor skill){
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||!(skill.aty().bWI() instanceof beo))return true;
        beo player=(beo)skill.aty().bWI();
        cbg raw=player.Kv().c(spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        if(!(raw instanceof cgf))return false;
        cgf session=(cgf)raw;
        if(session.adp()!=200101&&session.adp()!=TABLE)return true;
        int profession=session.adp()==TABLE?baseProfession(skill.gQ()):skill.gQ();
        boolean known=false;if(session.akk!=null)for(int type:session.akk)if(baseProfession(type)==profession)known=true;
        if(!known)return false;
        return session.adp()!=TABLE||active(session.adq(),player.bu().getPosition());
    }
    static int baseProfession(int type){
        switch(type){
            case 971170363:return 47565527;
            case 177712047:return 544075739;
            case 48672112:return 44902916;
            case 151768:return 147902503;
            case 54490547:return 54490546;
            case 465929519:return 465929518;
            case 354477449:return 433802568;
            default:return type;
        }
    }
    static void tick(){
        long now=System.currentTimeMillis();if(now<nextTick)return;nextTick=now+250;
        for(Iterator<Map.Entry<SFGUID,Long>> it=live.entrySet().iterator();it.hasNext();){
            Map.Entry<SFGUID,Long> e=it.next();
            if(now>=e.getValue()){remove(e.getKey());it.remove();}
            else if(jej.gcl.br(e.getKey())==null)it.remove();
        }
    }
}
