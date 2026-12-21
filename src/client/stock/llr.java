// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class llr
implements lmh {
    static final /* synthetic */ boolean ckwb;

    public llr(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!ckwb && lml2 != lll.bdei) {
            throw new AssertionError();
        }
        if (bl) {
            aku.bgw().bgz();
        }
    }

    static {
        ckwb = !SFInputRouterForDarkfall.class.desiredAssertionStatus();
    }
}

