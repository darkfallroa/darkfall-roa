// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class jlu
extends gpb
implements czu {
    private cuf gPE = null;

    public jlu() {
        super(true);
    }

    public void a(cuf cuf2) {
        this.gPE = cuf2;
    }

    public void b(cuf cuf2) {
        this.gPE = null;
    }

    @Override
    public void cleanUp() {
        if (this.fZT != null) {
            this.MessageDelegator.bv(this.fZT.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gPE != null && this.gPE.a(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.caC()) {
            case 4878: 
            case 11777: {
                this.fZT.receiveMessage(sFMessageBase);
                break;
            }
            case 20228: {
                this.a((jzd)sFMessageBase);
                break;
            }
            case 26632: {
                this.a((guq)sFMessageBase);
                break;
            }
            case 8001: {
                this.a((hpl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(jzd jzd2) {
        iqi iqi2 = (iqi)this.MessageDelegator.a(20229, this.getGUID(), jzd2.cC());
        this.MessageDelegator.a(jzd2, iqi2);
        iqi2.kT = jzd2.kT;
        iqi2.fwr = false;
        this.MessageDelegator.w(iqi2);
    }

    private void a(guq guq2) {
        ivw ivw2 = (ivw)this.bhC().HJ(128);
        if (ivw2 != null) {
            ivw2.receiveMessage(guq2);
        }
    }

    private void a(hpl hpl2) {
        ivw ivw2 = (ivw)this.bhC().HJ(128);
        if (ivw2 != null) {
            ivw2.receiveMessage(hpl2);
        }
    }

    public void e(kdo kdo2) {
        ivw ivw2 = (ivw)this.bhC().HJ(128);
        if (ivw2 == null) {
            return;
        }
        ivw2.c(kdo2);
    }

    public kdo bSm() {
        ivw ivw2 = (ivw)this.bhC().HJ(128);
        if (ivw2 == null) {
            return null;
        }
        kdo kdo2 = new kdo();
        ivw2.d(kdo2);
        return kdo2;
    }

    public void jo() {
        this.q();
        ivw ivw2 = (ivw)this.bhC().HJ(128);
        if (ivw2 != null) {
            ivw2.setPosition(this.bu().getPosition());
        }
    }
}

