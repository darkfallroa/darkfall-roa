// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class llt
implements lmh {
    static final /* synthetic */ boolean cxdt;

    public llt(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!cxdt && lml2 != lll.bdej) {
            throw new AssertionError();
        }
        if (bl) {
            aku.bgw().bhb();
        }
    }

    static {
        cxdt = !SFInputRouterForDarkfall.class.desiredAssertionStatus();
    }
}

