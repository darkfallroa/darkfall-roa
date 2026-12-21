// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aje
extends guh {
    private mp aCv = null;
    private aoy aCw = null;
    private SFVector3 aCx = null;
    private jei aCy = null;
    private lug aCz = null;
    private double aCA = 0.0;
    private boolean aCB = false;
    private boolean aCC = false;
    private static int[] aCD = null;
    private static int[] aCE = null;

    public aje() {
        super(true);
        this.iE();
        this.aCw = new aoy(this);
        if (aCD == null) {
            aCD = new int[]{lft.kYb, lft.lde, lft.lcD, lft.lfb};
        }
        if (aCE == null) {
            aCE = new int[]{lft.lcZ};
        }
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
        this.vI = 10800.0;
    }

    @Override
    protected void q() {
        super.q();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
        this.rd();
        if (!this.jF() && this.iK()) {
            this.iP();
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
        dqc dqc2 = (dqc)map2.get("AttachPoint_Gun Shoot");
        assert (dqc2 != null);
        this.aCx = dqc2.kD();
        this.aCy = new jei(dqc2.getRotation());
        this.gRN = true;
    }

    private void e(jei jei2) {
        if (this.bu() == null) {
            return;
        }
        if (this.bu().getGUID() == null) {
            return;
        }
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.amv = this.iU();
        clc2.amw = this.bu().Jr();
        clc2.ada = this.getGUID();
        clc2.V = false;
        clc2.awP = false;
        clc2.jse = false;
        clc2.RelationGUID = this.jh();
        clc2.DeltaRot = jei2;
        clc2.DeltaPos = this.iV();
        clc2.ada = this.getGUID();
        clc2.dIO = 256;
        this.MessageDelegator.a(clc2);
        dac dac2 = (dac)this.MessageDelegator.a(12047, this.getGUID(), bvd.cVY);
        dac2.RelationGUID = this.jx();
        dac2.DeltaRot = jei2;
        dac2.RV = 5;
        dac2.ekm = 256;
        this.MessageDelegator.w(dac2);
    }

    public void g(SFVector3 sFVector3, jei jei2) {
        if (this.hGn == 0) {
            int n2 = this.hGq.akD();
            assert (n2 > 0);
            this.a(n2, false);
            return;
        }
        if (this.hGn > 0) {
            --this.hGn;
        }
        if (this.hGn == 0) {
            this.vB = true;
            this.vD *= 3.0f;
        }
        switch (this.hGq.akF()) {
            case 1: {
                this.j(sFVector3, jei2);
                break;
            }
            case 2: {
                this.i(sFVector3, jei2);
                break;
            }
            case 3: {
                this.h(sFVector3, jei2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void h(SFVector3 sFVector3, jei jei2) {
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        SFVector3 sFVector33 = new SFVector3(this.aCx);
        sFVector32.add(jei2.cx(sFVector33));
        SFVector3 sFVector34 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector35 = jei2.cx(sFVector34);
        sFVector35.normalize();
        sFVector35.normalize();
        kgq kgq2 = (kgq)this.MessageDelegator.a(9230, this.GUID, this.MessageDelegator.getGUID());
        kgq2.cwL = this.hGq.akJ();
        kgq2.SourcePosition = sFVector32;
        kgq2.Position = sFVector32;
        kgq2.Direction = sFVector35;
        kgq2.eS = this.hGq.bH();
        kgq2.SourceRotation = jei2;
        kgq2.Radius = this.hGq.akj();
        kgq2.bt = lmr.lnK;
        kgq2.SourceObjectGUID = this.GUID;
        kgq2.TargetObjectGUID = this.GUID;
        kgq2.dYj = this.cp();
        if (this.iG() != null) {
            kgq2.IW = this.iG();
        } else {
            assert (this.vr != null);
            kgq2.IW = this.vr;
        }
        kgq2.NG = this.br();
        kgq2.IY = arc.aUa;
        kgq2.IZ = 1.0f;
        kgq2.Magnitude = this.hGq.akh();
        kgq2.Duration = -3.0;
        kgq2.hFe = 1.0f;
        kgq2.EffectDuration = 5.0;
        kgq2.Duration = 6.0;
        kgq2.hQ = 1;
        kgq2.EffectType = this.hGq.aki();
        kgq2.dva = 0;
        kgq2.dvb = 1;
        kgq2.EffectDuration = -3.0;
        kgq2.cOv = !this.xs() ? aCD : aCE;
        kgq2.krc = lmr.lnF;
        this.MessageDelegator.x(kgq2);
    }

    private void i(SFVector3 sFVector3, jei jei2) {
        Cloneable cloneable;
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        jei jei3 = new jei(jei2);
        SFVector3 sFVector33 = new SFVector3(this.aCx);
        sFVector32.add(jei3.cx(sFVector33));
        SFVector3 sFVector34 = new SFVector3(0.0f, 0.0f, 1.0f);
        sFVector34 = jei3.cx(sFVector34);
        sFVector34.normalize();
        SFVector3 sFVector35 = sFVector34;
        if (this.hGq.akJ() > 0) {
            cloneable = this.bu().getGUID();
            this.a(this.hGq.akJ(), (SFGUID)cloneable, sFVector32, (SFGUID)cloneable, jei2, this.aCx);
        }
        cloneable = (bsg)this.MessageDelegator.a(9233, this.GUID, this.MessageDelegator.getGUID());
        ((bsg)cloneable).eS = this.hGq.akj();
        ((bsg)cloneable).bt = lmr.lnL;
        ((bsg)cloneable).SourceObjectGUID = this.GUID;
        ((bsg)cloneable).TargetObjectGUID = this.GUID;
        if (this.iG() != null) {
            ((bsg)cloneable).IW = this.iG();
        } else {
            assert (this.vr != null);
            ((bsg)cloneable).IW = this.vr;
        }
        ((bsg)cloneable).NG = this.br();
        ((bsg)cloneable).IY = arc.aUa;
        ((bsg)cloneable).IZ = 1.0f;
        ((bsg)cloneable).Magnitude = this.hGq.akh();
        ((bsg)cloneable).Duration = -3.0;
        ((bsg)cloneable).hFe = 1.0f;
        ((bsg)cloneable).hQ = 1;
        ((bsg)cloneable).EffectType = this.hGq.aki();
        ((bsg)cloneable).dva = 0;
        ((bsg)cloneable).dvb = 1;
        ((bsg)cloneable).EffectDuration = -3.0;
        ((bsg)cloneable).SourcePosition = this.bu().getPosition();
        ((bsg)cloneable).Direction = sFVector35;
        ((bsg)cloneable).Position = sFVector32;
        ((bsg)cloneable).cOv = !this.xs() ? aCD : aCE;
        ((bsg)cloneable).cOw = lmr.lnF;
        this.MessageDelegator.x((SFMessageBase)cloneable);
        if (this.hGq.aks() > 0) {
            bsg bsg2 = (bsg)((SFMessageBase)cloneable).clone();
            ((bsg)cloneable).EffectType = this.hGq.aks();
            this.MessageDelegator.x(bsg2);
        }
    }

    private void j(SFVector3 sFVector3, jei jei2) {
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        SFVector3 sFVector33 = new SFVector3(this.aCx);
        sFVector32.add(jei2.cx(sFVector33));
        SFVector3 sFVector34 = new SFVector3(0.0f, 0.0f, 1.0f);
        assert (this.hGq != null);
        aod aod2 = (aod)hsj.bvU().get(this.hGq.akl());
        assert (aod2 != null);
        ddg ddg2 = new ddg();
        ddg2.setGUID(this.MessageDelegator.bk(bvd.cVv));
        ddg2.fj(this.GUID);
        ddg2.cB(aod2.getType());
        ddg2.setPosition(sFVector32);
        ddg2.setRotation(new jei(jei2));
        ddg2.t(this.MessageDelegator.yx().TotalTime);
        ddg2.setStartDirection(sFVector34);
        SFGUID[] sFGUIDArray = new SFGUID[]{this.bu().Jr(), this.iU()};
        ddg2.a(sFGUIDArray);
        this.MessageDelegator.a(ddg2);
    }

    @Override
    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        assert (sFGUID != null);
        this.c(sFGUID, sFGUID3, sFGUID4, sFGUID2);
        this.ju();
    }

    @Override
    public void E(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (sFGUID.equals(this.vq));
        this.jA();
        this.jv();
        this.xh();
    }

    private void c(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.vq = sFGUID;
        this.vs = sFGUID4;
        this.vt = sFGUID2;
        this.vu = sFGUID3;
        this.H(sFGUID2);
        this.xi();
        assert (this.getGUID() != null);
        fpr fpr2 = (fpr)this.MessageDelegator.a(5121, this.getGUID(), sFGUID);
        fpr2.cPO = 8;
        fpr2.fw = 3;
        fpr2.fv = this.getGUID();
        fpr2.cBh = this.bu().getGUID();
        fpr2.cBi = this.br();
        fpr2.cBj = this.br();
        this.MessageDelegator.w(fpr2);
        assert (this.jx() != null);
        this.f(this.jx(), sFGUID4);
    }

    private void xh() {
        assert (this.jx() != null);
        this.g(this.jx(), this.vs);
        this.I(this.vt);
        this.xj();
        assert (this.getGUID() != null);
        fpr fpr2 = (fpr)this.MessageDelegator.a(5121, this.getGUID(), this.vq);
        fpr2.cPO = 9;
        fpr2.fv = this.getGUID();
        this.MessageDelegator.w(fpr2);
        this.vr = this.vq;
        this.vq = null;
        this.vs = null;
        this.vt = null;
        this.vu = null;
        this.vv = null;
        this.e(this.iW());
    }

    private void xi() {
        assert (this.bu().isReadyToRun());
        assert (this.iU() != null);
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.DeltaPos = this.bjA();
        lcu2.DeltaRot = this.bjB();
        lcu2.amv = this.iU();
        lcu2.amw = this.vu;
        lcu2.ada = this.getGUID();
        lcu2.V = true;
        lcu2.awP = true;
        lcu2.RelationGUID = this.iU();
        lcu2.fWp = true;
        lcu2.dIO = 64;
        this.vw = lcu2.getGUID();
        this.MessageDelegator.a(lcu2);
    }

    private void xj() {
        if (this.vv == null) {
            return;
        }
        assert (this.vv != null);
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.DeltaPos = this.bjA();
        clc2.DeltaRot = this.bjB();
        clc2.amv = this.getGUID();
        clc2.amw = this.getGUID();
        clc2.ada = this.getGUID();
        clc2.V = true;
        clc2.awP = false;
        clc2.jse = false;
        clc2.RelationGUID = this.vv;
        clc2.dIO = 1;
        this.MessageDelegator.a(clc2);
        this.xl();
        this.vv = null;
    }

    private void xk() {
        assert (this.iU() != null);
        assert (this.vt != null);
        assert (this.vx == null);
        this.vx = this.MessageDelegator.DT();
        kgi kgi2 = (kgi)this.MessageDelegator.a(775, this.getGUID(), bvd.cVY);
        kgi2.bh(this.jw());
        kgi2.bi(this.vt);
        kgi2.b(false);
        kgi2.E(true);
        kgi2.sA(65);
        kgi2.setCollider(true);
        kgi2.RelationType = 1282;
        kgi2.setDeltaPos(this.bjA());
        kgi2.setDeltaRot(this.bjB());
        kgi2.G(this.vx);
        this.MessageDelegator.w(kgi2);
    }

    private void xl() {
        if (this.vx == null) {
            return;
        }
        bvf bvf2 = (bvf)this.MessageDelegator.a(770, this.getGUID(), bvd.cVY);
        bvf2.RelationType = 1282;
        bvf2.RelationGUID = this.vx;
        this.MessageDelegator.w(bvf2);
        this.vx = null;
        this.vx = null;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 768: {
                if (sFResponseBase.gJ().equals(this.vw)) {
                    gbx gbx2 = (gbx)sFResponseBase;
                    if (gbx2.getResult() != 0) {
                        assert (false) : "Error in relation!";
                        if (this.vq != null) {
                            this.J(this.vq);
                            this.E(this.vq);
                        }
                        return;
                    }
                    this.vv = gbx2.Jr();
                    if (this.vt == null) {
                        this.xj();
                    } else {
                        this.xk();
                        this.iP();
                    }
                    this.jA();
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

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8452: {
                if (!(this.hGr + this.hGo < this.MessageDelegator.yx().TotalTime)) break;
                this.hGr = this.MessageDelegator.yx().TotalTime;
                jqs jqs2 = (jqs)sFMessageBase;
                this.g(jqs2.Position, jqs2.Rotation);
                break;
            }
            case 777: {
                if (!this.atE() || !this.iK()) {
                    return;
                }
                at at2 = (at)sFMessageBase;
                if (at2.Rotation == null) {
                    return;
                }
                if (!at2.Rotation.bOY()) {
                    return;
                }
                assert (at2.Rotation != null);
                this.e(at2.Rotation);
                break;
            }
            case 14081: {
                luz luz2 = (luz)sFMessageBase;
                this.a(luz2);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(luz luz2) {
        if (luz2.aKM == 2) {
            int n2 = this.hGq.akA();
            if (n2 < 0) {
                return;
            }
            this.b(n2, luz2.TargetPosition, null);
            this.b(luz2);
        }
    }

    private void b(luz luz2) {
        jic jic2 = (jic)this.MessageDelegator.a(9224, this.GUID, this.MessageDelegator.getGUID());
        jic2.bt = lmr.lnI;
        jic2.SourceObjectGUID = this.getGUID();
        jic2.TargetObjectGUID = luz2.aau;
        if (this.iG() != null) {
            jic2.IW = this.iG();
        } else {
            assert (this.vr != null);
            jic2.IW = this.vr;
        }
        jic2.NG = this.br();
        jic2.IY = arc.aUa;
        jic2.IZ = 1.0f;
        jic2.Magnitude = this.hGq.akh();
        jic2.Duration = -3.0;
        jic2.hFe = 1.0f;
        jic2.hQ = 1;
        jic2.EffectType = this.hGq.aki();
        jic2.dva = 0;
        jic2.dvb = 1;
        jic2.EffectDuration = -3.0;
        jic2.SourcePosition = this.bu().getPosition();
        jic2.Radius = this.hGq.akj();
        jic2.Position = luz2.TargetPosition;
        jic2.cOv = !this.xs() ? aCD : aCE;
        jic2.cOw = lmr.lnF;
        jic2.dzf = true;
        jic2.dzd = null;
        if (!jic2.TargetObjectGUID.equals(bvd.cZl)) {
            jic2.IU = luz2.bp;
            jic2.TargetResourceType = luz2.ResourceType;
        }
        this.MessageDelegator.x(jic2);
        if (this.hGq.aks() > 0) {
            jic jic3 = (jic)jic2.clone();
            jic3.EffectType = this.hGq.aks();
            this.MessageDelegator.y(jic3);
        }
    }

    @Override
    public void a(efr efr2, float f2) {
        assert (this.ServerObject);
        if (efr2.getType() != 352 || this.vi != null || !this.vy) {
            // empty if block
        }
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
        super.a(efr2, f2);
    }

    public void be(boolean bl2) {
        if (!bl2) {
            // empty if block
        }
    }

    public void xm() {
        int n2 = this.hGq.akC();
        assert (n2 > 0);
        this.a(n2, false);
    }

    public void xn() {
        int n2 = this.hGq.akN();
        assert (n2 > 0);
        this.a(n2, false);
    }

    @Override
    public void a(efr efr2) {
        if (efr2.getType() == 352) {
            if (this.vy) {
                return;
            }
            this.bf(false);
        }
        super.a(efr2);
    }

    public void bf(boolean bl2) {
        this.vy = true;
        fsm fsm2 = (fsm)this.aCw.bjm();
        if (fsm2 != null) {
            this.aCw.a(5, fsm2);
        }
        super.jp();
        assert (this.aCz != null);
        if (!bl2) {
            this.aCz.b(this);
        }
    }

    public mp xo() {
        return this.aCv;
    }

    public void f(mp mp2) {
        this.aCv = mp2;
    }

    @Override
    public SFGUID xp() {
        return this.vr;
    }

    @Override
    public void bm(SFGUID sFGUID) {
        this.vr = sFGUID;
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    public void xq() {
        assert (this.bjD() != null);
        if (this.bjD().akE() > 0) {
            this.a(this.bjD().akE(), false);
        }
    }

    public double xr() {
        return this.aCA;
    }

    public void A(double d2) {
        this.aCA = d2;
    }

    public boolean xs() {
        return hsj.bvJ().isDescendant(this.br(), lft.ldh);
    }
}

