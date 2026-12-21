// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gvq
extends bnh {
    public static final int cDV = 3;
    private dby cmg = null;
    private jot feM = null;
    private buk huo = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 7941: {
                this.a((iyi)sFMessageBase);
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
        if (this.huo != null) {
            this.a(this.cmg.cRI, this.cmg.cRJ, this.huo);
        }
        this.a(this.cmg.cRI, this.cmg.emV);
        this.a(this.cmg.cRL, this.cmg.cRN);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.cmg.cRI, this.cmg.emV);
        this.a(this.cmg.cRL, this.cmg.cRN);
        if (this.cFx) {
            assert (this.feM != null);
            SFGUID sFGUID = null;
            sFGUID = this.cmg.wr(this.cmg.hqx) ? bvd.dO(this.cmg.cRL) : bvd.dO(this.cmg.cRI);
            this.a(sFGUID, new jot[]{this.feM});
        }
    }

    @Override
    protected void vy() {
        this.cmg = (dby)this.cFw;
        if (hyk.iFV && hyk.iFW) {
            this.cFy = true;
        }
        this.a(this.cmg.cRI, this.cmg.emV, true, true);
    }

    private void a(kvq kvq2) {
        if (this.cFx) assert (this.feM != null);
        switch (kvq2.FO) {
            case 2: {
                if (kvq2.fm) break;
                this.cFv.b(this, this.cFw);
                break;
            }
            case 9: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFMergePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void a(iyi iyi2) {
        if (iyi2.jlX == null) {
            dkh.c(5, "SFMergePerformer", "handleRemoveItemResponse() RemovedItemWrapper is null.");
            return;
        }
        if (iyi2.jlX.GT == null) {
            dkh.c(5, "SFMergePerformer", "handleRemoveItemResponse() Item in RemovedItemWrapper is null.");
            return;
        }
        assert (iyi2.jlX.GT.getGUID().equals(this.cmg.emV.GUID));
        this.State = 3;
        this.huo = (buk)iyi2.jlX.GT;
        if (hyk.iFV && !hyk.iFW) {
            this.cFy = true;
        }
        this.a(this.cmg.cRL, this.huo, this.cmg.cRN);
        if (this.cFx) {
            boolean bl2 = this.cmg.wr(this.cmg.hqy);
            this.feM = this.huo.dI(bl2);
        }
    }
}

