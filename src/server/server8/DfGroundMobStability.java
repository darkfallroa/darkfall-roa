import dfhost.services.GroundMobStability;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;


public final class DfGroundMobStability {
    private static final boolean ENABLED=Boolean.getBoolean("dfhost.ai.groundMobStability");
    private static final boolean PATROL=Boolean.getBoolean("dfhost.ai.patrolIdleRecovery");

    public static boolean allow(lzi actor,int mode,int direction) {
        if(mode==arc.aQZ || mode==arc.aRe) {
            if(DfDeadeyeDraw.holdsMovement(actor))return false;
            if(!engaged(actor) && !GroundMobStability.allowPatrol(actor.ctk()))return false;
        }
        return !ENABLED || (mode!=arc.aQZ && mode!=arc.aRe) || !engaged(actor)
                || GroundMobStability.allow(actor.ctk(),direction);
    }

    public static void patrolTick(lzi actor) {
        if(!PATROL || actor.lDf==null || actor.ctt()==null || actor.ctn()==null)return;
        boolean idle=!engaged(actor);
        if(GroundMobStability.patrol(actor.ctk(),idle,idle && (activeMovement(actor,arc.aQZ)!=null
                || activeMovement(actor,arc.aRe)!=null),System.nanoTime()))
            actor.lDf.dfPatrolIdle();
    }

    public static void clearPatrolMovement(lzi actor) {
        stopMovement(actor,arc.aQZ);
        if(arc.aRe!=arc.aQZ)stopMovement(actor,arc.aRe);
    }

    private static loa activeMovement(lzi actor,int type) {
        kor motion=actor.ctt().jm(type);
        return motion instanceof loa && ((loa)motion).cnO()!=SFActiveSkill$SkillStates.IDLE?(loa)motion:null;
    }

    private static void stopMovement(lzi actor,int type) {
        loa motion=activeMovement(actor,type);
        if(motion!=null && actor.ctn().lv(motion.gQ()))
            ejg.a(actor.ctj(),type,actor.getMessageDelegator(),actor.getGUID());
    }

    public static void stopped(lzi actor) {
        if(ENABLED)GroundMobStability.stopped(actor.ctk());
    }

    public static boolean brace(lzi actor) {
        if(!ENABLED || actor.lDf==null || !engaged(actor))return false;
        loa attack=actor.dfMeleeSkill();
        if(attack==null || actor.dfSelectedMelee(attack.gQ()) || !braces(attack.cnO()))return false;
        actor.lDf.cva();
        actor.stop();
        return true;
    }

    static boolean braces(SFActiveSkill$SkillStates state) {
        return state==SFActiveSkill$SkillStates.CHARGING || state==SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE
                || state==SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT || state==SFActiveSkill$SkillStates.PRE_ATTACK;
    }

    private static boolean engaged(lzi actor) {
        kfz target=actor.ctl()==null?null:actor.ctl().py();
        return target!=null && target.bbg() && !target.bZV();
    }
}
