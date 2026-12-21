// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hps
implements ndk {
    static final /* synthetic */ boolean anws;
    final /* synthetic */ SFGuiDarkfall anwt;

    public hps(SFGuiDarkfall sFGuiDarkfall) {
        this.anwt = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!anws && !this.anwt.amkw) {
            throw new AssertionError();
        }
        this.anwt.osv();
    }

    static {
        anws = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

