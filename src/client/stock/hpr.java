// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpr
implements ndk {
    static final /* synthetic */ boolean anwq;
    final /* synthetic */ SFGuiDarkfall anwr;

    public hpr(SFGuiDarkfall sFGuiDarkfall) {
        this.anwr = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!anwq && !this.anwr.amkw) {
            throw new AssertionError();
        }
        if (!anwq && this.anwr.anwg == null) {
            throw new AssertionError();
        }
        this.anwr.anwg = null;
    }

    static {
        anwq = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

