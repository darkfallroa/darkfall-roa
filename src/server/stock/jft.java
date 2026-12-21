// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jft
extends alk {
    private cuf gPE = null;
    private bvi vM = null;
    private static final double jyx = 2.0;

    public jft() {
        super(true);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vM != null) {
            this.vM.doTick(sFGameTime);
        }
        super.doTick(sFGameTime);
    }

    public void a(cuf cuf2) {
        this.gPE = cuf2;
    }

    public void b(cuf cuf2) {
        this.gPE = null;
    }

    public void lD() {
        assert (this.bu() != null);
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
        this.vM.P(2.0);
        SFVector3 sFVector3 = this.bu().getPosition();
        sFVector3.subtract(this.yV());
        this.vM.Z(sFVector3);
        this.vM.p(this.bu().getRotation());
        SFVector3 sFVector32 = this.bu().getPosition();
        this.vM.aa(sFVector32);
        this.vM.q(this.bu().getRotation());
        this.vM.setStartTime(this.MessageDelegator.yx().TotalTime);
        this.vM.initialize();
        tp tp2 = (tp)this.MessageDelegator.a(1038, this.getGUID(), this.getGUID());
        tp2.StartPosition = this.vM.Xz();
        tp2.EndPosition = this.vM.XB();
        tp2.QX = this.vM.XA();
        tp2.QY = this.vM.XC();
        tp2.Duration = this.vM.Xy();
        tp2.StartTime = this.vM.getStartTime();
        cyc cyc2 = (cyc)this.MessageDelegator.a(11055, this.getGUID(), bvd.cVZ);
        cyc2.egE = (float)(this.vM.getStartTime() + this.vM.Xy());
        cyc2.dzr = tp2;
        this.MessageDelegator.w(cyc2);
    }

    public void ps(String string) {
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
    protected void q() {
        super.q();
        this.vy(this.yZ().aer());
    }
}

