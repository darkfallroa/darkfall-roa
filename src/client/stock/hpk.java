// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiController;

public class hpk
implements ndk {
    static final /* synthetic */ boolean anmz;
    final /* synthetic */ SFGuiController anna;

    public hpk(SFGuiController sFGuiController) {
        this.anna = sFGuiController;
    }

    @Override
    public final void observeEvent() {
        if (!anmz && !this.anna.amkw) {
            throw new AssertionError();
        }
        this.anna.anmw = true;
        this.anna.mfv();
    }

    static {
        anmz = !SFGuiController.class.desiredAssertionStatus();
    }
}

