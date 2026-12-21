// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqj
implements lmh {
    static final /* synthetic */ boolean anxu;
    final /* synthetic */ SFGuiDarkfall anxv;

    public hqj(SFGuiDarkfall sFGuiDarkfall) {
        this.anxv = sFGuiDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!anxu && !this.anxv.amkw) {
            throw new AssertionError();
        }
        if (!anxu && lml2 != lll.bdeb) {
            throw new AssertionError();
        }
        if (bl) {
            this.anxv.mfz().mkw();
        }
    }

    static {
        anxu = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

