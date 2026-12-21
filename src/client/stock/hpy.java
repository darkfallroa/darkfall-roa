// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpy
implements lmh {
    static final /* synthetic */ boolean anxa;
    final /* synthetic */ SFGuiDarkfall anxb;

    public hpy(SFGuiDarkfall sFGuiDarkfall) {
        this.anxb = sFGuiDarkfall;
    }

    @Override
    public void aaa(lml lml2, boolean bl) {
        if (!anxa && !this.anxb.amkw) {
            throw new AssertionError();
        }
        if (!anxa && lml2 != lll.bdbu) {
            throw new AssertionError(lml2);
        }
        if (bl) {
            this.anxb.mgu();
        }
    }

    static {
        anxa = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

