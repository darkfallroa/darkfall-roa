// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class era
extends hyo {
    private final isz fya = new isz(this);
    private cnt ld = null;
    private boolean le = false;
    private int lf = 0;

    public era() {
        super(false);
    }

    @Override
    public final lmp eQ() {
        return this.fya;
    }

    @Override
    public final exn eR() {
        return this.ld;
    }

    @Override
    public final void a(exn exn2) {
        this.ld = (cnt)exn2;
    }

    @Override
    public final boolean eS() {
        return this.le;
    }

    public final void r(boolean bl2) {
        this.le = bl2;
    }

    public final void ac(int n2) {
        this.lf = n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.le) {
            this.fya.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.fya);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 13312: {
                this.a((yd)sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.le) {
            this.MessageDelegator.bv(this.fya.getGUID());
        }
    }

    private void a(yd yd2) {
        if (this.le && yd2.caC() != 13334) {
            yd2.l(this.GUID);
            yd2.hD(this.dDR);
            this.MessageDelegator.w(yd2);
        } else {
            yd2.l(this.GUID);
            yd2.hD(bvd.j(this.GUID, this.lf));
            this.MessageDelegator.w(yd2);
        }
    }

    @Override
    protected final void q() {
        super.q();
        if (this.le) {
            this.fya.bIP();
        }
    }

    @Override
    protected final void eT() {
        super.eT();
        if (this.le && !this.isScheduledForRemoval()) {
            this.fya.bEA();
        }
    }

    @Override
    public final void eU() {
        super.eU();
    }

    @Override
    public final void s(boolean bl2) {
        super.s(bl2);
    }

    @Override
    public void d(SFVector3 sFVector3) {
        this.fya.bu(sFVector3);
        ((jlz)this.iFY).bu(sFVector3);
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            bkh bkh2 = (bkh)dsy2;
            bkh2.Pe().Vt = new SFVector3(sFVector3);
        }
    }

    @Override
    public final void a(azt azt2) {
        ((jlz)this.iFY).c(azt2);
    }

    @Override
    public void a(mq mq2) {
        if (!this.le) {
            dkh.c(5, "SFAquaticMonsterClient", "notifyPositionalDataUpdated() Object is not locally controlled.");
            return;
        }
        this.fya.m(mq2);
    }

    @Override
    public void a(SFVector3 sFVector3, jei jei2) {
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }
}

