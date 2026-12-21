// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hin
implements ndk {
    public int akyg;
    private boolean avp;
    private hhz aley;
    private String alez;
    final /* synthetic */ him alfa;

    hin(him him2, int n, boolean bl, String string) {
        this.alfa = him2;
        this.avp = bl;
        this.alez = string;
        this.akyg = n;
    }

    public void aaa(hhz hhz2) {
        this.aley = hhz2;
    }

    @Override
    public final void observeEvent() {
        int n = this.aley.lwv();
        int n2 = this.aley.lww();
        n = this.avp ? ++n : --n;
        if (n < 0) {
            n = n2;
        } else if (n > n2) {
            n = 0;
        }
        this.aley.cwm(n);
        this.aley.ayg(this.alfa.aft(this.aley.lwv(), this.aley.lww()));
        etk etk2 = (etk)this.alfa.lwp().bcbv.bcar.btqa.atl(14341);
        etk2.cjw(1050);
        adu adu2 = new adu();
        adu2.aaa(n);
        adu2.aad(this.alez);
        etk2.aab(new adu[]{adu2});
        etk2.bfa(net.bpgp);
        this.alfa.lwp().bcbv.bcar.btqb.aah(etk2);
    }
}

