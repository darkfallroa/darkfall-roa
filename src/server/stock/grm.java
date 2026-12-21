// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class grm
extends bni {
    private fby hCb = null;
    private boolean gRM = false;
    private boolean gRN = false;
    private cjd eiv = null;
    private cqu bis = new cqu(this.cFz);
    private kvu hCc = null;
    private drx hCd = null;
    private SFGUID hCe = null;
    private SFVector3 gRR = null;
    private jei gRS = null;
    private static final float hCf = 0.1f;

    public grm() {
        super(false);
        if (!hip.bqy() || hip.bqA()) {
            this.eiv = new cjd(false);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.eiv != null) {
            this.eiv.cleanUp();
        }
        if (this.hCc != null) {
            this.MessageDelegator.bv(this.hCc.getGUID());
            this.hCc = null;
        }
    }

    @Override
    public SFCameraControllerTypes iF() {
        return SFCameraControllerTypes.CAMERA_SPHERE_CONTROLLER;
    }

    @Override
    protected void q() {
        super.q();
        ijq ijq2 = (ijq)hsj.bwA().get(new Integer(this.br()));
        if (ijq2 == null) {
            assert (false);
            return;
        }
        this.a(ijq2);
        if (this.eiv != null) {
            this.eiv.setMessageDelegator(this.MessageDelegator);
            this.eiv.b(this.bu());
            this.eiv.e("AttachPoint_Vehicle Damage 01", 25, ijq2.buS());
            float f2 = this.aup().ps(352);
            efr efr2 = this.aup().jt(352);
            if (efr2 != null) {
                this.eiv.c(efr2, f2);
            }
        }
    }

    @Override
    public void a(efr efr2, float f2) {
        if (efr2.getType() == 352) {
            this.f(efr2);
        }
        super.a(efr2, f2);
    }

    private void f(efr efr2) {
        float f2 = this.aup().ps(352);
        if (this.eiv != null) {
            this.eiv.c(efr2, f2);
        }
        this.aWp();
    }

    private void aWp() {
        if (this.hCb != null && this.aup() != null && this.aup().jr(352)) {
            float f2 = this.aup().ps(352);
            efr efr2 = this.aup().jt(352);
            float f3 = 0.0f;
            if (efr2.OX() > 0.0f) {
                f3 = efr2.OX() / f2;
            }
            f3 = izc.r(f3, 0.1f, 1.0f);
            float f4 = this.cFA.getMaxVelocity() * f3;
            float f5 = this.cFA.aMO() * f3;
            this.hCb.setMaxVelocity(f4);
            this.hCb.gb(f5);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.gRM) {
            if (this.bu() == null) {
                return;
            }
            if (!this.bu().isReadyToRun()) {
                return;
            }
            if (this.hCb == null) {
                this.biQ();
            }
            if (this.hCc == null && (!hip.bqy() || hip.bqA())) {
                this.biN();
            }
            this.gRM = true;
        }
        this.rd();
        this.hCb.doTick(sFGameTime);
        this.biO();
        this.bis.A(sFGameTime);
    }

    private void biN() {
        assert (this.cFA != null);
        if (this.cFA == null) {
            return;
        }
        this.hCc = new kvu(this.Tc());
        if (!this.cFA.bvh().equals("")) {
            this.hCc.mw(this.cFA.bvh());
        }
        if (!this.cFA.bvg().equals("")) {
            this.hCc.mv(this.cFA.bvg());
        }
        if (!this.cFA.bvj().equals("")) {
            this.hCc.my(this.cFA.bvj());
        }
        if (!this.cFA.bvl().equals("")) {
            this.hCc.mA(this.cFA.bvl());
        }
        if (!this.cFA.bvk().equals("")) {
            this.hCc.mz(this.cFA.bvk());
        }
        if (!this.cFA.bvm().equals("")) {
            this.hCc.mB(this.cFA.bvm());
        }
        if (!this.cFA.bvi().equals("")) {
            this.hCc.mx(this.cFA.bvi());
        }
        if (!this.cFA.bFp().equals("")) {
            this.hCc.nH(this.cFA.bFp());
        }
        if (!this.cFA.bFq().equals("")) {
            this.hCc.nI(this.cFA.bFq());
        }
        this.hCc.a((um)this.bu());
        this.hCc.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hCc);
    }

    @Override
    public void a(drx drx2, SFVector3 sFVector3, jei jei2) {
        if (this.gRR == null) {
            return;
        }
        assert (drx2 != null);
        this.aWp();
        if (sFVector3.equals(this.gRR)) {
            this.hCd = drx2;
            this.hCe = drx2.getGUID();
            if (this.hCc != null) {
                this.hCc.cgO();
            }
        }
    }

    @Override
    public void a(drx drx2) {
        assert (drx2 != null);
        if (drx2 == this.hCd) {
            this.biP();
        }
    }

    private void biO() {
        if (this.hCe == null) {
            return;
        }
        if (this.MessageDelegator.aKm().bkz().br(this.hCe) == null) {
            this.biP();
        }
    }

    private void biP() {
        this.hCd = null;
        this.hCe = null;
        if (this.hCc != null) {
            this.hCc.cgP();
        }
    }

    private void biQ() {
        assert (this.cFA != null);
        this.hCb = new fby(this);
        this.hCb.setGUID(this.MessageDelegator.DT());
        this.hCb.fO(this.cFA.aKC());
        this.hCb.fX(this.cFA.aMK());
        this.hCb.setMaxVelocity(this.cFA.getMaxVelocity());
        this.hCb.gb(this.cFA.aMO());
        this.hCb.fY(this.cFA.aML());
        this.hCb.fZ(this.cFA.aMM());
        this.hCb.ga(this.cFA.aMN());
        this.MessageDelegator.a(this.hCb);
    }

    private void rd() {
        if (this.gRN) {
            return;
        }
        if (this.bu() == null) {
            return;
        }
        Map map2 = ezk.iG(this.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint Vehicle Camera");
        assert (dqc2 != null);
        this.vn = dqc2.kD();
        dqc2 = (dqc)map2.get("AttachPoint Vehicle Camera Distance");
        assert (dqc2 != null);
        SFVector3 sFVector3 = new SFVector3(dqc2.kD());
        sFVector3.subtract(this.vn);
        this.vo = sFVector3.length();
        dqc2 = (dqc)map2.get("AttachPoint_Vehicle Steering Wheel Player");
        if (dqc2 != null) {
            this.gRR = dqc2.kD();
            this.gRS = new jei(dqc2.getRotation());
        } else {
            this.gRR = null;
            this.gRS = null;
        }
        this.gRN = true;
    }

    @Override
    public void je() {
        assert (this.hCb != null);
        assert (!this.isServerObject());
        um um2 = (um)this.bu();
        um2.nW().xS();
        ((lqy)this.cFz).Vu();
        this.hCb.setActive(true);
        this.iN();
        um2.nV().Rw();
    }

    @Override
    public void jf() {
        assert (this.hCb != null);
        assert (!this.isServerObject());
        this.hCb.setActive(false);
        um um2 = (um)this.bu();
        if (um2 == null) {
            return;
        }
        um2.nW().xQ();
        if (um2.nV() != null) {
            um2.nV().Rx();
        }
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (this.hCb == null) {
            return;
        }
        if (this.hCb.isActive()) {
            this.hCb.n(sFVector3);
        }
    }

    @Override
    public void a(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
    }

    @Override
    public void a(mq mq2) {
        super.a(mq2);
    }

    @Override
    public void a(SFVector3 sFVector3, jei jei2) {
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }

    @Override
    public void b(keb keb2, boolean bl2) {
        assert (this.vs != null);
        if (bl2) {
            mv mv2 = (mv)this.MessageDelegator.a(12814, this.GUID, this.vs);
            mv2.wJ = keb2.bXL();
            this.MessageDelegator.w(mv2);
        }
    }

    @Override
    public final void a(azt azt2) {
        this.bis.a(azt2);
    }
}

