// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class jan
extends erg {
    private cjd eiv = new cjd(false);
    protected bvi vM = null;
    private tp vN = null;

    public jan() {
        super(false);
    }

    @Override
    public void cleanUp() {
        this.eiv.cleanUp();
        if (this.vM != null) {
            this.vM.cleanUp();
        }
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.vM != null) {
            this.vM.doTick(sFGameTime);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1038: {
                this.a((tp)sFMessageBase);
                break;
            }
            case 1045: {
                this.a((jag)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void a(efr efr2, float f2) {
        if (efr2.getType() == 352) {
            this.f(efr2);
        }
        super.a(efr2, f2);
    }

    private void f(efr efr2) {
        float f2 = this.aup().ps(352);
        this.eiv.c(efr2, f2);
    }

    @Override
    protected void q() {
        super.q();
        assert (this.vO != null);
        if (this.vO != null && !this.vO.hr().isEmpty()) {
            this.eiv.setMessageDelegator(this.MessageDelegator);
            this.eiv.b(this.bu());
            this.eiv.e("AttachPoint_Structure Damage 01", 20, (Integer)this.vO.hr().get(0));
            efr efr2 = this.aup().jt(352);
            if (efr2 != null) {
                float f2 = this.aup().ps(352);
                this.eiv.c(efr2, f2);
            }
        }
        if (this.vN != null) {
            this.b(this.vN);
            this.vN = null;
        }
    }

    private void a(tp tp2) {
        if (this.bu() == null) {
            this.vN = tp2;
            return;
        }
        this.b(tp2);
    }

    private void a(jag jag2) {
        if (this.fyd == null) {
            return;
        }
        this.fyd.b(jag2.jsl, jag2.StartTime);
    }

    @Override
    public void a(exf exf2, boolean bl2) {
        super.a(exf2, bl2);
        if (exf2.getType() == 1408 && this.fyd != null) {
            this.fyd.at(exf2.getBooleanValue());
        }
    }

    private void b(tp tp2) {
        assert (this.bu() != null);
        assert (this.vO != null);
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        int n5 = -1;
        if (tp2.EndPosition.y > tp2.StartPosition.y) {
            n2 = this.vO.hv();
            n3 = this.vO.hy();
            n4 = this.vO.ht();
            n5 = this.vO.hz();
        } else {
            n2 = this.vO.hu();
            n3 = this.vO.hx();
            n4 = this.vO.hC();
            n5 = this.vO.hA();
        }
        if (this.vM != null) {
            this.vM.cleanUp();
        }
        this.vM = new bvi();
        this.vM.setServerObject(false);
        this.vM.dM(false);
        this.vM.b(this.bu());
        this.vM.setMessageDelegator(this.MessageDelegator);
        this.vM.P(tp2.Duration);
        this.vM.Z(tp2.StartPosition);
        this.vM.p(tp2.QX);
        this.vM.aa(tp2.EndPosition);
        this.vM.q(tp2.QY);
        this.vM.setStartTime(tp2.StartTime);
        this.vM.c(n2, n3, n4, n5);
        this.vM.a("AttachPoint_Structure Spawn 01", 20, "AttachPoint_Structure Big Spawn 01", 10);
        this.vM.initialize();
    }
}

