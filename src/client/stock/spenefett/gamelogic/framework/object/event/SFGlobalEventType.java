// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.event;

public final class SFGlobalEventType
extends Enum {
    public static final /* enum */ SFGlobalEventType SFX_FIREWORKS = new SFGlobalEventType("SFX_FIREWORKS", 0);
    private static final /* synthetic */ SFGlobalEventType[] muf;

    public static SFGlobalEventType[] values() {
        return (SFGlobalEventType[])muf.clone();
    }

    public static SFGlobalEventType valueOf(String string) {
        return Enum.valueOf(SFGlobalEventType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGlobalEventType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGlobalEventType[] eye() {
        return new SFGlobalEventType[]{SFX_FIREWORKS};
    }

    static {
        muf = SFGlobalEventType.eye();
    }
}

