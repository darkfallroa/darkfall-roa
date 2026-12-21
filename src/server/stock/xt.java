// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class xt
extends bga {
    private static final boolean Xh = false;
    private static final boolean Xi = false;
    protected final iwl Xj;
    protected joj Xk = null;
    private static dux Xl = hsj.bvK();

    public xt(iwl iwl2) {
        assert (iwl2 != null);
        this.Xj = iwl2;
    }

    public final iwl pV() {
        return this.Xj;
    }

    @Override
    public final jcn pW() {
        return this.Xk;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bv(this.Xk.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        this.Xk.xc();
    }

    public final joj pX() {
        return this.Xk;
    }

    @Override
    public final gcu pY() {
        return this.Xj;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Xk = new joj(this);
        this.Xk.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.Xk);
    }

    @Override
    public final boolean isServerObject() {
        return this.Xj.isServerObject();
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        this.Xk.bOy();
        this.Xj.b(keb2, bl2);
    }

    @Override
    public final void b(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (sFVector32.x != 0.0f) {
            double d2 = (double)sFVector32.x / (Math.PI * 2);
            ((igg)this.Xj.bu()).bn(d2);
        }
        if (sFVector3 != null && sFVector3.y != 0.0f) {
            this.Xj.bu().R(sFVector3);
            if (this.cpp.LI().aYG() == 1) {
                // empty if block
            }
        }
    }

    @Override
    public final void a(int n2, boolean[] blArray) {
        if (n2 <= 0) {
            return;
        }
        if (blArray == null) {
            return;
        }
        boolean bl2 = false;
        int n3 = blArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!blArray[i2]) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        assert (this.aYJ.length == blArray.length);
        if (this.cpr != n2) {
            this.cpr = n2;
            this.b(blArray);
            this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STARTED);
        }
    }

    @Override
    public final void bz(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.cpr == n2) {
            this.cpr = 0;
            this.b(new boolean[6]);
            this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STOPPED);
        }
    }

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                this.Xk.bOy();
                break;
            }
            case HANDLE_FLYINGMODE_CHANGED: {
                this.a(ikp2);
                break;
            }
            case HANDLE_LEANINGMODE_CHANGED: {
                this.Xk.bM(ikp2.aOE, ikp2.JL);
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.p(ikp2.aOE, ikp2.JL);
                break;
            }
            case HANDLE_POSTUREMODE_CHANGED: {
                this.b(ikp2);
                break;
            }
            case HANDLE_WEAPONMODE_CHANGED: {
                this.c(ikp2);
                break;
            }
            case START_FLYING_ANIMATION: {
                this.d(ikp2);
                break;
            }
            case STOP_CLIMBING: {
                this.e(ikp2);
                break;
            }
            case STOP_CURRENT_MOVEMENTSKILL: {
                this.f(ikp2);
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }

    protected abstract void a(ikp var1);

    private void b(ikp ikp2) {
        switch (ikp2.JL) {
            case 3: {
                if (!this.isServerObject()) break;
                this.Xj.eQ().cF(ikp2.JL);
                break;
            }
            case 6: {
                if (this.isServerObject()) {
                    if (ikp2.aOE != 3) break;
                    this.Xj.eQ().cF(ikp2.JL);
                    break;
                }
                if (ikp2.aOE != 7) break;
                this.Xj.atF().xI(1);
                break;
            }
            case 7: {
                if (this.isServerObject()) break;
                break;
            }
            default: {
                return;
            }
        }
        if (!(this.isServerObject() || ikp2.aOE != 1 && ikp2.aOE != 4)) {
            this.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
        }
    }

    private void c(ikp ikp2) {
        assert (ikp2.JK == 7);
        switch (ikp2.JL) {
            case 2: 
            case 4: {
                this.Xk.bdy();
            }
        }
    }

    private void d(ikp ikp2) {
        assert (ikp2.JK == 1);
        switch (ikp2.JL) {
            case 1: {
                if (this.cpp.LI().bXY()) break;
                this.Xk.BJ(589905);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                switch (ikp2.aOE) {
                    case 1: 
                    case 2: 
                    case 5: {
                        if (this.cpp.LI().bXY()) break;
                        this.Xk.BJ(590123);
                    }
                }
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                if (this.cpp.LI().bXY()) {
                    this.Xk.BJ(262383);
                    break;
                }
                this.Xk.BJ(590134);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void e(ikp ikp2) {
        assert (!this.isServerObject());
        switch (ikp2.JL) {
            case 3: 
            case 6: {
                this.Xj.atF().xI(1);
                break;
            }
        }
    }

    @Override
    protected final void c(int n2, String string, String string2) {
    }

    private void cx(int n2) {
        if (n2 == arc.aRb) {
            n2 = arc.aQZ;
        }
        this.Xj.aty().a(n2, (aow)null);
    }

    private void p(int n2, int n3) {
        block0 : switch (n3) {
            case 1: {
                if (n2 == 2) {
                    if (this.Xj.bu() == null) {
                        return;
                    }
                    this.Xk.BJ(196686);
                    this.Xj.bzj();
                    break;
                }
                if (n2 != 4) break;
                this.pi();
                this.Xj.bzi();
                break;
            }
            case 3: {
                if (n2 == 1) {
                    this.Xk.BJ(1442110);
                    this.Xj.s(true);
                    break;
                }
                this.Xk.BJ(1442189);
                this.Xj.s(false);
                break;
            }
            case 4: {
                switch (n2) {
                    case 2: {
                        this.Xj.eU();
                        break;
                    }
                    case 3: {
                        this.Xj.eU();
                        if (!this.isServerObject()) break block0;
                        this.LM();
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
            case 3: {
                switch (ikp2.aOE) {
                    case 2: {
                        this.cx(arc.aQO);
                        break block0;
                    }
                    case 3: {
                        this.cx(arc.aQZ);
                        break block0;
                    }
                }
                return;
            }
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
            case 7: {
                break;
            }
            default: {
                return;
            }
        }
    }
}

