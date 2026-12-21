// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class gwz
extends bnh {
    public static final int cJo = 3;
    private dnd t = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 6146: {
                this.b((ejw)sFMessageBase);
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
        this.a(this.t.cRI, this.t.ewM);
        if (this.t.ewP != null) {
            this.a(this.t.cRL, this.t.ewP);
        }
        if (this.State == 3) {
            this.dv(this.t.ewN);
        }
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.t.cRI, this.t.ewM);
        if (this.t.ewP != null) {
            this.a(this.t.cRL, this.t.ewP);
        }
    }

    @Override
    protected void vy() {
        this.t = (dnd)this.cFw;
        if (this.t.ewO) {
            this.a(this.t.cRL, (dyw)this.t.ewM, this.t.ewP);
        } else {
            this.a(this.t.ewM.ahJ, this.t.ewN, this.t.ewN, this.t.ewM.eKO);
        }
    }

    private void a(kvq kvq2) {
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
                dkh.c(5, "SFSplitInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void b(ejw ejw2) {
        if (ejw2.aDe == null) {
            dkh.c(5, "SFSplitInternallyPerformer", "handleResourceCreateResponseMessage() Resource '" + this.t.ewM.bGf() + "' could not be created.");
            return;
        }
        assert (ejw2.aDe.getGUID().equals(this.t.ewN));
        assert (this.t.ewM.ahJ == ejw2.aDe.br());
        this.MessageDelegator.a(ejw2.aDe);
        this.State = 3;
        if (hyk.iFV) {
            this.cFy = true;
        }
        this.a(this.t.cRL, this.t.ewM, this.t.cRM, ejw2.aDe.getGUID());
    }
}

