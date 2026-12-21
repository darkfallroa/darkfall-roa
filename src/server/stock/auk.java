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

class auk {
    static final /* synthetic */ int[] bil;
    static final /* synthetic */ int[] bim;
    static final /* synthetic */ int[] bin;
    static final /* synthetic */ int[] bio;
    static final /* synthetic */ int[] bip;
    static final /* synthetic */ int[] kh;
    static final /* synthetic */ int[] biq;

    static {
        biq = new int[SFSkillConstants$PerformingObjectTypes.values().length];
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_GET_UNSTUCK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_CHECKING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_XPGAIN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_PROGRESSBAR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_RESTING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_TELEPORTATION.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.biq[SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_TIMED.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        kh = new int[SFSkillConstants$SkillPartTypes.values().length];
        try {
            auk.kh[SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.kh[SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.kh[SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.kh[SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bip = new int[SFSkillTimer$SkillTimerTypes.values().length];
        try {
            auk.bip[SFSkillTimer$SkillTimerTypes.SKILLTIMER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bip[SFSkillTimer$SkillTimerTypes.SKILLTIMER_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bip[SFSkillTimer$SkillTimerTypes.SKILLTIMER_MULTI_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bip[SFSkillTimer$SkillTimerTypes.SKILLTIMER_RESTART_BLOCKING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bio = new int[SFSkillController$ControllerOperationTypes.values().length];
        try {
            auk.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_IGNORE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bio[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bin = new int[SFSkillController$SkillControllerTypes.values().length];
        try {
            auk.bin[SFSkillController$SkillControllerTypes.SKILLCONTROLLER_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bin[SFSkillController$SkillControllerTypes.SKILLCONTROLLER_SIMPLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bim = new int[SFSkillConstants$VisibilityTypes.values().length];
        try {
            auk.bim[SFSkillConstants$VisibilityTypes.VISIBILITY_PUBLIC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bim[SFSkillConstants$VisibilityTypes.VISIBILITY_CLAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bim[SFSkillConstants$VisibilityTypes.VISIBILITY_PARTY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bim[SFSkillConstants$VisibilityTypes.VISIBILITY_PRIVATE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bil = new int[SFSkillConstants$AnimationInfoTypes.values().length];
        try {
            auk.bil[SFSkillConstants$AnimationInfoTypes.ANIMATIONINFO_DYNAMIC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            auk.bil[SFSkillConstants$AnimationInfoTypes.ANIMATIONINFO_SIMPLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

