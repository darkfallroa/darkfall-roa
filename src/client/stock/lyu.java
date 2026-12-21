// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$AnimationInfoTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$VisibilityTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$SkillControllerTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer$SkillTimerTypes;

class lyu {
    static final /* synthetic */ int[] biqc;
    static final /* synthetic */ int[] biqd;
    static final /* synthetic */ int[] biqe;
    static final /* synthetic */ int[] biqf;
    static final /* synthetic */ int[] biqg;
    static final /* synthetic */ int[] biqh;
    static final /* synthetic */ int[] biqi;

    static {
        biqi = new int[SFSkillConstants$PerformingObjectTypes.values().length];
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_GET_UNSTUCK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_CHECKING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_XPGAIN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_PROGRESSBAR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_RESTING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_TELEPORTATION.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqi[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_TIMED.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        biqh = new int[SFSkillConstants$SkillPartTypes.values().length];
        try {
            lyu.biqh[SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqh[SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqh[SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqh[SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        biqg = new int[SFSkillTimer$SkillTimerTypes.values().length];
        try {
            lyu.biqg[SFSkillTimer$SkillTimerTypes.SKILLTIMER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqg[SFSkillTimer$SkillTimerTypes.SKILLTIMER_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqg[SFSkillTimer$SkillTimerTypes.SKILLTIMER_MULTI_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqg[SFSkillTimer$SkillTimerTypes.SKILLTIMER_RESTART_BLOCKING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        biqf = new int[SFSkillController$ControllerOperationTypes.values().length];
        try {
            lyu.biqf[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqf[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqf[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_IGNORE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqf[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        biqe = new int[SFSkillController$SkillControllerTypes.values().length];
        try {
            lyu.biqe[SFSkillController$SkillControllerTypes.SKILLCONTROLLER_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqe[SFSkillController$SkillControllerTypes.SKILLCONTROLLER_SIMPLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        biqd = new int[SFSkillConstants$VisibilityTypes.values().length];
        try {
            lyu.biqd[SFSkillConstants$VisibilityTypes.VISIBILITY_PUBLIC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqd[SFSkillConstants$VisibilityTypes.VISIBILITY_CLAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqd[SFSkillConstants$VisibilityTypes.VISIBILITY_PARTY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqd[SFSkillConstants$VisibilityTypes.VISIBILITY_PRIVATE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        biqc = new int[SFSkillConstants$AnimationInfoTypes.values().length];
        try {
            lyu.biqc[SFSkillConstants$AnimationInfoTypes.ANIMATIONINFO_DYNAMIC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyu.biqc[SFSkillConstants$AnimationInfoTypes.ANIMATIONINFO_SIMPLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

