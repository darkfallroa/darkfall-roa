// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fby
extends kde {
    private SFGUID cva = null;
    private float amF = 0.4f;
    private float fVG = 1.0f;
    private float fVH = 1.0f;
    private float fVI = 0.75f;
    private float fVJ = 0.35f;
    private float fVK = 0.0f;
    private int ChangeFlags = 0;

    public fby(gcu gcu2) {
        super(gcu2);
        this.cPO = 4;
        this.MaxVelocity = 3.5f;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.bXg().isServerObject()) {
            return;
        }
        if (!this.jib && this.cva == null) {
            dkh.c(0, "SFBoatController", "doTick() Creating controller in engine");
            this.jL();
        } else {
            this.aMH();
        }
        super.doTick(sFGameTime);
    }

    @Override
    public void setActive(boolean bl2) {
        super.setActive(bl2);
        if (this.jib) {
            this.NV();
        }
    }

    private void NV() {
        assert (this.bKp() != null);
        fea fea2 = (fea)this.MessageDelegator.ef(3337);
        fea2.ey(false);
        fea2.mP(false);
        fea2.c(this.bKp());
        fea2.i(this.getGUID());
        fea2.fYh = 4;
        fea2.Active = this.Active;
        this.MessageDelegator.a(fea2);
        if (this.Active) {
            this.bKq();
        } else {
            this.bKr();
        }
    }

    public void jL() {
        assert (null != this.MessageDelegator);
        dkh.c(0, "SFBoatController", "createControllerInEngine() Creating BoatController in Engine!");
        fea fea2 = (fea)this.MessageDelegator.ef(3337);
        fea2.V = true;
        fea2.ey(true);
        assert (this.aBn() != null);
        fea2.c(this.aBn());
        fea2.i(this.getGUID());
        fea2.fYh = 59265;
        fea2.amF = this.amF;
        fea2.fVG = this.fVG;
        fea2.fYi = this.MaxVelocity;
        fea2.fYj = this.fVH;
        fea2.fVI = this.fVI;
        fea2.fYl = this.fVJ;
        fea2.fVK = this.fVK;
        this.MessageDelegator.a(fea2);
        this.cva = fea2.getGUID();
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (this.isActive()) {
            assert (null != this.bKp());
            fea fea2 = (fea)this.MessageDelegator.ef(3337);
            fea2.i(this.getGUID());
            fea2.c(this.bKp());
            fea2.elI = false;
            fea2.elJ = false;
            fea2.elK = false;
            fea2.elL = false;
            float f2 = 0.5f;
            if (sFVector3.z > -f2) {
                fea2.elI = true;
            }
            if (sFVector3.z < f2) {
                fea2.elJ = true;
            }
            if (sFVector3.x > -f2) {
                fea2.elK = true;
            }
            if (sFVector3.x < f2) {
                fea2.elL = true;
            }
            fea2.fYh = 8 | 0x10 | 0x20 | 0x40;
            this.MessageDelegator.a(fea2);
        } else {
            dkh.c(0, "SFBoatController", "notifyDirectionVectorChanged() CONTROLLER NOT ACTIVE!");
        }
    }

    private void aMH() {
        if (this.ChangeFlags == 0) {
            return;
        }
        if (this.isActive() && this.bKp() != null) {
            fea fea2 = (fea)this.MessageDelegator.ef(3337);
            fea2.i(this.getGUID());
            fea2.c(this.bKp());
            fea2.fYh = this.ChangeFlags;
            fea2.amF = this.amF;
            fea2.fVG = this.fVG;
            fea2.fYi = this.MaxVelocity;
            fea2.fYj = this.fVH;
            fea2.fVI = this.fVI;
            fea2.fYl = this.fVJ;
            fea2.fVK = this.fVK;
            this.MessageDelegator.a(fea2);
            this.ChangeFlags = 0;
        }
    }

    public void aMI() {
        this.nx(false);
        this.bKr();
    }

    public void aMJ() {
        dkh.c(0, "SFBoatController", "notifyWorldObjectRemoved() BOATY BOATY SLINGSLING");
        this.nx(false);
    }

    @Override
    protected void a(cdg cdg2) {
        if (cdg2.gJ().equals(this.cva)) {
            assert (cdg2.getResult() == 0);
            assert (!this.jib);
            this.ko(cdg2.Jr());
            this.jib = true;
            this.cva = null;
            dkh.c(0, "SFBoatController", "handlePhysicsResponse() Controller Created");
        } else {
            super.a(cdg2);
        }
    }

    public float aKC() {
        return this.amF;
    }

    public void fO(float f2) {
        this.amF = f2;
    }

    public float aMK() {
        return this.fVG;
    }

    public void fX(float f2) {
        this.fVG = f2;
    }

    public float aML() {
        return this.fVI;
    }

    public void fY(float f2) {
        this.fVI = f2;
    }

    public float aMM() {
        return this.fVJ;
    }

    public void fZ(float f2) {
        this.fVJ = f2;
    }

    public float aMN() {
        return this.fVK;
    }

    public void ga(float f2) {
        this.fVK = f2;
    }

    public float aMO() {
        return this.fVH;
    }

    public void gb(float f2) {
        this.fVH = f2;
        this.ChangeFlags |= 0x400;
    }

    @Override
    public void setMaxVelocity(float f2) {
        super.setMaxVelocity(f2);
        this.ChangeFlags |= 0x200;
    }
}

