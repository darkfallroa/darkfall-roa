// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class agk
extends bnh {
    private bos ava = null;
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void vw() {
        assert (this.State != 2);
        this.a(this.ava.aNO, this.ava.cJf);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.ava.aNO, this.ava.cJf);
        if (this.cFx) {
            assert (this.ava.my != null);
            assert (this.abF != null);
            this.a(this.ava.my, this.abF);
        }
    }

    @Override
    protected void vy() {
        this.ava = (bos)this.cFw;
        if (hyk.iFV) {
            this.cFy = true;
        }
        this.a(this.ava.aNO, this.ava.cJf, true, false, this.cFx, this.ava.aid);
    }

    private void a(kvq kvq2) {
        if (this.cFx) assert (this.abF != null);
        switch (kvq2.FO) {
            case 2: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFRemovePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void a(iyi iyi2) {
        if (iyi2.jlX == null) {
            dkh.c(5, "SFRemovePerformer", "handleRemoveItemResponse() RemovedItemWrapper is null.");
            return;
        }
        if (iyi2.jlX.GT == null) {
            dkh.c(5, "SFRemovePerformer", "handleRemoveItemResponse() Item in RemovedItemWrapper is null.");
            return;
        }
        assert (iyi2.jlX.GT.getGUID().equals(this.ava.cJf.GUID));
        assert (this.cFx);
        this.abF = this.a(iyi2.jlX, false);
    }
}

