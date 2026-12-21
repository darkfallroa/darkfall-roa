// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class frf
extends lmc
implements lct {
    private cuf gPE = null;
    private aoy aCw = new aoy(this);
    private lug aCz = null;
    private bvi vM = null;
    private double gPF = -2.0;

    public frf() {
        super(true);
    }

    public void a(cuf cuf2) {
        this.gPE = cuf2;
    }

    public void b(cuf cuf2) {
        this.gPE = null;
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
        if (this.vM != null) {
            this.vM.doTick(sFGameTime);
        }
        if (this.gPF > 0.0) {
            this.gPF -= sFGameTime.FrameTime;
            if (this.gPF < 0.0) {
                this.gPF = 0.0;
            }
        }
    }

    public void d(lug lug2) {
        this.aCz = lug2;
    }

    public void e(lug lug2) {
        this.aCz = null;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.vM != null) {
            this.vM.cleanUp();
        }
        this.vM = null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gPE != null && this.gPE.a(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.caC()) {
            case 1038: {
                this.a((tp)sFMessageBase);
                break;
            }
            case 20483: {
                this.a((exx)sFMessageBase);
                break;
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    private void a(exx exx2) {
        if (exx2.aQa == null) {
            dkh.c(5, "SFGenericPhysicalObjectServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.bu() == null) {
            dkh.c(5, "SFGenericPhysicalObjectServer", "handleMovementObjectMessage() MeshObject is null.");
            return;
        }
        this.k(exx2.aQa);
        SFVector3 sFVector3 = exx2.aQa.jH();
        jei jei2 = exx2.aQa.jJ();
        this.bu().k(sFVector3, jei2);
    }

    private void a(tp tp2) {
        if (this.bu() == null) {
            return;
        }
        if (this.vM == null) {
            this.vM = new bvi();
            this.vM.setServerObject(true);
            this.vM.dM(false);
            this.vM.b(this.bu());
            this.vM.setMessageDelegator(this.MessageDelegator);
        }
        this.vM.P(tp2.Duration);
        this.vM.Z(tp2.StartPosition);
        this.vM.p(tp2.QX);
        this.vM.aa(tp2.EndPosition);
        this.vM.q(tp2.QY);
        this.vM.setStartTime(tp2.StartTime);
        this.vM.initialize();
        tp tp3 = (tp)this.MessageDelegator.a(1038, this.getGUID(), this.getGUID());
        tp3.StartPosition = tp2.StartPosition;
        tp3.EndPosition = tp2.EndPosition;
        tp3.QX = tp2.QX;
        tp3.QY = tp2.QY;
        tp3.Duration = tp2.Duration;
        tp3.StartTime = tp2.StartTime;
        cyc cyc2 = (cyc)this.MessageDelegator.a(11055, this.getGUID(), bvd.cVZ);
        cyc2.egE = (float)(tp2.StartTime + tp2.Duration);
        cyc2.dzr = tp3;
        this.MessageDelegator.w(cyc2);
    }

    public void jo() {
        this.q();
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

    public void jw(String string) {
        dsy dsy2 = this.baZ().js(10432);
        if (dsy2 == null) {
            return;
        }
        if (!(dsy2 instanceof eme)) {
            return;
        }
        if (string == null) {
            string = "";
        }
        eme eme2 = (eme)dsy2;
        eme2.ib(string);
    }

    public final double aTf() {
        return this.gPF;
    }

    public final void aA(double d2) {
        this.gPF = d2;
    }

    public final boolean aTg() {
        return this.gPF > -2.0;
    }
}

