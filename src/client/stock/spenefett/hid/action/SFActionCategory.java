// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.action;

public final class SFActionCategory
extends Enum {
    public static final /* enum */ SFActionCategory CATEGORY_GUI = new SFActionCategory("CATEGORY_GUI", 0);
    public static final /* enum */ SFActionCategory CATEGORY_GAME = new SFActionCategory("CATEGORY_GAME", 1);
    private static final /* synthetic */ SFActionCategory[] bcfb;

    public static SFActionCategory[] values() {
        return (SFActionCategory[])bcfb.clone();
    }

    public static SFActionCategory valueOf(String string) {
        return Enum.valueOf(SFActionCategory.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFActionCategory() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFActionCategory[] pzr() {
        return new SFActionCategory[]{CATEGORY_GUI, CATEGORY_GAME};
    }

    static {
        bcfb = SFActionCategory.pzr();
    }
}

