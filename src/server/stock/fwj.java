// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class fwj
extends erg {
    private lug aCz = null;
    private aoy aCw = null;
    private xq gVZ = null;
    private cuf gWa = null;
    private cjd eiv = new cjd(true);

    public fwj() {
        super(true);
        this.aCw = new aoy(this);
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
        if (this.gVZ != null) {
            this.gVZ.doTick(sFGameTime);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            switch (sFMessageBase.caC()) {
                case 19460: {
                    this.a((lnj)sFMessageBase, true);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    public boolean a(lnj lnj2, boolean bl2) {
        if (!bl2) {
            jzx jzx2 = (jzx)this.MessageDelegator.a(19461, this.getGUID(), lnj2.cC());
            this.MessageDelegator.a(lnj2, jzx2);
            this.MessageDelegator.w(jzx2);
            return false;
        }
        if (this.gVZ == null) {
            jzx jzx3 = (jzx)this.MessageDelegator.a(19461, this.getGUID(), lnj2.cC());
            this.MessageDelegator.a(lnj2, jzx3);
            this.MessageDelegator.w(jzx3);
            return false;
        }
        this.gVZ.a(lnj2);
        return true;
    }

    public lug aXa() {
        return this.aCz;
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    @Override
    public void a(efr efr2) {
        if (this.aCz != null && !this.aCz.b(this, efr2)) {
            return;
        }
        if (efr2.getType() == 352) {
            fsm fsm2 = (fsm)this.aCw.bjm();
            if (fsm2 != null) {
                this.aCw.a(5, fsm2);
            }
            if (this.aCz != null) {
                this.aCz.b(this);
            }
        }
        super.a(efr2);
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
    }

    @Override
    protected void q() {
        super.q();
        if (this.vO == null) {
            return;
        }
        assert (this.vO != null);
        this.aXb();
        if (this.vO != null) {
            this.eiv.setMessageDelegator(this.MessageDelegator);
            this.eiv.b(this.bu());
            this.eiv.d("AttachPoint_Structure Kill 01", 20, this.vO.hs());
        }
    }

    private void aXb() {
        if (!this.vO.hq()) {
            return;
        }
        adc adc2 = (adc)hsj.bwy().get(new Integer(this.br()));
        if (adc2 == null) {
            assert (false);
            return;
        }
        this.gVZ = new xq();
        this.gVZ.aw(this.getGUID());
        this.gVZ.setMessageDelegator(this.MessageDelegator);
        this.gVZ.a(adc2);
    }

    public void jo() {
        this.q();
    }

    public cuf aXc() {
        return this.gWa;
    }

    public void c(cuf cuf2) {
        this.gWa = cuf2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.eiv != null) {
            this.eiv.cleanUp();
            this.eiv = null;
        }
    }
}

