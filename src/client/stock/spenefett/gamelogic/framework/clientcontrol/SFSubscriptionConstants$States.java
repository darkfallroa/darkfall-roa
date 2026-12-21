// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFSubscriptionConstants$States
extends Enum {
    public static final /* enum */ SFSubscriptionConstants$States IDLE = new SFSubscriptionConstants$States("IDLE", 0);
    public static final /* enum */ SFSubscriptionConstants$States AWAITING_ACK = new SFSubscriptionConstants$States("AWAITING_ACK", 1);
    public static final /* enum */ SFSubscriptionConstants$States AWAITING_ACK_WITH_UPDATES = new SFSubscriptionConstants$States("AWAITING_ACK_WITH_UPDATES", 2);
    public static final /* enum */ SFSubscriptionConstants$States AWAITING_REMOVAL = new SFSubscriptionConstants$States("AWAITING_REMOVAL", 3);
    public static final /* enum */ SFSubscriptionConstants$States AWAITING_REMOVAL_WITH_UPDATES = new SFSubscriptionConstants$States("AWAITING_REMOVAL_WITH_UPDATES", 4);
    public static final /* enum */ SFSubscriptionConstants$States CREATED = new SFSubscriptionConstants$States("CREATED", 5);
    private static final /* synthetic */ SFSubscriptionConstants$States[] ekf;

    public static SFSubscriptionConstants$States[] values() {
        return (SFSubscriptionConstants$States[])ekf.clone();
    }

    public static SFSubscriptionConstants$States valueOf(String string) {
        return Enum.valueOf(SFSubscriptionConstants$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSubscriptionConstants$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSubscriptionConstants$States[] bgl() {
        return new SFSubscriptionConstants$States[]{IDLE, AWAITING_ACK, AWAITING_ACK_WITH_UPDATES, AWAITING_REMOVAL, AWAITING_REMOVAL_WITH_UPDATES, CREATED};
    }

    static {
        ekf = SFSubscriptionConstants$States.bgl();
    }
}

