// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class asv
extends enx
implements lct {
    private bvi vM = null;
    private tp vN = null;

    public asv() {
        super(false);
    }

    @Override
    public void cleanUp() {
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
    }

    @Override
    protected void q() {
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

    @Override
    public void a(exf exf2, boolean bl2) {
        super.a(exf2, bl2);
    }

    private void b(tp tp2) {
        assert (this.bu() != null);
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
        this.vM.initialize();
    }
}

