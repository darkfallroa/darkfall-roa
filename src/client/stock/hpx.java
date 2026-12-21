// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpx
implements lmh {
    static final /* synthetic */ boolean crjh;
    final /* synthetic */ SFGuiDarkfall anwz;

    public hpx(SFGuiDarkfall sFGuiDarkfall) {
        this.anwz = sFGuiDarkfall;
    }

    @Override
    public void aaa(lml lml2, boolean bl) {
        if (!crjh && !this.anwz.amkw) {
            throw new AssertionError();
        }
        if (!crjh && lml2 != lll.bdbt) {
            throw new AssertionError(lml2);
        }
        if (bl) {
            this.anwz.mgt();
        }
    }

    static {
        crjh = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

