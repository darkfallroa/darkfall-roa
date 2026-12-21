// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

class ait {
    static final /* synthetic */ int[] YB;

    static {
        YB = new int[SFVendorTrainerDialog$ServiceTypes.values().length];
        try {
            ait.YB[SFVendorTrainerDialog$ServiceTypes.TRAINING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ait.YB[SFVendorTrainerDialog$ServiceTypes.REPAIR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

