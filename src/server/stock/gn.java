// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class gn
extends jku {
    private final jrp lc = new jrp(this);
    private cnt ld = null;
    private boolean le = false;
    private int lf = 0;

    public gn() {
        super(false);
    }

    @Override
    public final lmp eQ() {
        return this.lc;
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
            this.lc.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.lc);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 13312: {
                switch (sFMessageBase.caC()) {
                    case 13332: {
                        this.a((cqi)sFMessageBase);
                        break;
                    }
                    default: {
                        this.a((yd)sFMessageBase);
                    }
                }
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
            this.MessageDelegator.bv(this.lc.getGUID());
        }
    }

    private void a(cqi cqi2) {
        assert (this.le);
        if (!this.jHS.LI().isAlive()) {
            return;
        }
        if (cqi2.dTp) {
            this.jHS.pW().BJ(cqi2.UL);
        } else {
            this.jHS.pW().bBG();
        }
        cqi2.l(this.GUID);
        cqi2.hD(this.atH());
        this.MessageDelegator.w(cqi2);
    }

    private void a(yd yd2) {
        if (this.le && yd2.caC() == 13335) {
            boolean bl2 = false;
            if (this.lc != null) {
                bl2 = this.lc.m(((dcb)yd2).eng, ((dcb)yd2).enh);
            }
        } else if (this.le && yd2.caC() != 13334) {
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
            this.lc.bIP();
        }
    }

    @Override
    protected final void eT() {
        super.eT();
        if (this.le && !this.isScheduledForRemoval()) {
            this.lc.bEA();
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
        this.lc.bu(sFVector3);
        ((ggt)this.jHS).bu(sFVector3);
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            bkh bkh2 = (bkh)dsy2;
            bkh2.Pe().Vt = new SFVector3(sFVector3);
        }
    }

    @Override
    public final void a(azt azt2) {
        ((ggt)this.jHS).c(azt2);
    }

    @Override
    public void a(mq mq2) {
        if (!this.le) {
            dkh.c(5, "SFFlyingMonsterClient", "notifyPositionalDataUpdated() Object is not locally controlled.");
            return;
        }
        this.lc.m(mq2);
    }

    @Override
    public void a(SFVector3 sFVector3, jei jei2) {
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }
}

