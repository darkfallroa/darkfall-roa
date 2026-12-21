// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

final class SFWindowTutorial$Steps
extends Enum {
    public static final /* enum */ SFWindowTutorial$Steps MOVEMENT = new SFWindowTutorial$Steps("MOVEMENT", 0, new nkh(440, 620, "gui/tutorial/tut_move.dds"));
    public static final /* enum */ SFWindowTutorial$Steps SPRINT = new SFWindowTutorial$Steps("SPRINT", 1, new nkh(440, 620, "gui/tutorial/tut_sprint.dds"));
    public static final /* enum */ SFWindowTutorial$Steps CROUCH = new SFWindowTutorial$Steps("CROUCH", 2, new nkh(440, 620, "gui/tutorial/tut_crouch.dds"));
    public static final /* enum */ SFWindowTutorial$Steps JUMP = new SFWindowTutorial$Steps("JUMP", 3, new nkh(440, 620, "gui/tutorial/tut_jump.dds"));
    public static final /* enum */ SFWindowTutorial$Steps GUITOGGLE = new SFWindowTutorial$Steps("GUITOGGLE", 4, new nkh(440, 620, "gui/tutorial/tut_gui_toggle.dds"));
    public static final /* enum */ SFWindowTutorial$Steps ENTER_ACTION = new SFWindowTutorial$Steps("ENTER_ACTION", 5, new nkh(440, 620, "gui/tutorial/tut_enter_action_mode.dds"));
    public static final /* enum */ SFWindowTutorial$Steps INTERACTION = new SFWindowTutorial$Steps("INTERACTION", 6, new nkh(440, 620, "gui/tutorial/tut_interaction.dds"));
    public static final /* enum */ SFWindowTutorial$Steps COMPLETED = new SFWindowTutorial$Steps("COMPLETED", 7, new nkh(440, 620, "gui/tutorial/tut_completed.dds"));
    private static SFWindowTutorial$Steps[] aozq;
    public nkh Texture;
    private static final /* synthetic */ SFWindowTutorial$Steps[] aozr;

    public static SFWindowTutorial$Steps[] values() {
        return (SFWindowTutorial$Steps[])aozr.clone();
    }

    public static SFWindowTutorial$Steps valueOf(String string) {
        return Enum.valueOf(SFWindowTutorial$Steps.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWindowTutorial$Steps() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.Texture = var3_1;
    }

    public SFWindowTutorial$Steps next() {
        return aozq[(this.ordinal() + 1) % aozq.length];
    }

    public SFWindowTutorial$Steps previous() {
        if (this.ordinal() == 0) {
            return aozq[0];
        }
        return aozq[(this.ordinal() - 1) % aozq.length];
    }

    private static /* synthetic */ SFWindowTutorial$Steps[] mqw() {
        return new SFWindowTutorial$Steps[]{MOVEMENT, SPRINT, CROUCH, JUMP, GUITOGGLE, ENTER_ACTION, INTERACTION, COMPLETED};
    }

    static {
        aozr = SFWindowTutorial$Steps.mqw();
        aozq = SFWindowTutorial$Steps.values();
    }
}

