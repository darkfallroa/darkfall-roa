// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

public final class SFItemInteractionDispatcher$InteractionEvent
extends Enum {
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent MOUSE_MOVED = new SFItemInteractionDispatcher$InteractionEvent("MOUSE_MOVED", 0);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent LEFT_CLICK_PRESSED = new SFItemInteractionDispatcher$InteractionEvent("LEFT_CLICK_PRESSED", 1);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent LEFT_CLICK_RELEASED = new SFItemInteractionDispatcher$InteractionEvent("LEFT_CLICK_RELEASED", 2);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent RIGHT_CLICK_PRESSED = new SFItemInteractionDispatcher$InteractionEvent("RIGHT_CLICK_PRESSED", 3);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent RIGHT_CLICK_RELEASED = new SFItemInteractionDispatcher$InteractionEvent("RIGHT_CLICK_RELEASED", 4);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent MIDDLE_CLICK_PRESSED = new SFItemInteractionDispatcher$InteractionEvent("MIDDLE_CLICK_PRESSED", 5);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent MIDDLE_CLICK_RELEASED = new SFItemInteractionDispatcher$InteractionEvent("MIDDLE_CLICK_RELEASED", 6);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent KEY_PRESSED = new SFItemInteractionDispatcher$InteractionEvent("KEY_PRESSED", 7);
    public static final /* enum */ SFItemInteractionDispatcher$InteractionEvent KEY_RELEASED = new SFItemInteractionDispatcher$InteractionEvent("KEY_RELEASED", 8);
    private static final /* synthetic */ SFItemInteractionDispatcher$InteractionEvent[] axmu;

    public static SFItemInteractionDispatcher$InteractionEvent[] values() {
        return (SFItemInteractionDispatcher$InteractionEvent[])axmu.clone();
    }

    public static SFItemInteractionDispatcher$InteractionEvent valueOf(String string) {
        return Enum.valueOf(SFItemInteractionDispatcher$InteractionEvent.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFItemInteractionDispatcher$InteractionEvent() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFItemInteractionDispatcher$InteractionEvent[] pbd() {
        return new SFItemInteractionDispatcher$InteractionEvent[]{MOUSE_MOVED, LEFT_CLICK_PRESSED, LEFT_CLICK_RELEASED, RIGHT_CLICK_PRESSED, RIGHT_CLICK_RELEASED, MIDDLE_CLICK_PRESSED, MIDDLE_CLICK_RELEASED, KEY_PRESSED, KEY_RELEASED};
    }

    static {
        axmu = SFItemInteractionDispatcher$InteractionEvent.pbd();
    }
}

