import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


final class DfMasteryTaunt {
    static final int CONTROL=910000002;
    private static final long DURATION=4000;
    private static final Map<Long,Call> active=new LinkedHashMap<Long,Call>();
    private static final class Call {
        final long caster,end;
        final SFVector3 origin;
        final boolean cone;
        final float yaw;
        final int rank;
        Call(long caster,long end,SFVector3 origin,boolean cone,float yaw,int rank){
            this.caster=caster;this.end=end;this.origin=origin;this.cone=cone;this.yaw=yaw;this.rank=rank;
        }
    }
    static boolean send(beo caster,boolean cone,long now,int rank){
        jei rotation=caster.bu().getRotation();
        if(!hip.bqB()||cone&&rotation==null)return false;
        float yaw=rotation==null?0:(float)Math.atan2(2*(rotation.x*rotation.z+rotation.jxk*rotation.y),
            1-2*(rotation.x*rotation.x+rotation.y*rotation.y));
        int node=Integer.getInteger("dfhost.gmSpawnNode",400);
        if(node<=0||node>=1024||!Float.isFinite(yaw))return false;
        SFGUID from=caster.getGUID();
        SFGUID target=bvd.f(bvd.cUM,node,bvd.cUM.getObjectSpaceGUID());
        exv engine=caster.getMessageDelegator();
        cvq call=(cvq)engine.a(11015,from,target);
        call.ecV=false;call.ecW=CONTROL;call.dD=from;
        call.ecX=caster.bu().getPosition().createCopy();call.ecY=new jei();
        call.rH=from.getGUID()+"|"+now+"|"+(cone?1:0)+"|"+Float.toString(yaw)+"|"+rank;
        DfGmSpawn.stamp(call);
        engine.w(call);
        return true;
    }

    static String accept(cvq call){
        if(!DfRoa64SkillTiming.enabled()||call.ecX==null||call.rH==null||call.rH.length()>100)
            return "rejected: invalid mastery taunt";
        try{
            String[] fields=call.rH.split("\\|",-1);
            if(fields.length!=5||!fields[2].matches("[01]"))return "rejected: invalid mastery taunt fields";
            long caster=Long.parseLong(fields[0]),when=Long.parseLong(fields[1]),now=System.currentTimeMillis();
            float yaw=Float.parseFloat(fields[3]);
            int rank=Integer.parseInt(fields[4]);
            if(caster!=call.cC().getGUID()||when>now+250||when<now-DURATION||!Float.isFinite(yaw)||rank<0||rank>4)
                return "rejected: invalid mastery taunt identity or time";
            if(active.size()>=128&&!active.containsKey(caster))active.remove(active.keySet().iterator().next());
            Call old=active.get(caster);
            if(old==null||when+DURATION>old.end)
                active.put(caster,new Call(caster,when+DURATION,call.ecX.createCopy(),fields[2].equals("1"),yaw,rank));
            return "mastery: AI taunt accepted";
        }catch(NumberFormatException invalid){return "rejected: invalid mastery taunt number";}
    }
    static boolean inArea(SFVector3 origin,SFVector3 actor,boolean cone,float yaw){
        return inArea(origin,actor,cone,yaw,0);
    }
    static boolean inArea(SFVector3 origin,SFVector3 actor,boolean cone,float yaw,int rank){
        if(!DfSmite.within(origin,actor,cone?7.5+1.4*rank:20))return false;
        if(!cone)return true;
        double dx=actor.x-origin.x,dz=actor.z-origin.z;
        double norm=Math.sqrt(dx*dx+dz*dz);
        return norm<.01||(dx*Math.sin(yaw)+dz*Math.cos(yaw))>=norm*Math.sqrt(.5);
    }
    public static kfz target(xp controller,lzi monster,kfz original){
        if(active.isEmpty()||!DfSlayerSouls.monster(monster.ResourceType))return original;
        long now=System.currentTimeMillis();
        Call chosen=null;
        kfz result=original;
        for(Iterator<Call> it=active.values().iterator();it.hasNext();){
            Call call=it.next();
            if(now>=call.end){it.remove();continue;}
            if((chosen!=null&&call.end<chosen.end)||!inArea(call.origin,monster.getPosition(),call.cone,call.yaw,call.rank))continue;
            SFGUID caster=new SFGUID(call.caster);
            for(Object object:monster.cth()){
                kfz candidate=(kfz)object;
                if(candidate.DI()!=null&&candidate.DI().equalsWithoutNodeID(caster)&&candidate.bbg()&&candidate.px()
                        &&!candidate.bZV()&&controller.j(candidate)&&controller.i(candidate)
                        &&DfSmite.within(candidate.getPosition(),monster.getPosition(),30)){
                    chosen=call;result=candidate;break;
                }
            }
        }
        return result;
    }
    private DfMasteryTaunt(){}
}
