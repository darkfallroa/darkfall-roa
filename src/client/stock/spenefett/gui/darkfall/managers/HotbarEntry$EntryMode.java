// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class HotbarEntry$EntryMode
extends Enum
implements ndw {
    public static final /* enum */ HotbarEntry$EntryMode NORMAL = new HotbarEntry$EntryMode("NORMAL", 0);
    public static final /* enum */ HotbarEntry$EntryMode CYCLING = new HotbarEntry$EntryMode("CYCLING", 1);
    public static final /* enum */ HotbarEntry$EntryMode HANDER_SHIELD = new HotbarEntry$EntryMode("HANDER_SHIELD", 2);
    private static final /* synthetic */ HotbarEntry$EntryMode[] auiq;

    public static HotbarEntry$EntryMode[] values() {
        return (HotbarEntry$EntryMode[])auiq.clone();
    }

    public static HotbarEntry$EntryMode valueOf(String string) {
        return Enum.valueOf(HotbarEntry$EntryMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HotbarEntry$EntryMode() {
        void var2_-1;
        void var1_-1;
    }

    @Override
    public String utterDisplayName() {
        return "";
    }

    @Override
    public Class getEnumClass() {
        return HotbarEntry$EntryMode.class;
    }

    private static /* synthetic */ HotbarEntry$EntryMode[] nzt() {
        return new HotbarEntry$EntryMode[]{NORMAL, CYCLING, HANDER_SHIELD};
    }

    static {
        auiq = HotbarEntry$EntryMode.nzt();
    }
}

