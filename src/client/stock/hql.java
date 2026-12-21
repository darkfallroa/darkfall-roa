// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hql
implements lmh {
    static final /* synthetic */ boolean anxy;
    final /* synthetic */ SFGuiDarkfall anxz;

    public hql(SFGuiDarkfall sFGuiDarkfall) {
        this.anxz = sFGuiDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!anxy && !this.anxz.amkw) {
            throw new AssertionError();
        }
        if (!anxy && lml2 != lll.bded) {
            throw new AssertionError();
        }
        if (!anxy && !nfe.bpc(bl)) {
            throw new AssertionError();
        }
    }

    static {
        anxy = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

