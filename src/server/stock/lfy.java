// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class lfy
extends bnh {
    private but jUg = null;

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
        this.a(this.jUg.cRI, this.jUg.cRK);
        this.a(this.jUg.cRL, this.jUg.cRN);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.jUg.cRI, this.jUg.cRK);
        this.a(this.jUg.cRL, this.jUg.cRN);
    }

    @Override
    protected void vy() {
        this.jUg = (but)this.cFw;
        if (hyk.iFV) {
            this.cFy = true;
        }
        this.a(this.jUg.cRI, this.jUg.cRK, this.jUg.cRN);
    }

    private void a(kvq kvq2) {
        switch (kvq2.FO) {
            case 11: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFSplitAndMergeInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }
}

