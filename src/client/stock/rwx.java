// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowTutorial;

public class rwx
implements ndk {
    static final /* synthetic */ boolean cssl;
    final /* synthetic */ SFWindowTutorial cssm;

    public rwx(SFWindowTutorial sFWindowTutorial) {
        this.cssm = sFWindowTutorial;
    }

    @Override
    public final void observeEvent() {
        if (!cssl && !this.cssm.Initialized) {
            throw new AssertionError();
        }
        this.cssm.mqt();
    }

    static {
        cssl = !SFWindowTutorial.class.desiredAssertionStatus();
    }
}

