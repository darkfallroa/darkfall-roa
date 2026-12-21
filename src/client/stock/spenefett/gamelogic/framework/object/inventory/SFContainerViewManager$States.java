// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

final class SFContainerViewManager$States
extends Enum {
    public static final /* enum */ SFContainerViewManager$States IDLE = new SFContainerViewManager$States("IDLE", 0);
    public static final /* enum */ SFContainerViewManager$States SESSION_ACTIVE = new SFContainerViewManager$States("SESSION_ACTIVE", 1);
    public static final /* enum */ SFContainerViewManager$States SESSION_INACTIVE = new SFContainerViewManager$States("SESSION_INACTIVE", 2);
    private static final /* synthetic */ SFContainerViewManager$States[] ogz;

    public static SFContainerViewManager$States[] values() {
        return (SFContainerViewManager$States[])ogz.clone();
    }

    public static SFContainerViewManager$States valueOf(String string) {
        return Enum.valueOf(SFContainerViewManager$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFContainerViewManager$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFContainerViewManager$States[] flm() {
        return new SFContainerViewManager$States[]{IDLE, SESSION_ACTIVE, SESSION_INACTIVE};
    }

    static {
        ogz = SFContainerViewManager$States.flm();
    }
}

