// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFCameraControllerTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class mp
extends gcu
implements lct {
    private SFGUID eQ = null;
    private SFGUID vc = null;
    private SFGUID vd = null;
    private SFVector3 ve = null;
    private jei vf = null;
    private SFGUID RelationGUID = null;
    private SFGUID vg = null;
    private SFGUID vh = null;
    protected mp vi = null;
    private SFGUID gO = null;
    private SFGUID vj = null;
    protected SFVector3 vk = null;
    protected jei vl = null;
    protected boolean vm = false;
    protected int lf = -1;
    protected SFVector3 vn = null;
    protected float vo = -1.0f;
    protected jei vp = null;
    protected SFGUID vq = null;
    protected SFGUID vr = null;
    protected SFGUID vs = null;
    protected SFGUID vt = null;
    protected SFGUID vu = null;
    protected SFGUID vv = null;
    protected SFGUID vw = null;
    protected SFGUID vx = null;
    protected boolean vy = false;
    protected boolean vz = false;
    protected boolean vA = false;
    protected boolean vB = false;
    protected float vC = 0.01f;
    protected float vD = 0.01f;
    protected double vE = 0.0;
    protected double vF = 0.0;
    protected double vG = 1.0;
    protected double vH = 0.0;
    protected double vI = -1.0;
    private boolean vJ = true;
    protected SFGUID vK = null;
    private List vL = null;
    protected bvi vM = null;
    private tp vN = null;
    protected ld vO = null;
    private boolean vP = false;
    protected String vQ = null;
    private Set vR = kvs.cgA();
    private grm aiC = null;

    public mp(boolean bl2) {
        super(bl2);
        this.ObjectType = 92;
    }

    @Override
    public gsz iC() {
        if (this.vi != null) {
            return this.vi.iC();
        }
        return super.iC();
    }

    public void iD() {
        this.vB = false;
        this.vz = false;
        this.vA = false;
        this.vC = 0.0f;
        this.vD = 0.0f;
        this.vG = 1.0E12f;
        this.vI = 5.000000357472515E24;
    }

    protected void iE() {
        this.iD();
    }

    public SFCameraControllerTypes iF() {
        return SFCameraControllerTypes.NO_CAMERA_CONTROLLER;
    }

    public void ac(int n2) {
        this.lf = n2;
    }

    public final SFGUID iG() {
        return this.vq;
    }

    public void C(SFGUID sFGUID) {
        this.vq = sFGUID;
    }

    public boolean D(SFGUID sFGUID) {
        if (this.vi != null) {
            return this.vi.D(sFGUID);
        }
        return sFGUID.equals(this.vq);
    }

    public bga iH() {
        return null;
    }

    public final void iI() {
        this.vP = true;
    }

    public final boolean iJ() {
        if (this.vP) {
            return false;
        }
        if (this.vi != null) {
            return this.vi.iJ();
        }
        if (this.vy) {
            return false;
        }
        if (this.iK()) {
            return false;
        }
        bga bga2 = this.iH();
        if (bga2 == null || bga2.LI().aYG() != 1) {
            // empty if block
        }
        return true;
    }

    public final boolean IK() {
        if (this.vP) {
            return false;
        }
        return !this.vy;
    }

    public final boolean iK() {
        return this.vq != null;
    }

    @Override
    public void a(SFVector3 sFVector3, jei jei2) {
        this.vk = sFVector3;
        this.vl = jei2;
        this.vm = true;
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }

    @Override
    public void a(mq mq2) {
        this.vL.add(mq2);
    }

    public final boolean iL() {
        return !this.vL.isEmpty();
    }

    public int iM() {
        return this.vL.size();
    }

    public void iN() {
        this.vL.clear();
    }

    public mq aV(int n2) {
        assert (n2 < this.vL.size());
        return (mq)this.vL.get(n2);
    }

    public boolean iO() {
        return false;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.isServerObject()) {
            if (this.vM != null) {
                this.vM.doTick(sFGameTime);
            }
            return;
        }
        if (this.vJ) {
            this.vH = sFGameTime.TotalTime;
            this.vJ = false;
        }
        this.jq();
        if (this.vv != null && (int)sFGameTime.TotalTime % 2 == 0) {
            this.iQ();
        }
    }

    protected void iP() {
        if (this.vv != null && (int)this.MessageDelegator.yx().TotalTime % 2 == 0) {
            this.iQ();
        }
    }

    protected void iQ() {
        if (!this.isServerObject()) {
            return;
        }
        if (this.vv == null) {
            return;
        }
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.V = false;
        clc2.awP = false;
        clc2.jse = false;
        clc2.ada = this.getGUID();
        clc2.RelationGUID = this.vv;
        clc2.amv = this.vv;
        clc2.amw = this.vv;
        clc2.dIO = 512;
        this.MessageDelegator.a(clc2);
    }

    public final SFGUID iR() {
        assert (this.Initialized);
        assert (this.lf > 0);
        return bvd.i(this.GUID, this.lf);
    }

    @Override
    public void initialize() {
        if (!this.isServerObject()) {
            this.vL = kvs.Il(20);
        } else {
            dsy dsy2 = this.aup().js(1328);
            if (dsy2 != null && dsy2 instanceof eme) {
                eme eme2 = (eme)dsy2;
                this.vQ = eme2.getStringValue();
            }
        }
        super.initialize();
    }

    protected void iS() {
        if (this.vQ == null) {
            return;
        }
        dsy dsy2 = this.aup().js(1328);
        if (dsy2 != null && dsy2 instanceof eme) {
            eme eme2 = (eme)dsy2;
            eme2.ib(this.vQ);
        }
    }

    private void a(aem aem2) {
        if (this.vQ == null) {
            return;
        }
        if (this.vq == null) {
            return;
        }
        if (aem2.cD() == null) {
            return;
        }
        if (aem2.us() == null || aem2.ut() == null) {
            return;
        }
        if (!this.vq.equals(aem2.cD())) {
            return;
        }
        String string = this.vQ + " (" + aem2.us() + " " + aem2.ut() + ")";
        this.kg(string);
    }

    protected void iT() {
        assert (this.vq != null);
        if (this.vq == null) {
            return;
        }
        SFGUID sFGUID = bvd.dO(this.vq);
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        this.MessageDelegator.w(gmi2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.vM != null) {
            this.vM.cleanUp();
        }
    }

    public void a(lug lug2) {
        assert (!this.vR.contains(lug2));
        this.vR.add(lug2);
    }

    public void b(lug lug2) {
        assert (this.vR.contains(lug2));
        this.vR.remove(lug2);
    }

    public SFGUID bR() {
        return this.eQ;
    }

    public void j(SFGUID sFGUID) {
        this.eQ = sFGUID;
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        if (this.vi == null) {
            return;
        }
        this.vi.a(sFGUID, sFGUID2, sFGUID3, sFGUID4);
    }

    public void E(SFGUID sFGUID) {
        if (this.vi == null) {
            return;
        }
        this.vi.E(sFGUID);
    }

    public final void b(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        if (this.vi == null) {
            return;
        }
        this.vi.b(sFGUID, sFGUID2, sFGUID3, sFGUID4);
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, jei jei2, bdf bdf2) {
        this.RelationGUID = sFGUID;
        this.gO = sFGUID2;
        this.vj = sFGUID3;
        this.ve = sFVector3;
        this.vf = jei2;
        if (this.br() == lft.ldb && bdf2.Jv() instanceof grm) {
            this.aiC = (grm)bdf2.Jv();
        }
    }

    public SFGUID iU() {
        return this.vd;
    }

    public void F(SFGUID sFGUID) {
        this.vd = sFGUID;
    }

    public void G(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public SFVector3 iV() {
        return this.ve;
    }

    public void m(SFVector3 sFVector3) {
        this.ve = sFVector3;
    }

    public jei iW() {
        return this.vf;
    }

    public void a(jei jei2) {
        this.vf = jei2;
    }

    public void iX() {
        assert (this.bu().isReadyToRun());
        assert (this.iU() != null);
        assert (this.bu().Jr() != null);
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.DeltaPos = this.iV();
        lcu2.DeltaRot = this.iW();
        lcu2.amv = this.iU();
        lcu2.amw = this.bu().Jr();
        lcu2.ada = this.getGUID();
        lcu2.V = true;
        lcu2.awP = true;
        lcu2.RelationGUID = this.iU();
        lcu2.dIO = 64;
        this.vg = lcu2.getGUID();
        this.MessageDelegator.a(lcu2);
        mq mq2 = new mq(-1, this.bu().getPosition(), this.bu().getRotation(), true);
        this.a(mq2, true);
    }

    public void a(mq mq2, boolean bl2) {
        jei jei2 = mq2.jJ();
        SFVector3 sFVector3 = jei2.cx(this.iV());
        sFVector3.add(mq2.jH());
        jei jei3 = new jei(this.iW());
        jei3.P(jei2);
        this.bu().Q(sFVector3);
        this.bu().m(jei3);
        if (bl2) {
            mq mq3 = new mq(mq2.vS, sFVector3, jei3, mq2.vT);
            this.b(mq3);
        }
    }

    protected void b(mq mq2) {
        if (this.iG() == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        hsu hsu2 = (hsu)this.MessageDelegator.a(20484, this.getGUID(), this.iG());
        hsu2.aQa = mq2;
        this.MessageDelegator.d(hsu2);
    }

    public void iY() {
        if (!this.bu().isReadyToRun()) {
            return;
        }
        if (this.jh() == null) {
            return;
        }
        assert (this.bu().isReadyToRun());
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.DeltaPos = this.iV();
        clc2.DeltaRot = this.iW();
        clc2.amv = this.iU();
        clc2.amw = this.bu().Jr();
        clc2.ada = this.getGUID();
        clc2.V = false;
        clc2.awP = false;
        clc2.jse = false;
        clc2.RelationGUID = this.jh();
        clc2.dIO = 1;
        this.MessageDelegator.a(clc2);
        this.ja();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 16897: {
                this.a((aiu)sFMessageBase);
                break;
            }
            case 1039: {
                if (this.vi == null) break;
                this.vi.receiveMessage(sFMessageBase);
                break;
            }
            case 5640: {
                this.a((kzp)sFMessageBase);
                break;
            }
            case 1038: {
                this.a((tp)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 27649: {
                this.a((mba)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 768: {
                if (sFResponseBase.gJ().equals(this.vg)) {
                    gbx gbx2 = (gbx)sFResponseBase;
                    assert (gbx2.getResult() == 0);
                    this.RelationGUID = gbx2.Jr();
                    this.iZ();
                    break;
                }
                super.receiveResponse(sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void iZ() {
        assert (this.vh == null);
        this.L(this.MessageDelegator.DT());
        kgi kgi2 = (kgi)this.MessageDelegator.a(775, this.getGUID(), bvd.cVY);
        kgi2.bh(this.jw());
        kgi2.bi(this.bu().getGUID());
        kgi2.b(false);
        kgi2.E(true);
        kgi2.sA(65);
        kgi2.setCollider(true);
        kgi2.RelationType = 1282;
        kgi2.setDeltaPos(this.iV());
        kgi2.setDeltaRot(this.iW());
        kgi2.G(this.jx());
        this.MessageDelegator.w(kgi2);
    }

    private void ja() {
        bvf bvf2 = (bvf)this.MessageDelegator.a(770, this.getGUID(), bvd.cVY);
        bvf2.RelationType = 1282;
        bvf2.RelationGUID = this.jx();
        this.MessageDelegator.w(bvf2);
        this.L(null);
    }

    public mp jb() {
        return this.vi;
    }

    public void a(mp mp2) {
        this.vi = mp2;
    }

    public void jc() {
        this.H(this.bu().getGUID());
    }

    public void jd() {
        this.I(this.bu().getGUID());
    }

    public void H(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = bvd.i(bvd.cVY, sFGUID.getNodeID());
        lcv lcv2 = (lcv)this.MessageDelegator.a(21249, this.getGUID(), sFGUID2);
        lcv2.RV = 2;
        lcv2.bT = sFGUID;
        int[] nArray = new int[]{2, 3, 5};
        lcv2.kVe = nArray;
        this.MessageDelegator.w(lcv2);
    }

    public void I(SFGUID sFGUID) {
        SFGUID sFGUID2 = bvd.i(bvd.cVY, sFGUID.getNodeID());
        lcv lcv2 = (lcv)this.MessageDelegator.a(21249, this.getGUID(), sFGUID2);
        lcv2.RV = 3;
        lcv2.bT = sFGUID;
        int[] nArray = new int[]{2, 3, 5};
        lcv2.kVe = nArray;
        this.MessageDelegator.w(lcv2);
    }

    private final SFGUID j(int n2, int n3) {
        return bvd.f(bvd.cUM, n2, n3);
    }

    public void b(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.j(sFGUID2.getNodeID(), this.vq.getObjectSpaceGUID());
        inw inw2 = (inw)this.MessageDelegator.a(21765, this.getGUID(), bvd.cVZ);
        inw2.RV = 2;
        inw2.bT = sFGUID;
        inw2.mv = sFGUID3;
        int[] nArray = new int[]{2, 3, 5};
        inw2.iZM = nArray;
        this.MessageDelegator.w(inw2);
    }

    public void c(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.j(sFGUID2.getNodeID(), this.vq.getObjectSpaceGUID());
        inw inw2 = (inw)this.MessageDelegator.a(21765, this.getGUID(), bvd.cVZ);
        inw2.RV = 1;
        inw2.bT = sFGUID;
        inw2.mv = sFGUID3;
        int[] nArray = new int[]{2, 3, 5};
        inw2.iZM = nArray;
        this.MessageDelegator.w(inw2);
    }

    public void d(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.j(sFGUID2.getNodeID(), this.vq.getObjectSpaceGUID());
        inw inw2 = (inw)this.MessageDelegator.a(21765, this.getGUID(), bvd.cVZ);
        inw2.RV = 1;
        inw2.bT = sFGUID;
        inw2.mv = sFGUID3;
        int[] nArray = new int[]{7};
        inw2.iZM = nArray;
        this.MessageDelegator.w(inw2);
    }

    public void e(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.j(sFGUID2.getNodeID(), this.vq.getObjectSpaceGUID());
        inw inw2 = (inw)this.MessageDelegator.a(21765, this.getGUID(), bvd.cVZ);
        inw2.RV = 2;
        inw2.bT = sFGUID;
        inw2.mv = sFGUID3;
        int[] nArray = new int[]{7};
        inw2.iZM = nArray;
        this.MessageDelegator.w(inw2);
    }

    public void f(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.j(sFGUID2.getNodeID(), this.vq.getObjectSpaceGUID());
        inw inw2 = (inw)this.MessageDelegator.a(21765, this.getGUID(), bvd.cVZ);
        inw2.RV = 1;
        inw2.bT = sFGUID;
        inw2.mv = sFGUID3;
        int[] nArray = new int[]{7, 8, 5};
        inw2.iZM = nArray;
        this.MessageDelegator.w(inw2);
    }

    public void g(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.j(sFGUID2.getNodeID(), this.vq.getObjectSpaceGUID());
        inw inw2 = (inw)this.MessageDelegator.a(21765, this.getGUID(), bvd.cVZ);
        inw2.RV = 2;
        inw2.bT = sFGUID;
        inw2.mv = sFGUID3;
        int[] nArray = new int[]{7, 8, 5};
        inw2.iZM = nArray;
        this.MessageDelegator.w(inw2);
    }

    public void je() {
    }

    public void jf() {
    }

    public void n(SFVector3 sFVector3) {
    }

    public void a(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
    }

    public void o(SFVector3 sFVector3) {
    }

    public void jg() {
    }

    public void K(float f2) {
    }

    public SFGUID jh() {
        return this.RelationGUID;
    }

    public SFVector3 ji() {
        return this.vk;
    }

    public void p(SFVector3 sFVector3) {
        this.vk = sFVector3;
    }

    public jei jj() {
        return this.vl;
    }

    public void b(jei jei2) {
        this.vl = jei2;
    }

    public boolean jk() {
        return this.vm;
    }

    public void L(boolean bl2) {
        this.vm = bl2;
    }

    public SFVector3 jl() {
        return this.vn;
    }

    public void q(SFVector3 sFVector3) {
        this.vn = sFVector3;
    }

    public float jm() {
        return this.vo;
    }

    public void L(float f2) {
        this.vo = f2;
    }

    public jei jn() {
        return this.vp;
    }

    public void c(jei jei2) {
        this.vp = jei2;
    }

    @Override
    public void a(efr efr2) {
        assert (this.ServerObject);
        if (efr2.getType() == 352) {
            if (this.vi != null) {
                this.vi.a(efr2);
            } else {
                super.a(efr2);
            }
            if (!this.vR.isEmpty()) {
                for (lug lug2 : this.vR) {
                    lug2.b(this);
                }
            }
        } else {
            super.a(efr2);
        }
    }

    @Override
    public void a(efr efr2, float f2) {
        if (this.ServerObject && efr2.getType() == 352) {
            if (this.vi != null) {
                this.vi.aup().l(efr2.getType(), efr2.OX());
            }
            if (!this.vR.isEmpty()) {
                for (lug lug2 : this.vR) {
                    lug2.a(this, efr2);
                }
            }
        }
        super.a(efr2, f2);
    }

    @Override
    protected void q() {
        super.q();
        ld ld2 = (ld)hsj.bwx().get(this.br());
        if (ld2 == null) {
            // empty if block
        }
        this.a(ld2);
        if (this.vN != null) {
            this.b(this.vN);
            this.vN = null;
        }
    }

    public void jo() {
        this.q();
    }

    @Override
    protected void a(int n2, boolean bl2, apm apm2) {
        if ((n2 & 0x100) > 0) {
            apm2.aNQ = this.iG();
        }
        super.a(n2, bl2, apm2);
    }

    private void a(aiu aiu2) {
        boolean bl2 = false;
        if (aiu2.rS) {
            if (aiu2.aAX == null) {
                return;
            }
            if (aiu2.aAY == null) {
                return;
            }
            if (aiu2.Ix == null) {
                return;
            }
            if (aiu2.bp == null) {
                return;
            }
            if (this.vq == null && !this.vy) {
                if (this.vP) {
                    bl2 = false;
                } else {
                    this.a(aiu2.Ix, aiu2.aAY, aiu2.bp, aiu2.aAX);
                    bl2 = true;
                }
            } else {
                bl2 = false;
            }
        } else {
            if (aiu2.Ix == null) {
                return;
            }
            if (this.vq != null && this.vq.equals(aiu2.Ix)) {
                this.E(aiu2.Ix);
                bl2 = true;
            } else {
                bl2 = false;
            }
        }
        this.a(aiu2.cC(), aiu2.rS, bl2);
    }

    protected void jp() {
        if (this.vq == null) {
            return;
        }
        this.J(this.vq);
        this.E(this.vq);
    }

    private void a(SFGUID sFGUID, boolean bl2, boolean bl3) {
        assert (sFGUID != null);
        lj lj2 = (lj)this.MessageDelegator.a(16898, this.GUID, sFGUID);
        lj2.rS = bl2;
        lj2.fm = bl3;
        this.MessageDelegator.w(lj2);
    }

    protected void J(SFGUID sFGUID) {
        assert (sFGUID != null);
        jvz jvz2 = (jvz)this.MessageDelegator.a(16899, this.GUID, sFGUID);
        this.MessageDelegator.w(jvz2);
    }

    protected void M(float f2) {
        if (!this.aup().jr(352)) {
            return;
        }
        float f3 = f2 * this.aup().ps(352);
        this.aup().j(352, f3);
    }

    protected void jq() {
        if (this.vy) {
            return;
        }
        if (this.aup().jr(352)) {
            this.jr();
            this.js();
            this.jt();
        }
    }

    private void jr() {
        if (!this.vz || this.vB) {
            return;
        }
        if (this.vC == 0.0f) {
            return;
        }
        if (this.vE + this.vG > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        this.vE = this.MessageDelegator.yx().TotalTime;
        if (this.aup().jt(352).OX() >= this.aup().ps(352)) {
            return;
        }
        this.M(this.vC);
    }

    private void js() {
        if (!this.vB) {
            if (!this.vA) {
                return;
            }
            if (this.vD == 0.0f) {
                return;
            }
        }
        if (this.vF + this.vG > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        this.vF = this.MessageDelegator.yx().TotalTime;
        this.M(-this.vD);
    }

    private void jt() {
        if (this.vB) {
            return;
        }
        if (this.iK()) {
            return;
        }
        if (this.vA) {
            return;
        }
        if (this.vI < 0.0) {
            return;
        }
        if (this.vH + this.vI < this.MessageDelegator.yx().TotalTime) {
            if (this.vz) {
                this.vz = false;
            }
            this.vA = true;
        }
    }

    protected final void a(SFGUID sFGUID, mq mq2) {
        assert (sFGUID != null);
        assert (mq2 != null);
        SFGUID sFGUID2 = bvd.cVY;
        if (sFGUID.getNodeID() != this.GUID.getNodeID()) {
            sFGUID2 = bvd.i(bvd.cVY, sFGUID.getNodeID());
        }
        aqz aqz2 = (aqz)this.MessageDelegator.a(12041, sFGUID, sFGUID2);
        aqz2.RV = 4;
        aqz2.aQa = mq2;
        this.MessageDelegator.w(aqz2);
    }

    protected void ju() {
        if (this.vB) {
            return;
        }
        if (this.vA) {
            this.vA = false;
        }
        this.iT();
    }

    protected void jv() {
        this.vH = this.MessageDelegator.yx().TotalTime;
        this.iS();
    }

    public void a(int n2, boolean bl2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setSourceObjectGUID(null);
        gmp2.setTargetObjectGUID(null);
        gmp2.setSourceRotation(this.bu().getRotation());
        gmp2.setTargetPosition(this.bu().getPosition());
        gmp2.wC(4);
        this.MessageDelegator.w(gmp2);
    }

    public void a(int n2, SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, jei jei2, SFVector3 sFVector32) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setSourceObjectGUID(sFGUID2);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.setTargetPosition(sFVector3);
        gmp2.setSourcePosition(sFVector32);
        gmp2.setSourceRotation(jei2);
        gmp2.wC(6);
        this.MessageDelegator.w(gmp2);
    }

    public void b(int n2, SFVector3 sFVector3, jei jei2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setSourceObjectGUID(null);
        gmp2.setTargetObjectGUID(null);
        gmp2.setSourceRotation(jei2);
        if (jei2 != null) {
            gmp2.wC(4);
        }
        gmp2.setTargetPosition(sFVector3);
        this.MessageDelegator.w(gmp2);
    }

    public void a(drx drx2, SFVector3 sFVector3, SFVector3 sFVector32) {
    }

    public void b(mp mp2) {
    }

    public void c(mp mp2) {
    }

    public void d(mp mp2) {
    }

    public void e(mp mp2) {
    }

    public void a(drx drx2, SFVector3 sFVector3, jei jei2) {
    }

    public void a(drx drx2) {
    }

    public SFGUID jw() {
        return this.vc;
    }

    public void K(SFGUID sFGUID) {
        this.vc = sFGUID;
    }

    public SFGUID jx() {
        return this.vh;
    }

    public void L(SFGUID sFGUID) {
        this.vh = sFGUID;
    }

    public SFGUID jy() {
        return this.vx;
    }

    public void M(SFGUID sFGUID) {
        this.vx = sFGUID;
    }

    public final SFGUID jz() {
        return this.vs;
    }

    public void N(SFGUID sFGUID) {
        this.vs = sFGUID;
    }

    protected final void jA() {
        assert (this.vq != null);
        SFGUID sFGUID = bvd.dO(this.vq);
        dvs dvs2 = (dvs)this.MessageDelegator.a(11050, this.GUID, sFGUID);
        if (this.vy) {
            dvs2.eHU = true;
        }
        this.MessageDelegator.w(dvs2);
    }

    public SFGUID jB() {
        return this.vu;
    }

    public void O(SFGUID sFGUID) {
        this.vu = sFGUID;
    }

    public SFGUID jC() {
        return this.vt;
    }

    public void P(SFGUID sFGUID) {
        this.vt = sFGUID;
    }

    protected void a(SFGUID sFGUID, String string) {
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        assert (adf2 != null);
        adf2.dh(1);
        if (this.ServerObject) {
            adf2.di(8);
        } else {
            adf2.di(2);
        }
        adf2.c(sFGUID);
        adf2.aH(true);
        adf2.bt(string);
        adf2.setObjectType(-1);
        adf2.bD("");
        adf2.bC("");
        adf2.i(this.GUID);
        adf2.setPosition(this.bu().getPosition());
        assert (this.bu().getRotation().bOY());
        adf2.setRotation(this.bu().getRotation());
        this.MessageDelegator.a(adf2);
    }

    protected void a(SFGUID sFGUID, SFVector3 sFVector3, jei jei2) {
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.awP = true;
        lcu2.jse = false;
        lcu2.amv = this.isServerObject() ? this.bu().Jr() : this.bu().getGUID();
        lcu2.amw = sFGUID;
        if (this.isServerObject()) {
            lcu2.V = true;
            lcu2.RelationGUID = this.bu().Jr();
        } else {
            lcu2.V = false;
            lcu2.RelationGUID = this.MessageDelegator.DT();
        }
        lcu2.dIO = 64;
        lcu2.DeltaPos = sFVector3;
        lcu2.DeltaRot = jei2;
        lcu2.ada = this.GUID;
        this.MessageDelegator.a(lcu2);
    }

    protected void Q(SFGUID sFGUID) {
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.mP(false);
        dyu2.ey(false);
        dyu2.i(this.GUID);
        dyu2.c(sFGUID);
        dyu2.eE(dyu.aMk);
        this.MessageDelegator.a(dyu2);
    }

    protected void R(SFGUID sFGUID) {
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.ada = this.GUID;
        clc2.amv = SFGUID.DUMMY_GUID;
        clc2.amw = SFGUID.DUMMY_GUID;
        clc2.V = false;
        clc2.awP = false;
        clc2.jse = false;
        clc2.RelationGUID = sFGUID;
        clc2.dIO = 1;
        this.MessageDelegator.a(clc2);
    }

    protected void a(SFGUID sFGUID, boolean bl2) {
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.i(this.GUID);
        igp2.c(sFGUID);
        igp2.Cn(1);
        igp2.setCollider(bl2);
        this.MessageDelegator.a(igp2);
    }

    public final boolean jD() {
        return this.iJ();
    }

    private void a(tp tp2) {
        if (this.bu() == null) {
            this.vN = tp2;
            return;
        }
        this.b(tp2);
    }

    private void b(tp tp2) {
        if (this.vO == null) {
            // empty if block
        }
        assert (this.bu() != null);
        assert (this.vO != null);
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        int n5 = -1;
        if (tp2.EndPosition.y > tp2.StartPosition.y) {
            n2 = this.vO.hv();
            n3 = this.vO.hy();
            n4 = this.vO.ht();
            n5 = this.vO.hz();
        } else {
            n2 = this.vO.hu();
            n3 = this.vO.hx();
            n4 = this.vO.hC();
            n5 = this.vO.hA();
        }
        if (this.vM != null) {
            this.vM.cleanUp();
        }
        this.vM = new bvi();
        this.vM.setServerObject(false);
        this.vM.dM(false);
        this.vM.b(this.bu());
        this.vM.setMessageDelegator(this.MessageDelegator);
        this.vM.P(tp2.Duration);
        this.vM.Z(tp2.StartPosition);
        this.vM.p(tp2.QX);
        this.vM.aa(tp2.EndPosition);
        this.vM.q(tp2.QY);
        this.vM.setStartTime(tp2.StartTime);
        this.vM.c(n2, n3, n4, n5);
        this.vM.a("AttachPoint_Structure Spawn 01", 20, "AttachPoint_Structure Big Spawn 01", 10);
        this.vM.initialize();
    }

    private void a(kzp kzp2) {
        auu auu2 = (auu)this.MessageDelegator.a(5641, this.getGUID(), kzp2.cC());
        this.MessageDelegator.a(kzp2, auu2);
        if (kzp2.kRf && this.vq == null) {
            auu2.as(this.vr);
        } else {
            auu2.as(this.vq);
        }
        this.MessageDelegator.w(auu2);
    }

    public ld jE() {
        return this.vO;
    }

    public void a(ld ld2) {
        this.vO = ld2;
    }

    public final boolean jF() {
        return this.vy;
    }

    public SFGUID jG() {
        return this.vK;
    }

    public void S(SFGUID sFGUID) {
        this.vK = sFGUID;
    }

    private void a(mba mba2) {
        may may2 = (may)this.MessageDelegator.a(27650, this.GUID, mba2.cC());
        if (this.vi != null) {
            may2.Mt(this.vi.br());
            may2.ng(this.vi.getGUID());
            may2.nh(this.vi.cp());
        } else if (this.aiC != null) {
            may2.ng(this.aiC.getGUID());
            may2.nh(this.aiC.cp());
            may2.Mt(this.aiC.br());
        } else {
            may2.Mt(this.br());
            may2.ng(this.getGUID());
            may2.nh(this.cp());
        }
        this.MessageDelegator.w(may2);
    }
}

