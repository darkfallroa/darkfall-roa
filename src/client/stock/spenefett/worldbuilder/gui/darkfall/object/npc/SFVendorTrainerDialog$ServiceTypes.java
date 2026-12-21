// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall.object.npc;

public final class SFVendorTrainerDialog$ServiceTypes
extends Enum {
    public static final /* enum */ SFVendorTrainerDialog$ServiceTypes TRAINING = new SFVendorTrainerDialog$ServiceTypes("TRAINING", 0);
    public static final /* enum */ SFVendorTrainerDialog$ServiceTypes REPAIR = new SFVendorTrainerDialog$ServiceTypes("REPAIR", 1);
    private static final /* synthetic */ SFVendorTrainerDialog$ServiceTypes[] caod;

    public static SFVendorTrainerDialog$ServiceTypes[] values() {
        return (SFVendorTrainerDialog$ServiceTypes[])caod.clone();
    }

    public static SFVendorTrainerDialog$ServiceTypes valueOf(String string) {
        return Enum.valueOf(SFVendorTrainerDialog$ServiceTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFVendorTrainerDialog$ServiceTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFVendorTrainerDialog$ServiceTypes[] uae() {
        return new SFVendorTrainerDialog$ServiceTypes[]{TRAINING, REPAIR};
    }

    static {
        caod = SFVendorTrainerDialog$ServiceTypes.uae();
    }
}

