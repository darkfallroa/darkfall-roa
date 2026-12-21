// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class mag
extends bnh {
    private htg hEL = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.b((kvq)sFMessageBase);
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
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
    }

    @Override
    protected void vy() {
        this.hEL = (htg)this.cFw;
        if (hyk.iFV) {
            this.cFy = true;
        }
        this.a(this.hEL.aNO, this.hEL.Mc, this.hEL.gZk);
    }

    private void b(kvq kvq2) {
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
            default: {
                dkh.c(5, "SFAddPerformer", "handleOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }
}

