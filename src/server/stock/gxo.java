// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class gxo
extends bga {
    private static final boolean Xi = false;
    protected final hyo hMG;
    protected iez hMH = null;
    protected boolean cRA = false;
    protected boolean cRB = false;
    private SFVector3 hbN = null;
    private SFVector3 Vt = null;
    private static dux Xl = hsj.bvK();

    public gxo(hyo hyo2) {
        assert (hyo2 != null);
        this.hMG = hyo2;
    }

    public final hyo bls() {
        return this.hMG;
    }

    @Override
    public final jcn pW() {
        return this.hMH;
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
        this.MessageDelegator.bv(this.hMH.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.isServerObject()) {
            this.hMH.bl(sFGameTime.TotalTime);
        }
    }

    public final iez blt() {
        return this.hMH;
    }

    @Override
    public final gcu pY() {
        return this.hMG;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hMH = new iez(this);
        this.hMH.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hMH);
    }

    @Override
    public final boolean isServerObject() {
        return this.hMG.isServerObject();
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        this.hMH.bOy();
        this.hMG.b(keb2, bl2);
    }

    @Override
    public final void b(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (sFVector32.x != 0.0f) {
            double d2 = (double)sFVector32.x / (Math.PI * 2);
            ((igg)this.hMG.bu()).bn(d2);
        }
        if (sFVector3 != null && sFVector3.y != 0.0f) {
            this.hMG.bu().R(sFVector3);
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
        this.hMH.bOy();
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
        this.hMG.aty().a(n2, (aow)null);
    }

    private void p(int n2, int n3) {
        block0 : switch (n3) {
            case 1: {
                if (n2 == 2) {
                    if (this.hMG.bu() == null) {
                        return;
                    }
                    this.hMH.BJ(196686);
                    this.hMG.bzj();
                    break;
                }
                if (n2 != 4) break;
                this.pi();
                this.hMG.bzi();
                break;
            }
            case 3: {
                if (n2 == 1) {
                    this.hMH.BJ(1442110);
                    this.hMG.s(true);
                    break;
                }
                this.hMH.BJ(1442189);
                this.hMG.s(false);
                break;
            }
            case 4: {
                switch (n2) {
                    case 2: {
                        this.hMG.eU();
                        break;
                    }
                    case 3: {
                        this.hMG.eU();
                        if (!this.isServerObject() || !this.cRA) break block0;
                        this.cRB = true;
                        break;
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

