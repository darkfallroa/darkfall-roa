import java.lang.reflect.Field;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetPriority;




public final class DfPetSpawnpoint extends eal {
    private final SFGUID owner;
    private final SFVector3 initial;
    private String nickname;
    private dnm activation;
    private lzi current;
    private kfz petTarget;
    private double started = -1, lastSeen = -1, namedAt = -1;
    private double nextDiagnostic;
    private int diagnostics;
    private boolean retired, ready;
    private static final Field READY = field(lzi.class, "lDN");
    private static final Field SKILLS = field(lzi.class,"lEb"), INVENTORY = field(lzi.class,"lDJ");
    private static Field field(Class<?> owner, String name) {
        try { Field result = owner.getDeclaredField(name); result.setAccessible(true); return result; }
        catch (ReflectiveOperationException error) { throw new IllegalStateException("Pet runtime needs re-audit", error); }
    }
    public DfPetSpawnpoint(SFGUID owner, SFVector3 at, String nickname) {
        if (owner == null || owner.getObjectGUID() != 50 || at == null)
            throw new IllegalArgumentException("Pet needs an owner PSO and position");
        this.owner = owner; this.initial = at.createCopy(); this.nickname = nickname == null ? "" : nickname;
    }
    @Override public void initialize() {
        int root = hsj.bvJ().getType("r_Pets");
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || root <= 0 || ayG().size() != 1 || ayF() != 1)
            throw new IllegalStateException("Pet generator requires the native ground-pet catalogue and population one");
        for (Object key : ayG().keySet()) {
            int resource = hsj.bvJ().getType((String)key);
            if (resource <= 0 || !hsj.bvJ().isDescendant(resource, root))
                throw new IllegalStateException("A hostile/non-pet resource cannot use the pet controller");
        }
        super.initialize();
        try { activation = (dnm)field(eal.class, "fbp").get(this); }
        catch (IllegalAccessException error) { throw new IllegalStateException(error); }
    }
    public kfz ownerTarget() {
        for (Object entry : ayA()) {
            kfz candidate = (kfz)entry;


            if (candidate.bbg() && sameOwner(owner,candidate.DI())) return candidate;
        }
        return null;
    }
    static boolean sameOwner(SFGUID pso,SFGUID body){
        return pso!=null&&body!=null&&pso.getObjectGUID()==50
            &&(pso.getNodeID()==body.getNodeID()||Integer.getInteger("dfhost.nodeId",-1)==body.getNodeID())
            &&pso.getObjectSpaceGUID()==body.getObjectSpaceGUID();
    }
    @Override public kfz fO(SFGUID guid){
        kfz existing=super.fO(guid);
        if(existing!=null||retired||current==null||!guid.equals(current.ctk()))return existing;



        if(petTarget==null){
            String name=(String)ayG().keySet().iterator().next();
            petTarget=new kfz(this,guid,getPosition(),hsj.bvJ().getType(name),
                SFAIMonsterTarget$SFAITargetType.SPAWN,SFAIMonsterTarget$SFAITargetPriority.NORMAL);
            petTarget.setGUID(MessageDelegator.DT());MessageDelegator.a(petTarget);
        }
        return petTarget;
    }
    public void ownerPosition(SFVector3 at,String name) {
        if(retired)return;
        if(!nickname.equals(name)){nickname=name;namedAt=-1;}
        if(SFVector3.distance(getPosition(),at)<=15)return;
        setPosition(at.createCopy());


        try{
            if(field(eal.class,"ab").get(this)==null)return;
            java.lang.reflect.Method update=eal.class.getDeclaredMethod("gC",boolean.class);update.setAccessible(true);update.invoke(this,false);
        }catch(ReflectiveOperationException error){throw new IllegalStateException("Pet sensor handoff needs re-audit",error);}
        alf movement=(alf)MessageDelegator.a(11077,getGUID(),bvd.cXA);movement.Position=at.createCopy();MessageDelegator.w(movement);
    }
    @Override public SFVector3 ayz() {
        kfz target = ownerTarget();
        SFVector3 at = target == null ? initial : target.getPosition();
        float yaw = target == null ? 0 : target.bZC();
        return new SFVector3(at.x + (float)Math.sin(yaw)*2, at.y, at.z + (float)Math.cos(yaw)*2);
    }
    @Override public void doTick(SFGameTime time) {
        if (retired) return;
        if (current != null && current.isTerminated()) { retire("Pet removed"); return; }
        if (started < 0) started = time.TotalTime;
        kfz target = ownerTarget();
        if (target == null || !target.px()) {
            if (time.TotalTime - (lastSeen < 0 ? started : lastSeen) > (lastSeen < 0 ? 60 : 15)) {
                retire("Owner left the pet sensor"); return;
            }
        } else {
            lastSeen = time.TotalTime;


            ownerPosition(target.getPosition(),nickname);
        }
        if (activation != null) activation.ewU = time.TotalTime;
        boolean prior = hpf.iue; hpf.iue = true;
        try { super.doTick(time); } finally { hpf.iue = prior; }
        if (retired) return;
        if (fbN != null) for (Object entry : fbN.values()) {
            lzi monster = ((gyh)entry).blM();
            if (monster == null) continue;
            if (monster.isTerminated()) { retire("Pet removed"); return; }
            if (current != monster) { current = monster; ready = false; namedAt = -1; }
            try {
                if (!ready && monster.ctZ() && READY.getBoolean(monster)) {
                    ready = true;
                    dfhost.HostBridge.hostLog("pets: ground controller ready owner=" + owner + " pet=" + monster.getGUID());
                }
            } catch (IllegalAccessException error) { throw new IllegalStateException(error); }
            if (ready && namedAt < 0 && !nickname.isEmpty()) { monster.g(1328, nickname); namedAt = time.TotalTime; }
            break;
        }
        if(!ready&&diagnostics<6&&time.TotalTime>=nextDiagnostic){
            nextDiagnostic=time.TotalTime+3;diagnostics++;
            try{dfhost.HostBridge.hostLog("pets: initialization stage owner="+owner+" sensor="+field(eal.class,"fbG").get(this)
                +" navigation="+field(eal.class,"fbx").get(this)+" targets="+ayA().size()+" ownerSeen="+(ownerTarget()!=null)
                +" population="+(fbN==null?0:fbN.size())+" actor="+(current==null?"none":current.getGUID())
                +" targetReady="+(current!=null&&current.ctZ())+" combatReady="+(current!=null&&READY.getBoolean(current))
                +" skills="+(current==null?"none":SKILLS.get(current)==null?"none":((btw)SKILLS.get(current)).px())
                +" inventory="+(current==null?"none":INVENTORY.get(current)==null?"none":((awe)INVENTORY.get(current)).px())
                +" targetController="+(current==null||current.ctl()==null?"none":current.ctl().px())
                +" identities="+targetDiagnostics());}
            catch(IllegalAccessException error){throw new IllegalStateException(error);}
        }
    }
    public boolean ready() { return ready && !retired; }
    private String targetDiagnostics(){
        StringBuilder out=new StringBuilder();int count=0;
        for(Object entry:ayA()){
            if(++count>4)break;kfz target=(kfz)entry;
            out.append(target.cp()).append("/body=").append(target.DI())
                .append("/player=").append(target.bbg()).append("/ready=").append(target.px()).append(';');
        }
        return out.toString();
    }
    public boolean spawned() { return current != null && !retired; }
    public boolean retired() { return retired; }
    public void retire(String reason) {
        if (retired) return;
        retired = true; ready = false;
        if(petTarget!=null){petTarget.selfDestruct();petTarget=null;}
        if (fbN != null) for (Object entry : fbN.values()) {
            lzi monster = ((gyh)entry).blM();
            if (monster != null && !monster.isTerminated()) monster.selfDestruct();
        }
        dfhost.HostBridge.hostLog("pets: ground pet retired owner=" + owner + " reason=" + reason);
        selfDestruct(); MessageDelegator.gA(getGUID());
    }
}
