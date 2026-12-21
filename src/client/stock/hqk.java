// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqk
implements lmh {
    static final /* synthetic */ boolean anxw;
    final /* synthetic */ SFGuiDarkfall anxx;

    public hqk(SFGuiDarkfall sFGuiDarkfall) {
        this.anxx = sFGuiDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!anxw && !this.anxx.amkw) {
            throw new AssertionError();
        }
        if (!anxw && lml2 != lll.bdec) {
            throw new AssertionError();
        }
        if (bl) {
            this.anxx.mfz().mkx();
        }
    }

    static {
        anxw = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

