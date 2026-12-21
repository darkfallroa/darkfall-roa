// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class csp
extends cso
implements cgj {
    protected bqg rcf = null;
    protected bqg rcg = null;

    public csp(css css2) {
        super(css2);
    }

    public void bil(int n) {
        nhv.aav(5, "SFControllerManagerClient", "changeController() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.rcg == null) {
            return;
        }
        if (this.rcf != null && this.rcf.etj() == this.rcg.etj() && this.rcf.etl()) {
            this.rcg = null;
            return;
        }
        if (!this.rcg.ett()) {
            return;
        }
        if (this.rcf != null) {
            this.rcf.etq();
        }
        this.rcf = this.rcg;
        this.rcf.etp();
        this.rcg = null;
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (this.rcd.hal()) {
            this.gzx();
        }
    }

    public boolean gnz() {
        return false;
    }

    public void acx(SFVector3 sFVector3) {
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifyDirectionVectorChanged() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.acx(sFVector3);
    }

    public final void gzw() {
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifyDoubleJumpTriggered() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.etu();
    }

    public final void aab(nfj[] nfjArray) {
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifyFlyingStatesChanged() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
                assert (false);
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.aaa(nfjArray);
    }

    public void acw(SFVector3 sFVector3) {
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifyImpulse() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
                assert (false);
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.acw(sFVector3);
    }

    public void etv() {
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifyJumpSkillTriggered() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
                assert (false);
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.etv();
    }

    public final void aac(float f, boolean bl) {
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifyMaxVelocityChanged() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.aab(f, bl);
    }

    @Override
    public final void gpw() {
        if (this.rcf == null) {
            nhv.aav(5, "SFControllerManagerClient", "notifyMeshObjectBeingRemoved() Controller is null.");
            return;
        }
        this.rcf.etq();
    }

    public abstract void aag(nip var1);

    public void aab(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        if (this.rcf == null) {
            nhv.aav(5, "SFControllerManagerClient", "notifyRotationChanged() Controller is null.");
            return;
        }
        if (this.gnz()) {
            nhv.aav(5, "SFControllerManagerClient", "notifyRotationChanged() Controlling external object.");
            return;
        }
        switch (this.rcf.etj()) {
            case 1: {
                this.rcd.hah().aaa(sFVector3, sFVector32, sFVector33);
                break;
            }
            case 3: {
                this.rcd.hah().aaa(sFVector3, sFVector32, sFVector33);
                break;
            }
            case 5: {
                this.rcd.hah().aaa(sFVector3, sFVector32, sFVector33);
                break;
            }
            default: {
                nhv.aav(5, "SFControllerManagerClient", "notifyRotationChanged() Rotation received for unhandled controller: '" + this.rcf.etr() + "'");
                return;
            }
        }
    }

    public final void bim(int n) {
        assert (n >= 0);
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifySideStepTriggered() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.axd(n);
    }

    public final void aek(SFVector3 sFVector3) {
        if (this.gnz()) {
            return;
        }
        if (this.rcf == null) {
            if (this.rcg == null) {
                nhv.aav(5, "SFControllerManagerClient", "notifyVelocityChanged() ControllerToAttachInEngine is null for " + String.valueOf(this.rcd));
                assert (false);
            }
            return;
        }
        if (this.rcg != null) {
            return;
        }
        this.rcf.acy(sFVector3);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.rcd.hal()) {
            this.gzy();
        }
    }

    protected abstract void gzx();

    protected abstract void gzy();
}

