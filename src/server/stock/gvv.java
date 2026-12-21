// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gvv
extends ber
implements gtd {
    private boolean hKd = false;
    private boolean gRM = false;
    private cja hKe = null;
    private biv hKf = null;
    private boolean gRN = false;
    private ceg hKg = null;
    private drx hKh = null;
    private final SFVector3 hKi = new SFVector3(0.0f, 2.0f, 0.0f);
    private final jei hKj = new jei();
    private SFGUID hKk = null;
    private boolean hKl = false;
    private cqu bis = new cqu(this.cnF);

    public gvv() {
        super(false);
    }

    @Override
    public SFCameraControllerTypes iF() {
        return SFCameraControllerTypes.CAMERA_SPHERE_CONTROLLER;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.hKe = new cja(this);
            this.hKe.setActive(false);
            this.hKe.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.hKe);
            this.hKf = new biv(this);
            this.hKf.setActive(false);
            this.hKf.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.hKf);
            this.hKk = this.MessageDelegator.DT();
        }
    }

    @Override
    public void cleanUp() {
        if (this.hKg != null) {
            this.MessageDelegator.bv(this.hKg.getGUID());
            this.hKg = null;
        }
        if (this.hKe != null) {
            this.MessageDelegator.bv(this.hKe.getGUID());
            this.hKe = null;
        }
        if (this.hKf != null) {
            this.MessageDelegator.bv(this.hKf.getGUID());
            this.hKf = null;
        }
        super.cleanUp();
        this.bkQ();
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
            this.gRM = true;
        }
        this.bis.A(sFGameTime);
        this.hKe.doTick(sFGameTime);
        this.hKf.doTick(sFGameTime);
        this.rd();
        if (this.hKg != null) {
            this.hKg.doTick(sFGameTime);
        }
    }

    public void xI(int n2) {
        if (!this.hKd) {
            return;
        }
        switch (n2) {
            case 2: {
                if (this.hKe.isActive()) break;
                if (this.hKf.isActive()) {
                    this.hKf.setActive(false);
                }
                this.hKe.setActive(true);
                break;
            }
            case 10: {
                if (this.hKf.isActive()) break;
                if (this.hKe.isActive()) {
                    this.hKe.setActive(false);
                }
                this.hKf.setActive(true);
                break;
            }
        }
    }

    @Override
    public void a(drx drx2, SFVector3 sFVector3, SFVector3 sFVector32) {
        super.a(drx2, sFVector3, sFVector32);
        if (drx2 == null) {
            assert (false);
            return;
        }
        this.hKh = drx2;
        if (!drx2.eS()) {
            this.bkP();
        }
    }

    @Override
    public void a(drx drx2) {
        super.a(drx2);
        this.bkQ();
        if (this.hKh == null) {
            return;
        }
        this.hKh = null;
    }

    private void bkP() {
        if (this.hKl) {
            this.bkQ();
        }
        assert (this.hKh != null);
        assert (this.hKh.bu() != null);
        assert (this.hKh.bu().Jr() != null);
        assert (this.bu() != null);
        assert (this.bu().Jr() != null);
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.jse = false;
        lcu2.awP = false;
        lcu2.V = false;
        lcu2.dIO = 64;
        lcu2.amv = this.bu().Jr();
        lcu2.amw = this.hKh.bu().Jr();
        lcu2.RelationGUID = this.hKk;
        lcu2.DeltaPos = this.hKi;
        lcu2.DeltaRot = this.hKj;
        lcu2.ada = this.getGUID();
        lcu2.fWp = true;
        this.MessageDelegator.a(lcu2);
        this.hKl = true;
    }

    private void bkQ() {
        if (!this.hKl) {
            return;
        }
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.dIO = 1;
        clc2.jse = false;
        clc2.awP = false;
        clc2.V = false;
        clc2.RelationGUID = this.hKk;
        clc2.ada = this.getGUID();
        clc2.amv = this.getGUID();
        clc2.amw = this.getGUID();
        this.MessageDelegator.a(clc2);
        this.hKl = false;
    }

    @Override
    public void b(keb keb2, boolean bl2) {
        assert (this.vs != null);
        if (bl2) {
            mv mv2 = (mv)this.MessageDelegator.a(12814, this.GUID, this.vs);
            mv2.wJ = keb2.bXL();
            this.MessageDelegator.w(mv2);
            arj arj2 = (arj)this.MessageDelegator.a(11010, this.GUID, bvd.i(this.GUID, this.lf));
            arj2.aYI = keb2;
            arj2.aYJ = this.cnF.LE();
            this.MessageDelegator.w(arj2);
        }
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (this.hKe == null || this.hKf == null) {
            return;
        }
        if (this.hKe.isActive()) {
            this.hKe.n(sFVector3);
        } else if (this.hKf.isActive()) {
            this.hKf.n(sFVector3);
        }
    }

    @Override
    public void K(float f2) {
        if (this.hKe == null || this.hKf == null) {
            return;
        }
        if (this.hKe.isActive()) {
            this.hKe.K(f2);
        } else if (this.hKf.isActive()) {
            this.hKf.K(f2);
        }
    }

    @Override
    public void jg() {
        if (this.hKe == null || this.hKf == null) {
            return;
        }
        if (this.hKe.isActive()) {
            this.hKe.jg();
        } else if (this.hKf.isActive()) {
            this.hKf.jg();
        }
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
        dqc dqc2 = (dqc)map2.get("AttachPoint Mount Camera");
        assert (dqc2 != null);
        this.vn = dqc2.kD();
        dqc2 = (dqc)map2.get("AttachPoint Mount Camera Distance");
        assert (dqc2 != null);
        SFVector3 sFVector3 = new SFVector3(dqc2.kD());
        sFVector3.subtract(this.vn);
        this.vo = dqc2.kD().length();
        this.gRN = true;
    }

    @Override
    public void je() {
        if (this.isCleanedUp()) {
            return;
        }
        assert (this.hKe != null);
        assert (!this.isServerObject());
        ios ios2 = (ios)this.bu();
        ios2.nW().xS();
        ((brb)this.cnF).Vu();
        if (this.cnF.LI().Hi()) {
            this.hKf.setActive(true);
        } else {
            this.hKe.setActive(true);
        }
        this.hKd = true;
        ios2.nV().Rw();
    }

    @Override
    public void jf() {
        if (this.isCleanedUp()) {
            return;
        }
        assert (this.hKe != null);
        assert (!this.isServerObject());
        ios ios2 = (ios)this.bu();
        ios2.nW().xQ();
        this.hKe.setActive(false);
        this.hKf.setActive(false);
        this.hKd = false;
        ios2.nV().Rx();
    }

    @Override
    public void d(SFVector3 sFVector3) {
        ((brb)this.cnF).di(sFVector3.length());
    }

    @Override
    public final void a(azt azt2) {
        this.bis.a(azt2);
    }

    @Override
    public void a(mq mq2) {
        super.a(mq2);
    }

    @Override
    public void c(SFVector3 sFVector3, jei jei2) {
        this.bu().Q(sFVector3);
        this.bu().m(jei2);
    }

    @Override
    protected void q() {
        super.q();
        this.hKg = new ceg();
        this.hKg.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hKg);
        this.hKg.b(this);
    }

    @Override
    protected void eT() {
        super.eT();
        if (this.hKg != null) {
            this.MessageDelegator.bv(this.hKg.getGUID());
            this.hKg = null;
        }
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 3: {
                hkz hkz2 = (hkz)enm2;
                if (!hkz2.dYy) break;
                this.KP();
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }
}

