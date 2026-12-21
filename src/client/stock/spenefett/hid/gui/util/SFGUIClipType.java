// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.util;

public final class SFGUIClipType
extends Enum {
    public static final /* enum */ SFGUIClipType CLIP_NONE = new SFGUIClipType("CLIP_NONE", 0);
    public static final /* enum */ SFGUIClipType CLIP_PARENT_CLIENT = new SFGUIClipType("CLIP_PARENT_CLIENT", 1);
    public static final /* enum */ SFGUIClipType CLIP_PARENT_ALL = new SFGUIClipType("CLIP_PARENT_ALL", 2);
    private static final /* synthetic */ SFGUIClipType[] bclp;

    public static SFGUIClipType[] values() {
        return (SFGUIClipType[])bclp.clone();
    }

    public static SFGUIClipType valueOf(String string) {
        return Enum.valueOf(SFGUIClipType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUIClipType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGUIClipType[] qek() {
        return new SFGUIClipType[]{CLIP_NONE, CLIP_PARENT_CLIENT, CLIP_PARENT_ALL};
    }

    static {
        bclp = SFGUIClipType.qek();
    }
}

