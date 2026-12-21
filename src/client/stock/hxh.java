// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowTutorial;

public class hxh
implements ndk {
    static final /* synthetic */ boolean aozo;
    final /* synthetic */ SFWindowTutorial aozp;

    public hxh(SFWindowTutorial sFWindowTutorial) {
        this.aozp = sFWindowTutorial;
    }

    @Override
    public void observeEvent() {
        if (!aozo && !this.aozp.Initialized) {
            throw new AssertionError();
        }
        this.aozp.mqu();
    }

    static {
        aozo = !SFWindowTutorial.class.desiredAssertionStatus();
    }
}

