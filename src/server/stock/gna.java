// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gna
extends bnh {
    public static final int hul = 3;
    public static final int cJo = 4;
    public static final int hum = 5;
    private dnd t = null;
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
            case 7994: {
                this.a((bpj)sFMessageBase);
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
        if (this.hun != null) {
            this.a(this.t.cRI, this.hun, (lm)this.t.ewM);
        }
        this.a(this.t.cRI, this.t.ewM);
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.t.cRI, this.t.ewM);
        if (this.cFx) {
            assert (this.feM != null);
            SFGUID sFGUID = null;
            sFGUID = this.t.wr(this.t.hqx) ? bvd.dO(this.t.cRL) : bvd.dO(this.t.cRI);
            this.a(sFGUID, new jot[]{this.feM});
        }
    }

    @Override
    protected void vy() {
        this.t = (dnd)this.cFw;
        if (hyk.iFV && hyk.iFW) {
            this.cFy = true;
        }
        this.a(this.t.cRI, (dyw)this.t.ewM, true, false);
    }

    private void a(kvq kvq2) {
        if (this.cFx) assert (this.feM != null);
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
            case 10: {
                if (kvq2.fm) break;
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFSplitPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void a(bpj bpj2) {
        if (bpj2.cKw) {
            this.State = 2;
            this.cFv.a(this, this.cFw);
            return;
        }
        this.a(this.hun.br(), this.t.ewN, this.t.ewN, this.hun.eo());
    }

    private void b(ejw ejw2) {
        if (ejw2.aDe == null) {
            dkh.c(5, "SFSplitPerformer", "handleResourceCreateResponseMessage() Resource '" + this.hun.getResourceName() + "' could not be created.");
            return;
        }
        assert (ejw2.aDe.getGUID().equals(this.t.ewN));
        assert (this.hun.br() == ejw2.aDe.br());
        this.MessageDelegator.a(ejw2.aDe);
        this.State = 4;
        ng ng2 = new ng();
        ng2.GT = this.hun;
        ng2.GU = this.t.ewM.GU;
        if (hyk.iFV && !hyk.iFW) {
            this.cFy = true;
        }
        this.a(this.t.cRL, this.t.cRM, new ng[]{ng2});
    }

    private void a(iyd iyd2) {
        if (iyd2.hun == null) {
            dkh.c(5, "SFSplitPerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        this.State = 3;
        this.hun = iyd2.hun;
        this.hun.setGUID(this.t.ewN);
        if (this.cFx) {
            boolean bl2 = this.t.wr(this.t.hqy);
            this.feM = this.hun.dI(bl2);
        }
        if (this.t.ewO) {
            this.a(this.t.cRL, this.hun.br(), this.hun.eo(), this.t.cRM);
        } else {
            this.a(this.hun.br(), this.t.ewN, this.t.ewN, this.hun.eo());
        }
    }
}

