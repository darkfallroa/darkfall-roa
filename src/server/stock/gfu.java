// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class gfu
extends bnh {
    private dby cmg = null;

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
        this.a(this.cmg.cRI, this.cmg.emV);
        this.a(this.cmg.cRL, this.cmg.cRN);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.cmg.cRI, this.cmg.emV);
        this.a(this.cmg.cRL, this.cmg.cRN);
    }

    @Override
    protected void vy() {
        this.cmg = (dby)this.cFw;
        if (hyk.iFV) {
            this.cFy = true;
        }
        this.a(this.cmg.cRI, this.cmg.emV, this.cmg.cRN);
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
            default: {
                dkh.c(5, "SFMergeInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }
}

