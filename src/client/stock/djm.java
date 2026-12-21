// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;

class djm {
    static final /* synthetic */ int[] xfc;
    static final /* synthetic */ int[] xfd;

    static {
        xfd = new int[SFSkillConstants$TargetObjectTypes.values().length];
        try {
            djm.xfd[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djm.xfd[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_EYE_POSITION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djm.xfd[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        xfc = new int[SFSkillConstants$SkillPartTypes.values().length];
        try {
            djm.xfc[SFSkillConstants$SkillPartTypes.SKILLPART_PRE_ATTACK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djm.xfc[SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_SUCCEEDED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djm.xfc[SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_FAILED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djm.xfc[SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djm.xfc[SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

