// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class feg
extends bni {
    private List fYp = kvs.Il((int)50);
    private List fYq = kvs.Il((int)6);
    private mp fYr = null;
    private gmq fYt = new gmq();
    private List fYu = kvs.Il((int)2);
    private lug aCz = null;
    private int bu = -1;
    private int fYw = 0;
    private int fYy = 0;
    private int fYz = 0;
    private SFVector3 fYA = null;
    private jei fYB = null;
    private double fYC = 0.0;
    private float fYD = 0.0f;
    private float fYE = 0.0f;
    private jei fYF = null;
    private SFVector3 fYG = null;
    private jei fYH = null;
    private SFVector3 fYI = null;
    private int acs = 0;
    private aoy aCw = null;
    private mcg lIQ = null;
    private final List lIR = kvs.cgy();
    private bcj fYv;
    private mbv lIS;

    public feg() {
        super(true);
        this.iE();
        this.aCw = new aoy((gcu)((Object)this));
    }

    public th IL() {
        if (this.fYv == null) {
            return null;
        }
        return this.fYv.IL();
    }

    public th cwD() {
        if (this.fYv == null) {
            return null;
        }
        return this.fYv.cwD();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (!lft.Mw(this.br())) {
            return;
        }
        this.fYv = new bcj(this);
        this.fYv.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.fYv);
        if (lft.cB(this.br(), lft.laZ)) {
            this.lIS = new mbv(this, this.MessageDelegator.yx());
            this.lIS.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.lIS);
        }
        if (lft.cB(this.br(), lft.lKw)) {
            this.cwk();
        }
    }

    private void cwk() {
        if (this.bu() == null) {
            assert (false) : "MeshObject is NULL.";
            return;
        }
        Map map2 = ezk.iG((String)this.bu().getFileName());
        if (map2 == null) {
            return;
        }
        String[] stringArray = ezk.aLb();
        if (stringArray == null) {
            assert (false);
            return;
        }
        int n = ezk.iF((String)"AttachPoint_Depth Charge 01");
        if (n <= 0) {
            return;
        }
        for (int i = 0; i < 20; ++i) {
            dqc dqc2 = (dqc)map2.get(stringArray[n + i]);
            if (dqc2 == null) continue;
            this.lIR.add(dqc2);
        }
        if (!this.lIR.isEmpty()) {
            this.lIQ = new mcg(this);
            this.lIQ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.lIQ);
        }
    }

    private void a(mcb mcb2) {
        if (!this.IK()) {
            this.b(false, mcb2.cC(), 0);
            return;
        }
        if (this.bu() == null) {
            this.b(false, mcb2.cC(), 0);
            return;
        }
        if (this.fYv == null) {
            this.b(false, mcb2.cC(), 0);
            return;
        }
        if (!this.fYv.cwb()) {
            this.b(false, mcb2.cC(), 1);
            return;
        }
        if (this.lIR.isEmpty()) {
            this.b(false, mcb2.cC(), 0);
            return;
        }
        if (this.lIQ == null) {
            dkh.c((int)5, (String)"SFBoatServer", (String)"handleBoatFireDepthChargesMessage() Target harvester is invalid.");
            this.b(false, mcb2.cC(), 0);
            return;
        }
        this.lIQ.ad(mcb2.kT, mcb2.cC());
    }

    public final gsz iC() {
        return this.aCw;
    }

    protected void iE() {
        this.vB = false;
        this.vz = false;
        this.vA = false;
        this.vC = 0.0f;
        this.vD = 0.01f;
        this.vG = 10.0;
        this.vI = 43200.0;
    }

    public boolean aNA() {
        if (this.fYy != this.fYq.size()) {
            return false;
        }
        if (this.fYw != this.fYp.size()) {
            return false;
        }
        if (this.fYz != this.fYu.size()) {
            return false;
        }
        return this.fYr != null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 20482: {
                gbk gbk2 = (gbk)sFMessageBase;
                if (gbk2.aQa == null) {
                    return;
                }
                this.fYt.l(gbk2.aQa);
                break;
            }
            case 3075: 
            case 3077: {
                if (this.fYv == null) break;
                this.fYv.receiveMessage(sFMessageBase);
                break;
            }
            case 3080: {
                this.a((mcb)sFMessageBase);
                break;
            }
            case 1039: {
                assert (false) : "Shouldn't be used";
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void j(mq mq2) {
        if (this.fYr != null && this.fYr.bu() != null) {
            this.fYr.a(mq2, false);
        }
        if (this.fYv != null) {
            this.fYv.c(mq2);
        }
        for (guh guh2 : this.fYp) {
            if (guh2.bu() == null) continue;
            guh2.a(mq2, true);
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 768) {
            gbx gbx2 = (gbx)sFResponseBase;
            if (gbx2.gJ().equals((Object)this.vw)) {
                if (gbx2.getResult() == 0) {
                    this.vv = gbx2.Jr();
                    if (this.vt == null) {
                        this.aNC();
                    } else {
                        this.aNB();
                        this.H(this.vt);
                        this.iQ();
                    }
                } else {
                    assert (false) : "Error in relation!";
                    if (this.vq != null) {
                        this.J(this.vq);
                        this.E(this.vq);
                        return;
                    }
                }
                this.jA();
                this.vw = null;
                return;
            }
            super.receiveResponse(sFResponseBase);
        }
        super.receiveResponse(sFResponseBase);
    }

    private void aNB() {
        this.vx = this.MessageDelegator.DT();
        kgi kgi2 = (kgi)this.MessageDelegator.a(775, this.getGUID(), bvd.cVY);
        kgi2.bh(this.bu().getGUID());
        kgi2.bi(this.vt);
        kgi2.b(false);
        kgi2.E(true);
        kgi2.sA(65);
        kgi2.RelationType = 1282;
        kgi2.setCollider(true);
        kgi2.setDeltaPos(this.aNL());
        kgi2.setDeltaRot(this.aNM());
        kgi2.G(this.vx);
        this.MessageDelegator.w((SFMessageBase)kgi2);
    }

    private void aNC() {
        if (this.vx == null) {
            return;
        }
        bvf bvf2 = (bvf)this.MessageDelegator.a(770, this.getGUID(), bvd.cVY);
        bvf2.RelationType = 1282;
        bvf2.RelationGUID = this.vx;
        this.MessageDelegator.w((SFMessageBase)bvf2);
        this.vx = null;
    }

    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        mq mq2 = this.fYt.Q(sFGameTime);
        if (mq2 != null) {
            if (this.bu() != null) {
                SFVector3 sFVector3 = mq2.jH();
                this.bu().k(sFVector3, mq2.jJ());
                if (this.iG() == null) {
                    this.a(this.cp(), mq2);
                }
            }
            this.j(mq2);
        }
        if (this.fYv != null) {
            this.fYv.doTick(sFGameTime);
        }
        this.aCw.doTick(sFGameTime);
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        assert (sFGUID != null);
        this.d(sFGUID, sFGUID3, sFGUID4, sFGUID2);
        this.fYt.start();
        this.vK = bvd.dO((SFGUID)sFGUID);
        this.ju();
    }

    public void E(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (sFGUID.equals((Object)this.vq));
        this.jA();
        this.jv();
        this.aND();
        this.fYt.stop();
        DfBoatControls.stopped(this);
    }

    private void d(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.vq = sFGUID;
        this.vs = sFGUID4;
        this.vt = sFGUID2;
        this.vu = sFGUID3;
        this.aNE();
        assert (this.getGUID() != null);
        fpr fpr2 = (fpr)this.MessageDelegator.a(5121, this.getGUID(), sFGUID);
        fpr2.cPO = 8;
        fpr2.fw = 1;
        fpr2.fv = this.getGUID();
        fpr2.cBh = this.bu().getGUID();
        fpr2.cBi = this.br();
        fpr2.cBj = 0;
        this.MessageDelegator.w((SFMessageBase)fpr2);
        this.c(this.bu().getGUID(), sFGUID4);
        if (hip.bqA()) {
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.Cn(1);
            igp2.i(this.GUID);
            igp2.c(this.bu().Jr());
            igp2.setCollider(false);
            this.MessageDelegator.a((jad)igp2);
        }
    }

    private void aND() {
        this.b(this.bu().getGUID(), this.vs);
        this.I(this.vt);
        this.gL(this.vu);
        assert (this.getGUID() != null);
        fpr fpr2 = (fpr)this.MessageDelegator.a(5121, this.getGUID(), this.vq);
        fpr2.cPO = 9;
        fpr2.fv = this.getGUID();
        this.MessageDelegator.w((SFMessageBase)fpr2);
        this.vq = null;
        this.vs = null;
        this.vt = null;
        this.vu = null;
        this.vv = null;
        if (hip.bqA()) {
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.Cn(1);
            igp2.i(this.GUID);
            igp2.c(this.bu().Jr());
            igp2.setCollider(true);
            this.MessageDelegator.a((jad)igp2);
        }
    }

    private void aNE() {
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.DeltaPos = this.aNL();
        lcu2.DeltaRot = this.aNM();
        lcu2.amv = this.bu().Jr();
        lcu2.amw = this.vu;
        lcu2.ada = this.getGUID();
        lcu2.V = true;
        lcu2.awP = true;
        lcu2.fWp = true;
        lcu2.RelationGUID = this.bu().Jr();
        lcu2.dIO = 64;
        this.vw = lcu2.getGUID();
        this.MessageDelegator.a((jad)lcu2);
    }

    private void gL(SFGUID sFGUID) {
        if (this.vv == null) {
            return;
        }
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.DeltaPos = this.aNL();
        clc2.DeltaRot = this.aNM();
        clc2.amv = this.bu().Jr();
        clc2.amw = sFGUID;
        clc2.ada = this.getGUID();
        clc2.V = true;
        clc2.awP = true;
        clc2.RelationGUID = this.vv;
        clc2.dIO = 1;
        this.MessageDelegator.a((jad)clc2);
        this.vv = null;
        this.aNC();
    }

    public void a(efr efr2) {
        if (efr2.getType() == 352) {
            if (this.vy) {
                return;
            }
            this.aNG();
        }
        super.a(efr2);
    }

    public void aNF() {
        this.vy = true;
        super.jp();
    }

    private void aNG() {
        this.vy = true;
        fsm fsm2 = (fsm)this.aCw.bjm();
        if (fsm2 != null) {
            this.aCw.a(5, fsm2);
        }
        super.jp();
        assert (this.aCz != null);
        this.aCz.b((gcu)((Object)this));
    }

    public void a(efr efr2, float f) {
        assert (this.ServerObject);
        if (efr2.getType() == 352) {
            // empty if block
        }
        if (this.aCz != null) {
            this.aCz.a((gcu)((Object)this), efr2);
        }
        super.a(efr2, f);
    }

    public void aNH() {
    }

    public void aNI() {
        for (aje aje2 : this.fYp) {
            aje2.iY();
            aje2.be(true);
            this.MessageDelegator.bv(aje2.getGUID());
        }
        this.fYp.clear();
        if (this.fYr != null) {
            this.fYr.iY();
            this.MessageDelegator.bv(this.fYr.getGUID());
        }
        for (aje aje2 : this.fYq) {
            aje2.iY();
            this.MessageDelegator.bv(aje2.getGUID());
        }
        this.fYq.clear();
        for (aje aje2 : this.fYu) {
            aje2.iY();
            this.MessageDelegator.bv(aje2.getGUID());
        }
        this.fYu.clear();
        if (this.fYv != null) {
            this.fYv.removeAll();
            this.MessageDelegator.bv(this.fYv.getGUID());
        }
        if (this.lIS != null) {
            this.MessageDelegator.bv(this.lIS.getGUID());
        }
        if (this.lIQ != null) {
            this.lIQ.reset();
            this.MessageDelegator.bv(this.lIQ.getGUID());
        }
        this.fYr = null;
    }

    public void b(boolean bl, SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        afw afw2 = (afw)this.MessageDelegator.a(3081, this.getGUID(), sFGUID);
        afw2.fm = bl;
        afw2.TQ = n;
        this.MessageDelegator.w((SFMessageBase)afw2);
    }

    public void b(guh guh2) {
        this.fYp.add(guh2);
    }

    public void g(mp mp2) {
        this.fYq.add(mp2);
    }

    public void h(mp mp2) {
        this.fYu.add(mp2);
    }

    public int aNJ() {
        return this.fYw;
    }

    public void sO(int n) {
        this.fYw = n;
    }

    public int ac() {
        return this.bu;
    }

    public void j(int n) {
        this.bu = n;
    }

    public mp aNK() {
        return this.fYr;
    }

    public void i(mp mp2) {
        this.fYr = mp2;
    }

    public SFVector3 aNL() {
        return this.fYA;
    }

    public void ba(SFVector3 sFVector3) {
        this.fYA = new SFVector3(sFVector3);
    }

    public jei aNM() {
        return this.fYB;
    }

    public void B(jei jei2) {
        this.fYB = jei2;
    }

    public double aNN() {
        return this.fYC;
    }

    public void aw(double d) {
        this.fYC = d;
    }

    @Override
    public void a(ijq ijq2) {
        super.a(ijq2);
    }

    public List aNO() {
        return this.fYp;
    }

    public float aNP() {
        return this.fYE;
    }

    public void gd(float f) {
        this.fYE = f;
    }

    public float aNQ() {
        return this.fYD;
    }

    public void ge(float f) {
        this.fYD = f;
    }

    public jei aNR() {
        return this.fYF;
    }

    public void C(jei jei2) {
        this.fYF = jei2;
    }

    public SFVector3 aNS() {
        return this.fYG;
    }

    public void bb(SFVector3 sFVector3) {
        this.fYG = sFVector3;
    }

    public SFVector3 aNT() {
        return this.fYI;
    }

    public void bc(SFVector3 sFVector3) {
        this.fYI = sFVector3;
    }

    public jei aNU() {
        return this.fYH;
    }

    public void D(jei jei2) {
        this.fYH = jei2;
    }

    public int Xx() {
        return this.acs;
    }

    public void jK(int n) {
        this.acs = n;
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    public void xq() {
        assert (this.Tc() != null);
        if (this.Tc().buV() > 0) {
            this.a(this.Tc().buV(), true);
        }
    }

    public void aNV() {
        assert (this.Tc() != null);
        if (this.Tc().bFo() > 0) {
            this.a(this.Tc().bFo(), true);
        }
    }

    public int aNW() {
        return this.fYy;
    }

    public void sP(int n) {
        this.fYy = n;
    }

    public int aNX() {
        return this.fYz;
    }

    public void sQ(int n) {
        this.fYz = n;
    }

    public final List cwl() {
        return this.lIR;
    }
}

