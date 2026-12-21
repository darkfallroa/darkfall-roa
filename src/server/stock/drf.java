// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class drf
extends bnh {
    private lbz esj = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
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
        this.a(this.esj.aNO, (lm)this.esj.epJ);
        if (this.esj.ewP != null) {
            this.a(this.esj.aNO, this.esj.ewP);
        }
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.esj.aNO, (lm)this.esj.epJ);
        if (this.esj.ewP != null) {
            this.a(this.esj.aNO, this.esj.ewP);
        }
    }

    @Override
    protected void vy() {
        this.esj = (lbz)this.cFw;
        if (hyk.iFV) {
            this.cFy = true;
        }
        if (this.esj.jNm) {
            this.a(this.esj.aNO, (lm)this.esj.epJ, this.esj.ewP);
        } else {
            this.a(this.esj.aNO, this.esj.dZf, this.esj.dZi, this.esj.epJ.GUID, this.esj.epJ.GU);
        }
    }

    private void a(kvq kvq2) {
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
            case 12: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFTransferInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }
}

