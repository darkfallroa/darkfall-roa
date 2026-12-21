// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aun
extends iwl {
    private final lzx bir = new lzx(this);
    private cnt ld = null;
    private lbg ee = null;
    private cqu bis = new cqu(this.jkq);
    private boolean le = false;
    private int lf = 0;

    public aun() {
        super(false);
    }

    @Override
    public final lmp eQ() {
        return this.bir;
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
    public final ked ED() {
        return this.ee;
    }

    @Override
    public final void a(ked ked2) {
        this.ee = (lbg)ked2;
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
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.bis.A(sFGameTime);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bir.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.bir);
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
            case 16384: {
                if (this.ee == null) {
                    dkh.c(5, "SFGroundedMonsterClient", "receiveMessage() PaperdollManager is null.");
                    return;
                }
                this.ee.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 5123: {
                this.bir.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.le) {
            this.MessageDelegator.bv(this.bir.getGUID());
        }
    }

    private void a(cqi cqi2) {
        assert (this.le);
        if (!this.jkq.LI().isAlive()) {
            return;
        }
        if (cqi2.dTp) {
            this.jkq.pW().BJ(cqi2.UL);
        } else {
            this.jkq.pW().bBG();
        }
        cqi2.l(this.GUID);
        cqi2.hD(this.atH());
        this.MessageDelegator.w(cqi2);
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
            this.bir.bIP();
        }
        if (this.ee != null) {
            this.ee.bIP();
        }
    }

    @Override
    protected final void eT() {
        super.eT();
        if (this.le && !this.isScheduledForRemoval()) {
            this.bir.bEA();
        }
        if (this.ee != null) {
            this.ee.ciJ();
        }
    }

    @Override
    protected final void b(enm enm2) {
        switch (enm2.tj) {
            case 5: {
                if (this.le) {
                    return;
                }
                int n2 = ((kyx)enm2).Value;
                if (this.bir.wH() == null || n2 <= 0) break;
                this.bir.wH().wP(n2);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    @Override
    public final void eU() {
        super.eU();
    }

    @Override
    public final void s(boolean bl2) {
        igg igg2;
        super.s(bl2);
        if (!this.jkq.LJ() && (igg2 = (igg)this.bu()) != null && igg2.nV() != null) {
            ((igg)this.bu()).nV().Rx();
        }
    }

    @Override
    public void d(SFVector3 sFVector3) {
        this.bir.bu(sFVector3);
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            bkh bkh2 = (bkh)dsy2;
            bkh2.Pe().Vt = new SFVector3(sFVector3);
        }
    }

    @Override
    public final void a(azt azt2) {
        this.bis.a(azt2);
    }

    @Override
    public void a(mq mq2) {
        if (!this.le) {
            dkh.c(5, "SFGroundedMonsterClient", "notifyPositionalDataUpdated() Object is not locally controlled.");
            return;
        }
        this.bir.m(mq2);
    }

    @Override
    public void a(SFVector3 sFVector3, jei jei2) {
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }
}

