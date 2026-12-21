// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;

class yy {
    static final /* synthetic */ int[] kh;
    static final /* synthetic */ int[] Zl;

    static {
        Zl = new int[SFSkillConstants$TargetObjectTypes.values().length];
        try {
            yy.Zl[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            yy.Zl[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_EYE_POSITION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            yy.Zl[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        kh = new int[SFSkillConstants$SkillPartTypes.values().length];
        try {
            yy.kh[SFSkillConstants$SkillPartTypes.SKILLPART_PRE_ATTACK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            yy.kh[SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_SUCCEEDED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            yy.kh[SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_FAILED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            yy.kh[SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            yy.kh[SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

