// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class ecq
extends bnh {
    private ddp eqv = null;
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
        this.a(this.eqv.aNO, this.eqv.eoN);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.eqv.aNO, this.eqv.eoN);
        if (this.cFx) {
            assert (this.eqv.my != null);
            assert (this.feM != null);
            this.a(this.eqv.my, new jot[]{this.feM});
        }
    }

    @Override
    protected void vy() {
        this.eqv = (ddp)this.cFw;
        if (hyk.iFV) {
            this.cFy = true;
        }
        this.a(this.eqv.aNO, this.eqv.eoN, this.cFx, true);
    }

    private void a(kvq kvq2) {
        if (this.cFx) assert (this.feM != null);
        switch (kvq2.FO) {
            case 10: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFSplitAndDropPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void a(iyd iyd2) {
        if (iyd2.hun == null) {
            dkh.c(5, "SFSplitAndDropPerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        assert (this.cFx);
        this.feM = iyd2.hun.dI(false);
    }
}

