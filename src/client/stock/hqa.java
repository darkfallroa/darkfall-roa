// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqa
implements lmh {
    static final /* synthetic */ boolean anxe;
    final /* synthetic */ SFGuiDarkfall anxf;

    public hqa(SFGuiDarkfall sFGuiDarkfall) {
        this.anxf = sFGuiDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!anxe && !this.anxf.amkw) {
            throw new AssertionError();
        }
        if (!anxe && lml2 != lll.bdea) {
            throw new AssertionError();
        }
        if (bl) {
            this.anxf.mfz().mkv();
        }
    }

    static {
        anxe = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

