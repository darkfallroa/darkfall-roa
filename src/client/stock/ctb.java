// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ctb
extends csp {
    private bqe rfi = null;

    public ctb(ctn ctn2) {
        super(ctn2);
    }

    @Override
    public final void bil(int n) {
    }

    @Override
    public final void gsz() {
        if (((csz)this.rcd).hal()) {
            this.rcg = this.rfi;
        }
    }

    @Override
    public final void aag(nip nip2) {
        gck gck2 = (gck)this.MessageDelegator.aap(20483, this.GUID, this.rcd.fpd());
        gck2.pql = nip2;
        this.MessageDelegator.abc(gck2);
    }

    @Override
    protected final void gzx() {
        assert (this.rcf == null);
        assert (this.rfi == null);
        this.rfi = new bqe(this.rcd);
        this.rfi.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfi);
        this.rcg = this.rfi;
        this.rfi.etd();
    }

    @Override
    protected final void gzy() {
        if (this.rfi.etm()) {
            this.rfi.ete();
        }
        this.MessageDelegator.aoi(this.rfi.getGUID());
    }
}

