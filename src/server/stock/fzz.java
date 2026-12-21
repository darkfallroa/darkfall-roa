// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class fzz
extends bga {
    private static final boolean Xi = false;
    protected final jku hbK;
    protected xz hbL = null;
    private boolean hbM = true;
    protected boolean cRA = false;
    private SFVector3 hbN = null;
    private SFVector3 Vt = null;
    private static dux Xl = hsj.bvK();

    public fzz(jku jku2) {
        assert (jku2 != null);
        this.hbK = jku2;
    }

    public final jku aZR() {
        return this.hbK;
    }

    @Override
    public final jcn pW() {
        return this.hbL;
    }

    public final boolean aZS() {
        return this.cRA;
    }

    public final SFVector3 aZT() {
        return this.hbN;
    }

    public final SFVector3 getVelocity() {
        return this.Vt;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bv(this.hbL.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public final gcu pY() {
        return this.hbK;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hbL = new xz(this);
        this.hbL.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hbL);
    }

    @Override
    public final boolean isServerObject() {
        return this.hbK.isServerObject();
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        this.hbL.bOy();
        this.hbK.b(keb2, bl2);
    }

    @Override
    public final void b(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (sFVector32.x != 0.0f) {
            double d2 = (double)sFVector32.x / (Math.PI * 2);
            ((igg)this.hbK.bu()).bn(d2);
        }
        if (sFVector3 != null && sFVector3.y != 0.0f) {
            this.hbK.bu().R(sFVector3);
            if (this.cpp.LI().aYG() == 1) {
                // empty if block
            }
        }
    }

    @Override
    public final void hy(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.cpr != n2) {
            this.cpr = n2;
            this.b(SFObjectStateConstants$EventTypes.EVENT_FLYINGSKILL_STARTED);
        }
    }

    @Override
    public final void hz(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.cpr == n2) {
            this.cpr = 0;
            this.b(SFObjectStateConstants$EventTypes.EVENT_FLYINGSKILL_STOPPED);
        }
    }

    public final void bu(SFVector3 sFVector3) {
        this.hbN = this.Vt;
        this.Vt = sFVector3;
        this.hbL.bOy();
    }

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_FLYINGMODE_CHANGED: {
                this.a(ikp2);
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.p(ikp2.aOE, ikp2.JL);
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }

    protected abstract void a(ikp var1);

    @Override
    protected final void c(int n2, String string, String string2) {
    }

    private void cx(int n2) {
        this.hbK.aty().a(n2, (aow)null);
    }

    private void p(int n2, int n3) {
        block0 : switch (n3) {
            case 1: {
                if (n2 == 2) {
                    if (this.hbK.bu() == null) {
                        return;
                    }
                    this.hbK.bzj();
                    break;
                }
                if (n2 != 4) break;
                this.pi();
                this.hbK.bzi();
                break;
            }
            case 3: {
                if (n2 == 1) {
                    if (!this.isServerObject()) {
                        this.hbL.BJ(590190);
                        this.hbL.K(this.hbK.atH(), 590190);
                        this.hbM = false;
                    }
                    this.hbK.s(true);
                    break;
                }
                this.hbK.s(false);
                break;
            }
            case 4: {
                switch (n2) {
                    case 2: {
                        this.hbK.eU();
                        break block0;
                    }
                    case 3: {
                        this.hbK.eU();
                        break block0;
                    }
                }
                break;
            }
            default: {
                return;
            }
        }
    }

    private void f(ikp ikp2) {
        keb keb2 = this.LI();
        block0 : switch (keb2.aYH()) {
            case 6: {
                switch (ikp2.aOE) {
                    case 2: {
                        this.cx(arc.aRe);
                        break block0;
                    }
                    case 3: {
                        this.cx(arc.aQZ);
                        break block0;
                    }
                    case 4: {
                        this.cx(arc.aRb);
                        break block0;
                    }
                }
                return;
            }
            default: {
                return;
            }
        }
    }
}

