// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class sgm {
    private final njj cvlq;
    private final ndf cvlr = new sgn(this);

    public sgm(njj njj2) {
        this.cvlq = njj2;
        rll.aaa(null, "", "");
        this.cvlq.btpz.aab(true, rsi.class, this.cvlr);
        this.abe(0, "", "");
    }

    public void abe(int n, String string, String string2) {
        rsh rsh2 = (rsh)this.cvlq.btqa.atl(12860);
        rsh2.bfa(net.dgh);
        rsh2.ajyf = n;
        rsh2.cntc = string == null ? "" : string;
        rsh2.cntd = string2 == null ? "" : string2;
        this.cvlq.btqb.aah(rsh2);
    }

    public void dispose() {
        this.cvlq.btpz.aab(false, rsi.class, this.cvlr);
        rll.aaa(null, "", "");
    }
}

