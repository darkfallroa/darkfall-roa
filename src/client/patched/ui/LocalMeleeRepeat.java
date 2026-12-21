import java.lang.ref.WeakReference;
import java.util.function.BooleanSupplier;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.util.SFGamelogicInfo;

public final class LocalMeleeRepeat {
    private static final int SITHRAS = 123501672;
    private static final int MELEE_TIMER_ATTACK = 520;
    private static final int MELEE_TIMESTEP_ATTACK = 522;
    private static final int[] SITHRA_STEP_CEILINGS = {
        -125, -100, -75, -50, -25, 0, 25, 50, 75, 100, 125, 150, 175, 200, 225, 5000
    };
    private static final float[] SITHRA_STEPS = {
        1.88f, 1.69f, 1.52f, 1.37f, 1.23f, 1.11f, 1f, .90f,
        .81f, .73f, .66f, .59f, .53f, .48f, .43f, .39f
    };
    private static WeakReference<diz> owner = new WeakReference<>(null);
    private static int lastSkill;
    private static int lastTick;

    private LocalMeleeRepeat() {}

    public static boolean melee(int skill) {
        return SFGamelogicInfo.sbz().adz(skill, SFSkillConstants.wap);
    }

    public static boolean start(diz manager, int type) {
        SFActiveSkill skill = manager.bzi(type);
        if (skill == null || !skill.imy() || !skill.isEnabled() || manager.bzo(type)) return false;
        int tick = manager.isy().getMessageDelegator().fcs().TickCount;
        boolean alreadyTried = owner.get() == manager && lastSkill == type && lastTick == tick;
        if (alreadyTried) return false;
        owner = new WeakReference<>(manager);
        lastSkill = type;
        lastTick = tick;
        return manager.aaa(type, (grh)null) && !skill.imy();
    }

    public static boolean startFromInput(diz manager,int type,grh args) {
        if (args != null) return manager.aaa(type,args);
        String name = SFGamelogicInfo.sbz().dww(type);
        if (melee(type) || special(name)) return start(manager,type);
        return manager.aaa(type,args);
    }

    static boolean special(String name) {
        if(name==null)return false;
        String key=name.toLowerCase(java.util.Locale.ROOT);
        return key.startsWith("s_whirlwind attack_") || key.startsWith("s_disabling blow_");
    }

    public static boolean watchesTimer(SFActiveSkill skill) {
        return skill instanceof dhv && !skill.ioy() && skill.iml();
    }

    public static void timerFinished(SFActiveSkill skill) {
        if (!skill.imy()) return;
        diz manager = skill.ioi();
        if (manager == null || !(manager.isy() instanceof cuv)) return;
         
        int type = skill.aod();
        if (owner.get() == manager && lastSkill == type) owner.clear();
        ((cuv)manager.isy()).dfResumeHeldMelee(type);
    }

    public static void alignSwing(enh animation, SFActiveSkill skill, dmd action) {
        if (animation.glh != 0.0f || !localSithra(skill)
                || skill.ilr() != SFActiveSkill$SkillStates.PRE_ATTACK
                || action.iyr() != SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION) return;
        SFSkillTimer timer = skill.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (timer != null && timer.jag() == MELEE_TIMER_ATTACK) {
            float seconds = skill.aaa(timer);
            if (seconds > 0.0f && Float.isFinite(seconds)) animation.glh = seconds;
        }
    }

    private static boolean localSithra(SFActiveSkill skill) {
        return skill instanceof dhv && skill.aod() == SITHRAS && !skill.ioy() && !skill.ioi().isy().haa();
    }

    public static float reconcileSithraTimer(float original, SFActiveSkill skill, SFSkillTimer timer) {
        if (!timer.cdz() || timer.jag() != MELEE_TIMER_ATTACK || !localSithra(skill)
                || !(original > 0f) || !Float.isFinite(original)) return original;
        return sithraAttackSeconds(dhk.aad(skill, MELEE_TIMESTEP_ATTACK), original);
    }

    static float sithraAttackSeconds(float score, float original) {
         
        if (!(score > -5000f)) return original;
        for (int i = 0; i < SITHRA_STEP_CEILINGS.length; ++i) {
            if (score < SITHRA_STEP_CEILINGS[i]) return 1.1f * SITHRA_STEPS[i];
        }
        return original;
    }

    static boolean heldFor(boolean held, boolean blocked, int selected, int completed) {
        return held && !blocked && selected > 0 && selected == completed;
    }

    static boolean attempt(boolean idle, boolean cooling, BooleanSupplier press) {
        return idle && !cooling && press.getAsBoolean();
    }
}
