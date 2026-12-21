import java.util.Map;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.util.SFVector3;


final class DfDeadeyeDraw {
    private static final int RESOURCE=Integer.getInteger("dfhost.ai.testDeadeyeDraw",0);
    private static final long RELEASE_RETRY=300_000_000L, AIM_GRACE=600_000_000L, REDRAW_DELAY=500_000_000L;
    private static final Map<lzi,Draw> DRAWS=new WeakHashMap<>();
    private static final Map<lzi,AttachRetry> ATTACHES=new WeakHashMap<>();
    private static int traces;

    enum Decision { WAIT, FIRE, LOWER }

    static final class Draw {
        final loa skill;
        final int session;
        final kfz target;
        long invalidSince=-1, lastSend=-1, redrawAt;

        Draw(loa skill,int session,kfz target) {
            this.skill=skill;this.session=session;this.target=target;
        }

        Decision decide(boolean valid,boolean ready,long now) {
            if(lastSend>=0 && now-lastSend<RELEASE_RETRY)return Decision.WAIT;
            if(valid) {
                invalidSince=-1;
                return ready?Decision.FIRE:Decision.WAIT;
            }
            if(invalidSince<0)invalidSince=now;
            return now-invalidSince>=AIM_GRACE?Decision.LOWER:Decision.WAIT;
        }
    }

    private static loa bow(lzi actor) {
        return RESOURCE>0 && actor.cts()!=null && actor.cts().br()==RESOURCE
                && actor.dfAttackType()==SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE?actor.dfMeleeSkill():null;
    }

    static boolean drawn(SFActiveSkill$SkillStates state) {
        return state==SFActiveSkill$SkillStates.CHARGING || state==SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE
                || state==SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT;
    }

    static boolean holdsMovement(lzi actor) {
        loa skill=bow(actor);
        return skill!=null && (drawn(skill.cnO()) || skill.cnO()==SFActiveSkill$SkillStates.PRE_ATTACK);
    }


    public static boolean holdAttack(lzi actor) {
        loa skill=bow(actor);
        if(skill==null)return false;
        Draw draw=DRAWS.get(actor);
        return drawn(skill.cnO()) || draw!=null && draw.redrawAt>System.nanoTime();
    }

    public static boolean holdSwap(lzi actor) {
        return holdsMovement(actor);
    }

    static final class AttachRetry {
        private final long[] sent=new long[2];
        private final boolean[] seen=new boolean[2];
        boolean allow(boolean ranged,long now) {
            int side=ranged?1:0;
            if(seen[side] && now-sent[side]<1_000_000_000L)return false;
            seen[side]=true;
            sent[side]=now;
            return true;
        }
    }


    public static void equip(awe inventory,dny setup,boolean ranged,lzi actor) {
        if(RESOURCE>0 && actor.cts()!=null && actor.cts().br()==RESOURCE) {
            if(inventory==null || setup==null)return;
            spenefett.util.SFGUID weapon=ranged?setup.exj:setup.exi;
            if((setup.exp==null || !inventory.cb(setup.exp)) && (weapon==null || !inventory.cb(weapon)))return;
            if(!ATTACHES.computeIfAbsent(actor,key->new AttachRetry()).allow(ranged,System.nanoTime()))return;
        }
        heq.a(inventory,setup,ranged);
    }

    private static boolean ready(loa skill) {
        return skill.cnO()==SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE
                || skill.cnU() instanceof jvp && skill.cnY()>=((jvp)skill.cnU()).jSM;
    }

    public static void tick(lzi actor) {
        loa skill=bow(actor);
        if(skill==null || actor.lDf==null)return;
        long now=System.nanoTime();
        if(!drawn(skill.cnO())) {
            if(holdsMovement(actor))actor.stop();
            Draw old=DRAWS.get(actor);
            if(old!=null && now>=old.redrawAt)DRAWS.remove(actor);
            return;
        }
        kfz target=actor.ctl()==null?null:actor.ctl().py();
        Draw draw=DRAWS.get(actor);
        if(draw==null || draw.skill!=skill || draw.session!=skill.BO()) {
            draw=new Draw(skill,skill.BO(),target);
            DRAWS.put(actor,draw);
        }
        actor.stop();
        boolean sameTarget=target!=null && target==draw.target && target.bbg() && !target.bZV();
        if(sameTarget)actor.lDf.cva();
        boolean valid=sameTarget && SFVector3.distance(actor.getPosition(),target.getPosition())<150f
                && actor.ctB() && actor.ctl().ps();
        Decision decision=draw.decide(valid,ready(skill),now);
        if(decision==Decision.WAIT || !actor.ctn().lv(skill.gQ()))return;
        if(decision==Decision.FIRE)actor.csG();
        aow request=(aow)actor.getMessageDelegator().a(4618,actor.getGUID(),actor.ctj());
        request.SkillType=skill.gQ();
        request.hQ=skill.BO();
        request.aNm=decision==Decision.LOWER;
        actor.getMessageDelegator().w(request);
        draw.lastSend=now;
        if(decision==Decision.LOWER)draw.redrawAt=now+REDRAW_DELAY;
        if(traces++<40)System.out.println("[deadeye draw] "+actor.ctj()+" session="+skill.BO()+" "+decision);
    }

    private DfDeadeyeDraw() {}
}
