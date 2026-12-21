// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;

class cst {
    static final /* synthetic */ int[] rdl;

    static {
        rdl = new int[SFPhysicalObject$Aspects.values().length];
        try {
            cst.rdl[SFPhysicalObject$Aspects.ASPECT_CREATURE_STATS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cst.rdl[SFPhysicalObject$Aspects.ASPECT_OBJECT_STATE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cst.rdl[SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cst.rdl[SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

