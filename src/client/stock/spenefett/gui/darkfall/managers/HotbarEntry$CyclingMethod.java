// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class HotbarEntry$CyclingMethod
extends Enum
implements ndw {
    public static final /* enum */ HotbarEntry$CyclingMethod Cycle = new HotbarEntry$CyclingMethod("Cycle", 0, nfb.brwj);
    public static final /* enum */ HotbarEntry$CyclingMethod FirstAvailable = new HotbarEntry$CyclingMethod("FirstAvailable", 1, nfb.brwk);
    private nlg tud;
    private static final /* synthetic */ HotbarEntry$CyclingMethod[] auip;

    public static HotbarEntry$CyclingMethod[] values() {
        return (HotbarEntry$CyclingMethod[])auip.clone();
    }

    public static HotbarEntry$CyclingMethod valueOf(String string) {
        return Enum.valueOf(HotbarEntry$CyclingMethod.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HotbarEntry$CyclingMethod() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.tud = var3_1;
    }

    @Override
    public String utterDisplayName() {
        return this.tud.fjh();
    }

    @Override
    public Class getEnumClass() {
        return HotbarEntry$CyclingMethod.class;
    }

    private static /* synthetic */ HotbarEntry$CyclingMethod[] nzs() {
        return new HotbarEntry$CyclingMethod[]{Cycle, FirstAvailable};
    }

    static {
        auip = HotbarEntry$CyclingMethod.nzs();
    }
}

