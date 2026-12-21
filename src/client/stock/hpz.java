// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpz
implements lmh {
    static final /* synthetic */ boolean anxc;
    final /* synthetic */ SFGuiDarkfall anxd;

    public hpz(SFGuiDarkfall sFGuiDarkfall) {
        this.anxd = sFGuiDarkfall;
    }

    @Override
    public void aaa(lml lml2, boolean bl) {
        if (!anxc && !this.anxd.amkw) {
            throw new AssertionError();
        }
        if (!anxc && lml2 != lll.bdbs) {
            throw new AssertionError(lml2);
        }
        if (bl) {
            this.anxd.anwd = !this.anxd.anwd;
            this.anxd.axln.bew(this.anxd.anwd);
        }
    }

    static {
        anxc = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

