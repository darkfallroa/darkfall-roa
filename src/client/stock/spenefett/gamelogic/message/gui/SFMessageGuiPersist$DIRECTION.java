// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.gui;

public final class SFMessageGuiPersist$DIRECTION
extends Enum {
    public static final /* enum */ SFMessageGuiPersist$DIRECTION SAVE = new SFMessageGuiPersist$DIRECTION("SAVE", 0);
    public static final /* enum */ SFMessageGuiPersist$DIRECTION LOAD = new SFMessageGuiPersist$DIRECTION("LOAD", 1);
    private static final /* synthetic */ SFMessageGuiPersist$DIRECTION[] ahyj;

    public static SFMessageGuiPersist$DIRECTION[] values() {
        return (SFMessageGuiPersist$DIRECTION[])ahyj.clone();
    }

    public static SFMessageGuiPersist$DIRECTION valueOf(String string) {
        return Enum.valueOf(SFMessageGuiPersist$DIRECTION.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMessageGuiPersist$DIRECTION() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMessageGuiPersist$DIRECTION[] lcv() {
        return new SFMessageGuiPersist$DIRECTION[]{SAVE, LOAD};
    }

    static {
        ahyj = SFMessageGuiPersist$DIRECTION.lcv();
    }
}

