// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jxw
extends bnh {
    public static final int hul = 3;
    private but jUg = null;
    private buk hun = null;
    private jot feM = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 7968: {
                this.a((iyd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void vw() {
        assert (this.State != 2);
        if (this.hun != null) {
            this.a(this.jUg.cRI, this.hun, (lm)this.jUg.cRK);
        }
        this.a(this.jUg.cRI, this.jUg.cRK);
        this.a(this.jUg.cRL, this.jUg.cRN);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.jUg.cRI, this.jUg.cRK);
        this.a(this.jUg.cRL, this.jUg.cRN);
        if (this.cFx) {
            assert (this.feM != null);
            SFGUID sFGUID = null;
            sFGUID = this.jUg.wr(this.jUg.hqx) ? bvd.dO(this.jUg.cRL) : bvd.dO(this.jUg.cRI);
            this.a(sFGUID, new jot[]{this.feM});
        }
    }

    @Override
    protected void vy() {
        this.jUg = (but)this.cFw;
        if (hyk.iFV && hyk.iFW) {
            this.cFy = true;
        }
        this.a(this.jUg.cRI, this.jUg.cRK, true);
    }

    private void a(kvq kvq2) {
        if (this.cFx) assert (this.feM != null);
        switch (kvq2.FO) {
            case 9: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            case 10: {
                if (kvq2.fm) break;
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFSplitAndMergePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void a(iyd iyd2) {
        if (iyd2.hun == null) {
            dkh.c(5, "SFSplitAndMergePerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        this.State = 3;
        this.hun = iyd2.hun;
        if (this.cFx) {
            boolean bl2 = this.jUg.wr(this.jUg.hqy);
            this.feM = this.hun.dI(bl2);
        }
        if (hyk.iFV && !hyk.iFW) {
            this.cFy = true;
        }
        this.a(this.jUg.cRL, this.hun, this.jUg.cRN);
    }
}

