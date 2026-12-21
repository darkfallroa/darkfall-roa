// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpw
implements lmh {
    static final /* synthetic */ boolean crjg;
    final /* synthetic */ SFGuiDarkfall anwx;

    public hpw(SFGuiDarkfall sFGuiDarkfall) {
        this.anwx = sFGuiDarkfall;
    }

    @Override
    public void aaa(lml lml2, boolean bl) {
        if (!crjg && !this.anwx.amkw) {
            throw new AssertionError();
        }
        if (!crjg && lml2 != lll.bdbv) {
            throw new AssertionError(lml2);
        }
        if (bl) {
            this.anwx.pam();
            this.anwx.mgp();
            this.anwx.aaa(this.anwx.annr.anje);
        }
    }

    static {
        crjg = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

