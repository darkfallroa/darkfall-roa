// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;

class dja {
    static final /* synthetic */ int[] xdm;
    static final /* synthetic */ int[] xdn;

    static {
        xdn = new int[SFPhysicalObject$Aspects.values().length];
        try {
            dja.xdn[SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dja.xdn[SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        xdm = new int[SFSkillConstants$TargetObjectTypes.values().length];
        try {
            dja.xdm[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_EYE_POSITION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dja.xdm[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dja.xdm[SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MOUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

