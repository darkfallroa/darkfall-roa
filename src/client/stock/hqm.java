// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqm
implements lmh {
    static final /* synthetic */ boolean anya;
    final /* synthetic */ SFGuiDarkfall anyb;

    public hqm(SFGuiDarkfall sFGuiDarkfall) {
        this.anyb = sFGuiDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!anya && !this.anyb.amkw) {
            throw new AssertionError();
        }
        if (!anya && lml2 != lll.bdee) {
            throw new AssertionError();
        }
        if (bl) {
            if (!this.anyb.aidy) {
                this.anyb.aal(true, true);
            }
            this.anyb.ansx.mfn();
        }
    }

    static {
        anya = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

