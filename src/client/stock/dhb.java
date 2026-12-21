// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;

public class dhb {
    public static final /* synthetic */ int[] vuu;
    public static final /* synthetic */ int[] vuv;
    public static final /* synthetic */ int[] vuw;
    public static final /* synthetic */ int[] vux;

    static {
        vux = new int[SFSkillConstants$OperationOnSkillPartExitTypes.values().length];
        try {
            dhb.vux[SFSkillConstants$OperationOnSkillPartExitTypes.STOP_PARTIAL_ANIMATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vux[SFSkillConstants$OperationOnSkillPartExitTypes.STOP_PRIMARY_ANIMATION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        vuw = new int[SFSkillConstants$SkillPartTypes.values().length];
        try {
            dhb.vuw[SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuw[SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuw[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuw[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuw[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_NOT_FOUND.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        vuv = new int[SFSkillController$ControllerOperationTypes.values().length];
        try {
            dhb.vuv[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuv[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuv[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_IGNORE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuv[SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        vuu = new int[SFSkillConstants$ReportTypes.values().length];
        try {
            dhb.vuu[SFSkillConstants$ReportTypes.REPORT_SKILL_FAILURE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhb.vuu[SFSkillConstants$ReportTypes.REPORT_SKILL_FAILURE_AND_SUCCESS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

