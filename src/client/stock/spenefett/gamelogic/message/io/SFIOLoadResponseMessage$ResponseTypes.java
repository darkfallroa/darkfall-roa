// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.io;

public final class SFIOLoadResponseMessage$ResponseTypes
extends Enum {
    public static final /* enum */ SFIOLoadResponseMessage$ResponseTypes LOAD_OK = new SFIOLoadResponseMessage$ResponseTypes("LOAD_OK", 0);
    public static final /* enum */ SFIOLoadResponseMessage$ResponseTypes LOAD_FAILED = new SFIOLoadResponseMessage$ResponseTypes("LOAD_FAILED", 1);
    private static final /* synthetic */ SFIOLoadResponseMessage$ResponseTypes[] aimw;

    public static SFIOLoadResponseMessage$ResponseTypes[] values() {
        return (SFIOLoadResponseMessage$ResponseTypes[])aimw.clone();
    }

    public static SFIOLoadResponseMessage$ResponseTypes valueOf(String string) {
        return Enum.valueOf(SFIOLoadResponseMessage$ResponseTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFIOLoadResponseMessage$ResponseTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFIOLoadResponseMessage$ResponseTypes[] lfb() {
        return new SFIOLoadResponseMessage$ResponseTypes[]{LOAD_OK, LOAD_FAILED};
    }

    static {
        aimw = SFIOLoadResponseMessage$ResponseTypes.lfb();
    }
}

