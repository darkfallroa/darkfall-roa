// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class llp
implements lmh {
    static final /* synthetic */ boolean bdje;

    public llp(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!bdje && lml2 != lll.bdeh) {
            throw new AssertionError();
        }
        aku.bgw().adx(bl);
    }

    static {
        bdje = !SFInputRouterForDarkfall.class.desiredAssertionStatus();
    }
}

