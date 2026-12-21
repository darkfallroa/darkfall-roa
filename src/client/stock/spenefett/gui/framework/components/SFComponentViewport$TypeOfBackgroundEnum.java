// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentViewport$TypeOfBackgroundEnum
extends Enum {
    public static final /* enum */ SFComponentViewport$TypeOfBackgroundEnum None = new SFComponentViewport$TypeOfBackgroundEnum("None", 0);
    public static final /* enum */ SFComponentViewport$TypeOfBackgroundEnum Watermark = new SFComponentViewport$TypeOfBackgroundEnum("Watermark", 1);
    public static final /* enum */ SFComponentViewport$TypeOfBackgroundEnum NoMansLand = new SFComponentViewport$TypeOfBackgroundEnum("NoMansLand", 2);
    private static final /* synthetic */ SFComponentViewport$TypeOfBackgroundEnum[] bbbp;

    public static SFComponentViewport$TypeOfBackgroundEnum[] values() {
        return (SFComponentViewport$TypeOfBackgroundEnum[])bbbp.clone();
    }

    public static SFComponentViewport$TypeOfBackgroundEnum valueOf(String string) {
        return Enum.valueOf(SFComponentViewport$TypeOfBackgroundEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentViewport$TypeOfBackgroundEnum() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentViewport$TypeOfBackgroundEnum[] psa() {
        return new SFComponentViewport$TypeOfBackgroundEnum[]{None, Watermark, NoMansLand};
    }

    static {
        bbbp = SFComponentViewport$TypeOfBackgroundEnum.psa();
    }
}

