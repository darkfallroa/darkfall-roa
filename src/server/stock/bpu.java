// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;

class bpu {
    static final /* synthetic */ int[] cKI;
    static final /* synthetic */ int[] aFd;
    static final /* synthetic */ int[] bio;
    static final /* synthetic */ int[] kh;
    static final /* synthetic */ int[] cKJ;

    static {
        cKJ = new int[SFSkillConstants$OperationOnSkillPartExitTypes.values().length];
        try {
            bpu.cKJ[SFSkillConstants$OperationOnSkillPartExitTypes.STOP_PARTIAL_ANIMATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.cKJ[SFSkillConstants$OperationOnSkillPartExitTypes.STOP_PRIMARY_ANIMATION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        kh = new int[SFSkillConstants$SkillPartTypes.values().length];
        try {
            bpu.kh[SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.kh[SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.kh[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.kh[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.kh[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_NOT_FOUND.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bio = new int[SFSkillController$ControllerOperationTypes.values().length];
        try {
            bpu.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_IGNORE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aFd = new int[SFActiveSkill$SkillStates.values().length];
        try {
            bpu.aFd[SFActiveSkill$SkillStates.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.aFd[SFActiveSkill$SkillStates.CHARGING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.aFd[SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.aFd[SFActiveSkill$SkillStates.POST_ATTACK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.aFd[SFActiveSkill$SkillStates.PRE_ATTACK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.aFd[SFActiveSkill$SkillStates.PERFORMING.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.aFd[SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cKI = new int[SFSkillConstants$ReportTypes.values().length];
        try {
            bpu.cKI[SFSkillConstants$ReportTypes.REPORT_SKILL_FAILURE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpu.cKI[SFSkillConstants$ReportTypes.REPORT_SKILL_FAILURE_AND_SUCCESS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

