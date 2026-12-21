// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqn
implements lmh {
    static final /* synthetic */ boolean cgyv;
    final /* synthetic */ SFGuiDarkfall anyc;

    public hqn(SFGuiDarkfall sFGuiDarkfall) {
        this.anyc = sFGuiDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!cgyv && !this.anyc.amkw) {
            throw new AssertionError();
        }
        if (!cgyv && lml2 != lll.bdef) {
            throw new AssertionError();
        }
        if (bl) {
            if (!this.anyc.aidy) {
                this.anyc.aal(true, true);
            }
            this.anyc.ansy.mfn();
        }
    }

    static {
        cgyv = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

