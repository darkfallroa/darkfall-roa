// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class lmb
implements lmh {
    static final /* synthetic */ boolean bdjt;
    final /* synthetic */ SFInputRouterForDarkfall clvz;

    public lmb(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.clvz = sFInputRouterForDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!bdjt && lml2 != lll.bdeg) {
            throw new AssertionError();
        }
        if (bl) {
            this.clvz.bdid.qga().ssf();
        }
    }

    static {
        bdjt = !SFInputRouterForDarkfall.class.desiredAssertionStatus();
    }
}

