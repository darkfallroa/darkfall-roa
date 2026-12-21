// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;

class ktq {
    static final /* synthetic */ int[] Zl;
    static final /* synthetic */ int[] icJ;

    static {
        icJ = new int[SFPhysicalObject$Aspects.values().length];
        try {
            ktq.icJ[SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktq.icJ[SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        Zl = new int[SFSkillConstants$TargetObjectTypes.values().length];
        try {
            ktq.Zl[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_EYE_POSITION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktq.Zl[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktq.Zl[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MOUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

