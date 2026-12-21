// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition$Shapes;

class rsc {
    static final /* synthetic */ int[] cqmx;

    static {
        cqmx = new int[SFTriggerVolumeDefinition$Shapes.values().length];
        try {
            rsc.cqmx[SFTriggerVolumeDefinition$Shapes.SPHERE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rsc.cqmx[SFTriggerVolumeDefinition$Shapes.CYLINDER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rsc.cqmx[SFTriggerVolumeDefinition$Shapes.BOX.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

