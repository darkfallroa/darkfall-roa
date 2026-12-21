// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.event;

public final class SFGUIEventType
extends Enum {
    public static final /* enum */ SFGUIEventType EVENT_BOUNDSRECT_CHANGED = new SFGUIEventType("EVENT_BOUNDSRECT_CHANGED", 0);
    public static final /* enum */ SFGUIEventType EVENT_CLIENTSIZE_CHANGED = new SFGUIEventType("EVENT_CLIENTSIZE_CHANGED", 1);
    public static final /* enum */ SFGUIEventType EVENT_VISIBLE_CHANGED = new SFGUIEventType("EVENT_VISIBLE_CHANGED", 2);
    public static final /* enum */ SFGUIEventType EVENT_MOUSE_MOVE = new SFGUIEventType("EVENT_MOUSE_MOVE", 3);
    public static final /* enum */ SFGUIEventType EVENT_TEXTURE_LOADED = new SFGUIEventType("EVENT_TEXTURE_LOADED", 4);
    private static final /* synthetic */ SFGUIEventType[] bcku;

    public static SFGUIEventType[] values() {
        return (SFGUIEventType[])bcku.clone();
    }

    public static SFGUIEventType valueOf(String string) {
        return Enum.valueOf(SFGUIEventType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUIEventType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGUIEventType[] qdz() {
        return new SFGUIEventType[]{EVENT_BOUNDSRECT_CHANGED, EVENT_CLIENTSIZE_CHANGED, EVENT_VISIBLE_CHANGED, EVENT_MOUSE_MOVE, EVENT_TEXTURE_LOADED};
    }

    static {
        bcku = SFGUIEventType.qdz();
    }
}

