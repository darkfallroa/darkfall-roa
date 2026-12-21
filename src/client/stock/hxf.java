// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowTutorial;

public class hxf
implements ndk {
    static final /* synthetic */ boolean cssk;
    final /* synthetic */ SFWindowTutorial aozl;

    public hxf(SFWindowTutorial sFWindowTutorial) {
        this.aozl = sFWindowTutorial;
    }

    @Override
    public final void observeEvent() {
        if (!cssk && !this.aozl.Initialized) {
            throw new AssertionError();
        }
        this.aozl.aoys = this.aozl.axfv.aaa("Are you sure you want to leave?\nYou can open the tutorial again from the options menu.", null, new kuw[]{SFWindowTutorial.aoyp, SFWindowTutorial.aoyq}, null, SFWindowTutorial.aoyp, SFWindowTutorial.aoyq, this.aozl.aozb);
    }

    static {
        cssk = !SFWindowTutorial.class.desiredAssertionStatus();
    }
}

