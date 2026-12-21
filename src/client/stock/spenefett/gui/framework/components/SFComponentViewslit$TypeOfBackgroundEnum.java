// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentViewslit$TypeOfBackgroundEnum
extends Enum {
    public static final /* enum */ SFComponentViewslit$TypeOfBackgroundEnum None = new SFComponentViewslit$TypeOfBackgroundEnum("None", 0);
    public static final /* enum */ SFComponentViewslit$TypeOfBackgroundEnum Watermark = new SFComponentViewslit$TypeOfBackgroundEnum("Watermark", 1);
    public static final /* enum */ SFComponentViewslit$TypeOfBackgroundEnum NoMansLand = new SFComponentViewslit$TypeOfBackgroundEnum("NoMansLand", 2);
    private static final /* synthetic */ SFComponentViewslit$TypeOfBackgroundEnum[] bbcm;

    public static SFComponentViewslit$TypeOfBackgroundEnum[] values() {
        return (SFComponentViewslit$TypeOfBackgroundEnum[])bbcm.clone();
    }

    public static SFComponentViewslit$TypeOfBackgroundEnum valueOf(String string) {
        return Enum.valueOf(SFComponentViewslit$TypeOfBackgroundEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentViewslit$TypeOfBackgroundEnum() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentViewslit$TypeOfBackgroundEnum[] psc() {
        return new SFComponentViewslit$TypeOfBackgroundEnum[]{None, Watermark, NoMansLand};
    }

    static {
        bbcm = SFComponentViewslit$TypeOfBackgroundEnum.psc();
    }
}

