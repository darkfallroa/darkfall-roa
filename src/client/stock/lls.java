// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class lls
implements lmh {
    static final /* synthetic */ boolean clvv;

    public lls(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!clvv && lml2 != lll.ckvz) {
            throw new AssertionError();
        }
        if (bl) {
            aku.bgw().nsd();
        }
    }

    static {
        clvv = !SFInputRouterForDarkfall.class.desiredAssertionStatus();
    }
}

