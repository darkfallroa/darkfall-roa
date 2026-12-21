// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ctd
extends csp {
    private bqi rfk = null;

    public ctd(ctn ctn2) {
        super(ctn2);
    }

    public boolean aam(int n, float f) {
        if (this.rfk != null) {
            return this.rfk.aam(n, f);
        }
        return false;
    }

    @Override
    public final void bil(int n) {
        nhv.aav(5, "SFControllerManagerFlyingMonsterClient", "changeController() Controllermanager only contains one controller.");
        assert (false);
    }

    @Override
    public final void gsz() {
        if (((cti)this.rcd).hal()) {
            this.rcg = this.rfk;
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
        assert (this.rfk == null);
        this.rfk = new bqi(this.rcd);
        this.rfk.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfk);
        this.rcg = this.rfk;
        this.rfk.etd();
    }

    @Override
    protected final void gzy() {
        if (this.rfk.etm()) {
            this.rfk.ete();
        }
        this.MessageDelegator.aoi(this.rfk.getGUID());
    }
}

