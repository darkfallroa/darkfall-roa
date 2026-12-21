// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;

class fv {
    static final /* synthetic */ int[] kh;

    static {
        kh = new int[SFSkillConstants$SkillPartTypes.values().length];
        try {
            fv.kh[SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fv.kh[SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fv.kh[SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fv.kh[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fv.kh[SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

