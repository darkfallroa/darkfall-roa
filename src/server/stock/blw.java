// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class blw
extends bnh {
    public static final int cDV = 3;
    private jpl cDW = null;
    private ng cDX = null;
    private jot[] abF = null;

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
            case 7994: {
                this.a((bpj)sFMessageBase);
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
        if (this.cDX != null) {
            this.a(this.cDW.cRI, this.cDW.cRJ, new ng[]{this.cDX});
        }
        this.a(this.cDW.cRI, (lm)this.cDW.jNl);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.cDW.cRI, (lm)this.cDW.jNl);
        if (this.cFx) {
            assert (this.abF != null);
            SFGUID sFGUID = null;
            sFGUID = this.cDW.wr(this.cDW.hqx) ? bvd.dO(this.cDW.cRL) : bvd.dO(this.cDW.cRI);
            this.a(sFGUID, this.abF);
        }
    }

    @Override
    protected void vy() {
        this.cDW = (jpl)this.cFw;
        if (hyk.iFV && hyk.iFW) {
            this.cFy = true;
        }
        boolean bl2 = this.cDW.hqy == lft.ldf;
        this.a(this.cDW.cRI, this.cDW.jNl, false, bl2, true);
    }

    private void a(kvq kvq2) {
        switch (kvq2.FO) {
            case 1: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            case 2: {
                if (kvq2.fm) break;
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFTransferPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void a(bpj bpj2) {
        if (bpj2.cKw) {
            this.State = 2;
            this.cFv.a(this, this.cFw);
            return;
        }
        this.a(this.cDW.cRL, this.cDW.cRM, new ng[]{this.cDX});
    }

    private void a(iyi iyi2) {
        if (iyi2.jlX == null) {
            dkh.c(5, "SFTransferPerformer", "handleRemoveItemResponse() RemovedItemWrapper is null.");
            return;
        }
        if (iyi2.jlX.GT == null) {
            dkh.c(5, "SFTransferPerformer", "handleRemoveItemResponse() Item in RemovedItemWrapper is null.");
            return;
        }
        jyq jyq2 = iyi2.jlX.GT;
        assert (jyq2.getGUID().equals(this.cDW.jNl.GUID));
        this.State = 3;
        this.cDX = iyi2.jlX;
        this.cDX.GU = this.cDW.jNl.GU;
        buk buk2 = (buk)this.cDX.GT;
        if (this.cFx) {
            boolean bl2 = this.cDW.wr(this.cDW.hqy);
            this.abF = this.a(this.cDX, bl2);
        }
        if (hyk.iFV && !hyk.iFW) {
            this.cFy = true;
        }
        if (this.cDW.jNm) {
            this.a(this.cDW.cRL, buk2.br(), buk2.eo(), this.cDW.cRM);
        } else {
            this.a(this.cDW.cRL, this.cDW.cRM, new ng[]{this.cDX});
        }
    }
}

