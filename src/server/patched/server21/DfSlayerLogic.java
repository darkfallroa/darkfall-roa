import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class DfSlayerLogic extends ffc {
    static final String MASTER="r_NPC Ork Slayer Master",BOARD="r_Slayer Contract Board";
    final boolean master;
    private DfSlayerLogic(boolean master){super(true);this.master=master;ObjectType=master?167:166;fZS=master?1024:512;}
    static boolean master(inn npc){return npc!=null&&npc.br()>0&&MASTER.equalsIgnoreCase(hsj.bvJ().getName(npc.br()));}
    public static void attach(inn npc){
        if(!DfSlayer.enabled()||npc.br()<=0)return;
        String name=hsj.bvJ().getName(npc.br());boolean master=MASTER.equalsIgnoreCase(name);
        if(!master&&!BOARD.equalsIgnoreCase(name))return;
        try{
            DfSlayer.rules();
            exv engine=npc.getMessageDelegator();DfSlayerLogic logic=new DfSlayerLogic(master);
            logic.setGUID(engine.DT());engine.a(logic);
            abg relation=new abg(npc.getGUID(),logic.getGUID(),1029);relation.setGUID(engine.DT());engine.a(relation);
            dfhost.HostBridge.hostLog("slayer: attached "+name+" to "+npc.getGUID());
        }catch(RuntimeException error){dfhost.HostBridge.hostLog("slayer: NPC attach refused: "+error);}
    }
    static beo player(inn npc,int node){
        if(npc==null||node<1024)return null;cis session=npc.Dy(node);
        if(session==null||session.cQe==null)return null;
        int character=session.cQe.getObjectSpaceGUID();
        for(beo body:DfSkillExt.onlineBodies())if(body.Kw()!=null&&body.Kw().uD()==node&&body.getGUID().getObjectSpaceGUID()==character&&near(npc,body))return body;
        return null;
    }
    static SFVector3 position(inn npc){
        if(npc==null||npc.DI()==null)return null;
        kof object=npc.getMessageDelegator().br(npc.DI());
        if(object instanceof gcu&&((gcu)object).bu()!=null)return ((gcu)object).bu().getPosition();
        return object instanceof bdf?((bdf)object).getPosition():null;
    }
    static boolean near(inn npc,beo body){
        if(body==null||!body.bbg()||body.bu()==null)return false;
        SFVector3 a=position(npc),b=body.bu().getPosition();if(a==null||b==null)return false;
        float x=a.x-b.x,y=a.y-b.y,z=a.z-b.z;return x*x+y*y+z*z<=16f*16f;
    }
    boolean valid(beo body){return body!=null&&body.Kw()!=null&&player((inn)fZT,body.Kw().uD())==body;}
    String camp(){SFVector3 p=position((inn)fZT);return p==null?null:DfSlayer.rules().nearestDealPoint(p.x,p.z);}
    @Override public void b(cis session){
        try{
            beo body=player((inn)fZT,session.ano);
            if(body!=null){
                DfSlayer.opened(body,this);
                if(master)dfhost.HostBridge.hostLog("slayer: Aero session node="+session.ano+" guideStep="+DfSlayer.get(body,DfSlayer.GUIDE));
            }else if(master)dfhost.HostBridge.hostLog("slayer: Aero session did not match a nearby character, node="+session.ano);
        }
        catch(RuntimeException error){dfhost.HostBridge.hostLog("slayer: open refused: "+error);}
    }
    @Override public void receiveMessage(SFMessageBase message){
        if(!(message instanceof ggz)){super.receiveMessage(message);return;}
        ggz request=(ggz)message;SFGUID sender=request.cC();
        beo body=sender==null?null:player((inn)fZT,sender.getNodeID());
        if(body==null||DfSlayer.throttle(body))return;
        try{
            if(master){
                if(request.hnB==9||request.hnB==10)DfSlayerTrials.interact(body,request.hnB==10);
            }else switch(request.hnB){
                case 6:DfSlayer.accept(body,request.SkillType,camp());break;
                case 11:DfSlayer.reroll(body,request.SkillType,camp());break;
                case 12:DfSlayer.deal(body,camp());break;
                case 14:DfSlayer.handIn(body,request.SkillType,true);break;
                default:break;
            }
        }catch(RuntimeException error){DfSlayer.say(body,"The request could not be completed.");dfhost.HostBridge.hostLog("slayer: transaction refused: "+error);}
    }

    public static boolean buy(lvl logic,ggz request){
        if(!(logic.fZT instanceof inn)||!master((inn)logic.fZT))return false;
        if(!DfSlayer.enabled())return true;
        if(request.cC()==null||request.Mb==null)return true;
        inn npc=(inn)logic.fZT;beo body=player(npc,request.cC().getNodeID());
        if(body==null||DfSlayer.throttle(body))return true;
        boolean ok=false;
        try{
            jzy item=npc.ceg()==null?null:npc.ceg().jx(bvd.i(request.Mb,logic.getGUID().getNodeID()));
            if(item!=null)ok=DfSlayer.buy(body,DfSlayerConfig.getSlayerBuyKind(item.br()),request.hnD);
        }catch(RuntimeException error){dfhost.HostBridge.hostLog("slayer: purchase refused: "+error);}
        if(!ok)DfSlayer.say(body,"Purchase unavailable. Check your Slayer points and backpack space.");
        exv engine=logic.getMessageDelegator();ard reply=(ard)engine.a(11782,logic.getGUID(),request.cC());reply.aXH=ok;engine.w(reply);
        return true;
    }
}
