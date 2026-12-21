import dfhost.services.GroundMobStability;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;


public final class DfMobMeleeBrake {
    private static final boolean ENABLED=Boolean.getBoolean("dfhost.ai.meleeRecoveryBrake");


    private static final Set<String> SWINGS=new HashSet<>(Arrays.asList(
        "s_natural attack primary","s_natural attack blunt","s_natural attack impact",
        "s_natural attack pierce","s_natural attack slash","s_natural bleeding",
        "s_natural poison","s_natural antitank","s_natural mageblast","s_natural stamina drain",
        "s_natural strength penalty","s_natural elemental whirlwind","s_natural whirlwind poison"));

    static boolean swingFinished(SFActiveSkill$SkillStates from,SFActiveSkill$SkillStates to,String skill) {
        return from==SFActiveSkill$SkillStates.PERFORMING
            && (to==SFActiveSkill$SkillStates.POST_ATTACK || to==SFActiveSkill$SkillStates.IDLE)
            && skill!=null && SWINGS.contains(skill.toLowerCase(Locale.ROOT));
    }

    public static void transition(loa skill,SFActiveSkill$SkillStates from,SFActiveSkill$SkillStates to) {
        if(!ENABLED || from!=SFActiveSkill$SkillStates.PERFORMING || skill.HM==null)return;
        drx owner=skill.HM.bWI();
        if(owner!=null && swingFinished(from,to,skill.cdz()))
            GroundMobStability.meleeFinished(owner.getGUID(),owner.br());
    }

    private DfMobMeleeBrake() {}
}
