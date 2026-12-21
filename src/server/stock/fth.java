// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fth
extends jnb
implements hux {
    private kwb gRL = null;
    private boolean gRM = false;
    private boolean gRN = false;
    private lem gRO = null;
    private SFGUID gRP = null;
    private SFGUID gRQ = null;
    private SFVector3 gRR = null;
    private jei gRS = null;
    private lcm gRT = null;
    private drx gRU = null;
    private SFGUID gRV = null;
    private cjd eiv = null;
    private kcp gRW = null;
    private Map gRX = kvs.cgz();
    private static final double gRY = (double)0.01f;
    private cqu bis = new cqu(this.jKQ);
    private static final float gRZ = 0.2f;
    private boolean gSa = false;

    public fth() {
        super(false);
        if (!hip.bqy() || hip.bqA() || hip.bqz()) {
            this.eiv = new cjd(false);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void je(boolean bl2) {
        this.gSa = bl2;
    }

    @Override
    public SFCameraControllerTypes iF() {
        return SFCameraControllerTypes.CAMERA_POS_ROT_RELATION;
    }

    public boolean aWo() {
        if (this.gRO == null) {
            return false;
        }
        return this.gRO.aWo();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8452: {
                if (this.gRO == null) {
                    return;
                }
                this.gRO.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void q() {
        super.q();
        hsd hsd2 = (hsd)hsj.bwz().get(new Integer(this.br()));
        if (hsd2 == null) {
            assert (false) : "No landvehicleinfo for this: " + this.getResourceName();
            return;
        }
        this.a(hsd2);
        if (this.bbd()) {
            assert (this.bu().Jr() != null);
            this.gRW = new kcp(this, this.bu().Jr());
            this.gRW.setGUID(this.MessageDelegator.DT());
            this.gRW.ox(lft.lgG);
            this.MessageDelegator.a(this.gRW);
        }
        if (this.eiv != null) {
            this.eiv.setMessageDelegator(this.MessageDelegator);
            this.eiv.b(this.bu());
            this.eiv.ev(true);
            this.eiv.e("AttachPoint_Vehicle Damage 01", 25, this.jKO.buS());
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

    @Override
    public float LL() {
        if (this.aup() != null && this.aup().jr(352)) {
            float f2 = this.aup().ps(352);
            efr efr2 = this.aup().jt(352);
            float f3 = 0.0f;
            if (efr2.OX() > 0.0f) {
                f3 = efr2.OX() / f2;
            }
            f3 = izc.r(f3, 0.2f, 1.0f);
            float f4 = this.jKO.bvs() * f3;
            return f4;
        }
        return 0.0f;
    }

    private void aWp() {
        if (this.gRL != null && this.aup() != null && this.aup().jr(352)) {
            float f2 = this.aup().ps(352);
            efr efr2 = this.aup().jt(352);
            float f3 = 0.0f;
            if (efr2.OX() > 0.0f) {
                f3 = efr2.OX() / f2;
            }
            f3 = izc.r(f3, 0.2f, 1.0f);
            float f4 = this.jKO.bvs() * f3;
            this.K(f4);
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
            if (this.gRL == null) {
                this.aWq();
            }
            if (this.gRT == null && (!hip.bqy() || hip.bqA())) {
                this.aWr();
            }
            this.gRM = true;
        }
        this.rd();
        this.gRL.doTick(sFGameTime);
        ((dgj)this.jKQ).doTick(sFGameTime);
        this.aWt();
        this.bis.A(sFGameTime);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.gRT != null) {
            this.MessageDelegator.bv(this.gRT.getGUID());
            this.gRT = null;
        }
        if (this.eiv != null) {
            this.eiv.cleanUp();
        }
        if (this.gRW != null) {
            this.MessageDelegator.bv(this.gRW.getGUID());
            this.gRW = null;
        }
    }

    private void aWq() {
        assert (this.jKO != null);
        this.gRL = new kwb(this);
        this.gRL.jA(this.jKO.bvt());
        this.gRL.fV((float)Math.PI);
        this.gRL.jB(this.jKO.bvu());
        this.gRL.jC(this.jKO.bvv());
        this.gRL.jD(this.jKO.bvw());
        this.gRL.jE(this.jKO.bvx());
        this.gRL.jG(this.jKO.bvz());
        this.gRL.jF(this.jKO.bvy());
        this.gRL.jH(this.jKO.bvA());
        this.gRL.jI(this.jKO.bvB());
        this.gRL.jJ(this.jKO.bvC());
        this.gRL.fY(this.jKO.bvD());
        this.gRL.jK(this.jKO.bvE());
        this.gRL.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gRL);
    }

    private void aWr() {
        assert (this.jKO != null);
        this.gRT = new lcm();
        if (this.jKO.bvh() != "") {
            this.gRT.mw(this.jKO.bvh());
        }
        if (this.jKO.bvg() != "") {
            this.gRT.mv(this.jKO.bvg());
        }
        if (this.jKO.bvj() != "") {
            this.gRT.my(this.jKO.bvj());
        }
        if (this.jKO.bvl() != "") {
            this.gRT.mA(this.jKO.bvl());
        }
        if (this.jKO.bvk() != "") {
            this.gRT.mz(this.jKO.bvk());
        }
        if (this.jKO.bvm() != "") {
            this.gRT.mB(this.jKO.bvm());
        }
        if (this.jKO.bvi() != "") {
            this.gRT.mx(this.jKO.bvi());
        }
        this.gRT.a((um)this.bu());
        this.gRT.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gRT);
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
        this.vp = new jei(dqc2.getRotation());
        dqc2 = (dqc)map2.get("AttachPoint Vehicle Camera Distance");
        if (dqc2 != null) {
            SFVector3 sFVector3 = new SFVector3(dqc2.kD());
            sFVector3.subtract(this.vn);
            this.vo = sFVector3.length();
        } else {
            this.vo = 0.0f;
        }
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
        assert (this.gRL != null);
        assert (!this.isServerObject());
        um um2 = (um)this.bu();
        um2.nW().xS();
        this.gRL.setActive(true);
        this.iN();
        if (this.gRO != null) {
            this.gRO.je();
        }
        um2.nV().Rw();
    }

    @Override
    public void jf() {
        assert (this.gRL != null);
        assert (!this.isServerObject());
        um um2 = (um)this.bu();
        if (um2.nW() != null) {
            um2.nW().xQ();
        }
        this.gRL.setActive(false);
        if (this.gRO != null) {
            this.gRO.jf();
        }
        if (um2.nV() != null) {
            um2.nV().Rx();
        }
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (this.gRL == null) {
            return;
        }
        if (this.gRL.isActive()) {
            this.gRL.n(sFVector3);
        }
    }

    @Override
    public void a(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (this.gRL == null) {
            return;
        }
        if (this.gRL.isActive() && this.gRO != null) {
            this.gRO.a(sFVector3, sFVector32, sFVector33);
        }
    }

    public void uo(int n2) {
        if (!hip.bqy()) {
            kpr kpr2 = (kpr)this.MessageDelegator.a(1040, this.GUID, this.gRQ);
            kpr2.aLk = n2;
            this.MessageDelegator.w(kpr2);
        }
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

    public lem aWs() {
        return this.gRO;
    }

    public void a(lem lem2) {
        this.gRO = lem2;
    }

    @Override
    public void ac(int n2) {
        super.ac(n2);
        if (!hip.bqy()) {
            this.gRQ = bvd.i(this.getGUID(), this.lf);
        }
    }

    @Override
    public void h(int n2, SFGUID sFGUID) {
        assert (this.bbd());
        if (!this.bbd()) {
            return;
        }
        if (this.gRU == null) {
            return;
        }
        if (!this.gRU.eS()) {
            return;
        }
        Double d2 = (Double)this.gRX.get(sFGUID);
        if (d2 != null && d2 + (double)0.01f > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        this.gRX.put(sFGUID, this.MessageDelegator.yx().TotalTime);
        eao eao2 = (eao)this.MessageDelegator.a(27140, this.getGUID(), sFGUID);
        this.MessageDelegator.w(eao2);
    }

    @Override
    public void b(mp mp2) {
        if (!(mp2 instanceof lem)) {
            return;
        }
        lem lem2 = (lem)mp2;
        if (!lem2.akH()) {
            return;
        }
        this.gRO = lem2;
        assert (this.lf >= 0);
        if (!hip.bqy()) {
            this.gRP = bvd.i(this.gRO.getGUID(), this.lf);
        }
    }

    @Override
    public void a(drx drx2, SFVector3 sFVector3, jei jei2) {
        if (this.gRR == null) {
            return;
        }
        assert (drx2 != null);
        if (sFVector3.equals(this.gRR)) {
            this.gRU = drx2;
            this.gRV = drx2.getGUID();
            if (this.gRT != null) {
                this.gRT.cgO();
            }
            if (this.gRO != null && drx2.eS()) {
                this.gRO.mA(this.cp());
            }
        }
        this.aWp();
        if (drx2.eS() && this.bbd() && this.gRW != null) {
            this.gRW.enable();
        }
    }

    @Override
    public void a(drx drx2) {
        assert (drx2 != null);
        if (drx2 == this.gRU) {
            this.aWu();
            if (this.gRO != null) {
                this.gRO.ckG();
            }
        }
        this.gRX.clear();
        if (drx2.eS() && this.bbd() && this.gRW != null) {
            this.gRW.disable();
        }
    }

    private void aWt() {
        if (this.gRV == null) {
            return;
        }
        if (this.MessageDelegator.aKm().bkz().br(this.gRV) == null) {
            this.aWu();
        }
    }

    private void aWu() {
        this.gRU = null;
        this.gRV = null;
        if (this.gRT != null) {
            this.gRT.cgP();
        }
    }

    @Override
    public void K(float f2) {
        if (this.gRL == null) {
            return;
        }
        if (this.gRL.isActive()) {
            this.gRL.K(f2);
        }
    }

    @Override
    public void jg() {
    }

    @Override
    public void d(SFVector3 sFVector3) {
        ((dgj)this.jKQ).di(sFVector3.length());
    }

    @Override
    public final void a(azt azt2) {
        this.bis.a(azt2);
    }
}

