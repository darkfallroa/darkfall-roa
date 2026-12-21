// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class rbo
implements lmh {
    final /* synthetic */ SFInputRouterForDarkfall clvw;

    public rbo(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.clvw = sFInputRouterForDarkfall;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (bl) {
            lmj lmj2 = (lmj)lml2;
            long l = System.currentTimeMillis();
            if (this.clvw.bdja != null && this.clvw.bdja.equals(lmj2.bdjx) && l - this.clvw.bdjb < 100L) {
                return;
            }
            this.clvw.bdja = lmj2.bdjx;
            this.clvw.bdjb = l;
            this.clvw.bdia.btqb.aah(eua.aaa(this.clvw.bdia.btqa, net.bpda, lmj2.bdkb, null, lmj2.bdkb));
        }
    }
}

