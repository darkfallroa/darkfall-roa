// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ihj
extends jnb {
    private lug aCz = null;
    private int bu = -1;
    private List fYp = kvs.Il(20);
    private List iSj = kvs.Il(5);
    private guh iSk = null;
    private gmq fYt = new gmq();
    private int fYw = 0;
    private int iSl = 0;
    private double aCA = 0.0;
    private SFVector3 fYA = null;
    private jei fYB = null;
    private boolean iSm = false;
    private double iSn = 0.0;
    private static final float iSo = -0.05f;
    private static final float iSp = -0.1f;
    private static final float iSq = -0.5f;
    private int aLk = 1;
    private double iSr = 0.0;
    private aoy aCw = null;

    public ihj() {
        super(true);
        this.iE();
        this.aCw = new aoy(this);
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    @Override
    protected void iE() {
        this.vB = false;
        this.vz = true;
        this.vA = false;
        this.vC = 0.0f;
        this.vD = 0.01f;
        this.vG = 2.0;
        this.vI = 43200.0;
    }

    @Override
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
        this.bEG();
        this.aCw.doTick(sFGameTime);
    }

    private void bEG() {
        if (this.aLk == 1) {
            return;
        }
        if (this.iSr + 1.0 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        float f2 = 0.0f;
        switch (this.aLk) {
            case 2: {
                f2 = -0.05f;
                break;
            }
            case 3: {
                f2 = -0.1f;
                break;
            }
            case 4: {
                f2 = -0.5f;
                break;
            }
            default: {
                f2 = -0.5f;
            }
        }
        this.iSr = this.MessageDelegator.yx().TotalTime;
        this.M(f2);
    }

    public int ac() {
        return this.bu;
    }

    public void j(int n2) {
        this.bu = n2;
    }

    public void b(guh guh2) {
        this.fYp.add(guh2);
    }

    public int aNJ() {
        return this.fYw;
    }

    public void sO(int n2) {
        this.fYw = n2;
    }

    public boolean bEH() {
        if (this.fYw != this.fYp.size()) {
            return false;
        }
        return this.iSl == this.iSj.size();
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
            case 1039: {
                assert (false) : "Shouldn't be used";
                break;
            }
            case 1040: {
                this.a((kpr)sFMessageBase);
                break;
            }
            case 8452: {
                jqs jqs2 = (jqs)sFMessageBase;
                this.a(jqs2);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kpr kpr2) {
        this.aLk = kpr2.aLk;
    }

    private void j(mq mq2) {
        for (guh guh2 : this.fYp) {
            if (guh2.bu() == null) continue;
            boolean bl2 = this.iSk != null && this.iSk.getGUID().equals(guh2.getGUID());
            guh2.a(mq2, !bl2);
        }
    }

    private void a(jqs jqs2) {
        if (this.iSk == null) {
            return;
        }
        this.iSk.receiveMessage(jqs2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        gbx gbx2;
        if (sFResponseBase.azW() == 768 && (gbx2 = (gbx)sFResponseBase).gJ().equals(this.vw)) {
            if (gbx2.getResult() == 0) {
                this.vv = gbx2.Jr();
                if (this.vt != null) {
                    this.bEI();
                    this.H(this.vt);
                    this.iP();
                    this.jA();
                } else {
                    this.jW(null);
                }
            } else {
                assert (false) : "Error in relation!";
                if (this.vq != null) {
                    this.J(this.vq);
                    this.E(this.vq);
                    return;
                }
            }
            this.vw = null;
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    public SFVector3 aNL() {
        return this.fYA;
    }

    public void ba(SFVector3 sFVector3) {
        this.fYA = sFVector3;
    }

    public jei aNM() {
        return this.fYB;
    }

    public void B(jei jei2) {
        this.fYB = jei2;
    }

    private void bEI() {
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
        this.MessageDelegator.w(kgi2);
    }

    private void bEJ() {
        if (this.vx == null) {
            return;
        }
        bvf bvf2 = (bvf)this.MessageDelegator.a(770, this.getGUID(), bvd.cVY);
        bvf2.RelationType = 1282;
        bvf2.RelationGUID = this.vx;
        this.MessageDelegator.w(bvf2);
        this.vx = null;
    }

    @Override
    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        assert (sFGUID != null);
        this.e(sFGUID, sFGUID3, sFGUID4, sFGUID2);
        this.fYt.start();
        this.vK = bvd.dO(sFGUID);
        this.ju();
    }

    @Override
    public void E(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (sFGUID.equals(this.vq));
        this.jA();
        this.jv();
        this.bEK();
        this.fYt.stop();
    }

    private void e(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.vq = sFGUID;
        this.vs = sFGUID4;
        this.vt = sFGUID2;
        this.vu = sFGUID3;
        this.bEL();
        assert (this.getGUID() != null);
        fpr fpr2 = (fpr)this.MessageDelegator.a(5121, this.getGUID(), sFGUID);
        fpr2.cPO = 8;
        fpr2.fw = 5;
        fpr2.fv = this.getGUID();
        fpr2.cBh = this.bu().getGUID();
        fpr2.cBi = this.br();
        fpr2.cBj = this.bEM() != null ? this.bEM().br() : 0;
        this.MessageDelegator.w(fpr2);
        this.c(this.bu().getGUID(), sFGUID4);
        if (this.iSk != null) {
            this.iSk.C(this.vq);
            this.iSk.N(this.vs);
            this.iSk.P(this.vt);
            this.iSk.O(this.vu);
        }
        if (hip.bqA()) {
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.Cn(1);
            igp2.i(this.GUID);
            igp2.c(this.bu().Jr());
            igp2.setCollider(false);
            this.MessageDelegator.a(igp2);
        }
    }

    private void bEK() {
        this.b(this.bu().getGUID(), this.vs);
        this.I(this.vt);
        this.jW(this.vu);
        assert (this.getGUID() != null);
        fpr fpr2 = (fpr)this.MessageDelegator.a(5121, this.getGUID(), this.vq);
        fpr2.cPO = 9;
        fpr2.fv = this.getGUID();
        this.MessageDelegator.w(fpr2);
        if (this.iSk != null) {
            this.iSk.bm(this.vq);
            this.iSk.C(null);
            this.iSk.N(null);
            this.iSk.P(null);
            this.iSk.O(null);
        }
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
            this.MessageDelegator.a(igp2);
        }
    }

    private void bEL() {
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
        this.MessageDelegator.a(lcu2);
    }

    private void jW(SFGUID sFGUID) {
        if (this.vv == null) {
            return;
        }
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.DeltaPos = this.aNL();
        clc2.DeltaRot = this.aNM();
        clc2.amv = this.getGUID();
        clc2.amw = this.getGUID();
        clc2.ada = this.getGUID();
        clc2.V = true;
        clc2.awP = true;
        clc2.RelationGUID = this.vv;
        clc2.dIO = 1;
        this.MessageDelegator.a(clc2);
        this.vv = null;
        this.bEJ();
    }

    public guh bEM() {
        return this.iSk;
    }

    public void c(guh guh2) {
        this.iSk = guh2;
    }

    @Override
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
        this.aCz.b(this);
    }

    @Override
    public void a(efr efr2, float f2) {
        assert (this.ServerObject);
        if (efr2.getType() == 352) {
            // empty if block
        }
        super.a(efr2, f2);
    }

    public void aNH() {
    }

    public void aNI() {
        for (mp mp2 : this.fYp) {
            mp2.iY();
            ((aje)mp2).be(true);
            this.MessageDelegator.bv(mp2.getGUID());
        }
        this.fYp.clear();
        for (mp mp2 : this.iSj) {
            mp2.iY();
            this.MessageDelegator.bv(mp2.getGUID());
        }
        this.iSj.clear();
    }

    public void xq() {
        assert (this.bSz() != null);
        if (this.jKO.buV() > 0) {
            this.a(this.jKO.buV(), false);
        }
    }

    public void aNV() {
        assert (this.bSz() != null);
        if (this.jKO.bvf() > 0) {
            this.a(this.jKO.bvf(), false);
        }
    }

    public List aNO() {
        return this.fYp;
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    public double xr() {
        return this.aCA;
    }

    public void A(double d2) {
        this.aCA = d2;
    }

    public int bEN() {
        return this.iSl;
    }

    public void CG(int n2) {
        this.iSl = n2;
    }

    public void k(mp mp2) {
        this.iSj.add(mp2);
    }
}

