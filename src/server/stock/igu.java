// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class igu
extends lmp
implements lct {
    protected iun iRW = null;
    protected iun iRX = null;

    public igu(drx drx2) {
        super(drx2);
    }

    public void xI(int n2) {
        dkh.c(5, "SFControllerManagerClient", "changeController() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.iRX == null) {
            return;
        }
        if (this.iRW != null && this.iRW.bKl() == this.iRX.bKl() && this.iRW.bKn()) {
            this.iRX = null;
            return;
        }
        if (!this.iRX.bKu()) {
            return;
        }
        if (this.iRW != null) {
            this.iRW.bKr();
        }
        this.iRW = this.iRX;
        this.iRW.bKq();
        this.iRX = null;
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (this.aZn.eS()) {
            this.bEB();
        }
    }

    public boolean QI() {
        return false;
    }

    public void n(SFVector3 sFVector3) {
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifyDirectionVectorChanged() ControllerToAttachInEngine is null for " + this.aZn);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.n(sFVector3);
    }

    public final void atJ() {
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifyDoubleJumpTriggered() ControllerToAttachInEngine is null for " + this.aZn);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.atJ();
    }

    public final void a(ldt[] ldtArray) {
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifyFlyingStatesChanged() ControllerToAttachInEngine is null for " + this.aZn);
                assert (false);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.a(ldtArray);
    }

    public void o(SFVector3 sFVector3) {
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifyImpulse() ControllerToAttachInEngine is null for " + this.aZn);
                assert (false);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.o(sFVector3);
    }

    public void jg() {
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifyJumpSkillTriggered() ControllerToAttachInEngine is null for " + this.aZn);
                assert (false);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.jg();
    }

    public final void b(float f2, boolean bl2) {
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifyMaxVelocityChanged() ControllerToAttachInEngine is null for " + this.aZn);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.b(f2, bl2);
    }

    @Override
    public final void bEA() {
        if (this.iRW == null) {
            dkh.c(5, "SFControllerManagerClient", "notifyMeshObjectBeingRemoved() Controller is null.");
            return;
        }
        this.iRW.bKr();
    }

    public abstract void m(mq var1);

    public void a(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        if (this.iRW == null) {
            dkh.c(5, "SFControllerManagerClient", "notifyRotationChanged() Controller is null.");
            return;
        }
        if (this.QI()) {
            dkh.c(5, "SFControllerManagerClient", "notifyRotationChanged() Controlling external object.");
            return;
        }
        switch (this.iRW.bKl()) {
            case 1: {
                this.aZn.iH().b(sFVector3, sFVector32, sFVector33);
                break;
            }
            case 3: {
                this.aZn.iH().b(sFVector3, sFVector32, sFVector33);
                break;
            }
            case 5: {
                this.aZn.iH().b(sFVector3, sFVector32, sFVector33);
                break;
            }
            default: {
                dkh.c(5, "SFControllerManagerClient", "notifyRotationChanged() Rotation received for unhandled controller: '" + this.iRW.bKs() + "'");
                return;
            }
        }
    }

    public final void oC(int n2) {
        assert (n2 >= 0);
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifySideStepTriggered() ControllerToAttachInEngine is null for " + this.aZn);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.oC(n2);
    }

    public final void bu(SFVector3 sFVector3) {
        if (this.QI()) {
            return;
        }
        if (this.iRW == null) {
            if (this.iRX == null) {
                dkh.c(5, "SFControllerManagerClient", "notifyVelocityChanged() ControllerToAttachInEngine is null for " + this.aZn);
                assert (false);
            }
            return;
        }
        if (this.iRX != null) {
            return;
        }
        this.iRW.bu(sFVector3);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.aZn.eS()) {
            this.bEC();
        }
    }

    protected abstract void bEB();

    protected abstract void bEC();
}

