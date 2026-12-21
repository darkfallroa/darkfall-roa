// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowHotbar;

public class hvp
implements lmh {
    static final /* synthetic */ boolean csfu;
    final /* synthetic */ SFWindowHotbar aouo;

    public hvp(SFWindowHotbar sFWindowHotbar) {
        this.aouo = sFWindowHotbar;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!csfu && lml2 != lll.bddw) {
            throw new AssertionError();
        }
        if (bl) {
            this.aouo.mpx();
        }
    }

    static {
        csfu = !SFWindowHotbar.class.desiredAssertionStatus();
    }
}

