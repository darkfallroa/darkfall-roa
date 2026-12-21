// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class khe
extends ber {
    private boolean gRM = false;
    private int bu = -1;
    private SFVector3 krm = null;
    private jei krn = null;
    private SFVector3 kro = null;
    private SFVector3 krp = null;
    private String krq = null;
    private SFGUID eCt = null;
    private fof krr = null;
    private double krs = -1.0;
    private boolean krt = false;
    private static final int kru = 5;
    private int krv = 0;
    private int krw = 0;
    private aoy aCw = null;

    public khe() {
        super(true);
        this.iE();
        this.aCw = new aoy((gcu)((Object)this));
    }

    public gsz iC() {
        return this.aCw;
    }

    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
        if (this.krt) {
            this.QH();
        }
        DfMountRecovery.tick(this);
    }

    private void QH() {
        if (!this.atE()) {
            this.krt = false;
            return;
        }
        if (this.bu() == null) {
            this.krt = false;
            return;
        }
        int n = dgt.ab((double)this.MessageDelegator.yx().TotalTime);
        if (this.krv == n) {
            return;
        }
        mq mq2 = new mq(n, this.bu().getPosition(), this.bu().getRotation(), true);
        this.krv = n;
        this.a(this.cp(), mq2);
        --this.krw;
        if (this.krw <= 0) {
            this.krt = false;
        }
    }

    protected void iE() {
        this.vB = false;
        this.vz = false;
        this.vA = false;
        this.vC = 0.01f;
        this.vD = 0.01f;
        this.vG = 10.0;
        this.vI = 3600.0;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 20482: {
                gbk gbk2 = (gbk)sFMessageBase;
                if (gbk2.aQa == null) {
                    return;
                }
                if (this.bu() == null) {
                    return;
                }
                this.bu().k(gbk2.aQa.jH(), gbk2.aQa.jJ());
                break;
            }
            case 1039: {
                assert (false) : "Shouldn't be used";
                break;
            }
            case 11010: {
                this.a((arj)sFMessageBase);
                break;
            }
            case 20481: {
                this.a((cdw)sFMessageBase);
                break;
            }
            case 6403: {
                this.a((kog)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kog kog2) {
        assert (this.ServerObject);
        jtk jtk2 = (jtk)hsj.bwH().get(kog2.brT);
        if (jtk2 == null) {
            if (this.eCt != null) {
                this.baZ().gu(this.eCt);
                this.MessageDelegator.gA(this.eCt);
                this.eCt = null;
            }
        } else {
            if (this.vy) {
                return;
            }
            if (this.eCt != null) {
                this.baZ().gu(this.eCt);
                this.MessageDelegator.gA(this.eCt);
                this.eCt = null;
            }
            assert (this.eCt == null);
            dsr dsr2 = new dsr();
            dsr2.setGUID(this.MessageDelegator.DT());
            dsr2.bm(-2.0);
            dsr2.Cb(1);
            dsr2.kF(5);
            dsr2.Cc(1);
            dsr2.jU(bvd.cVR);
            dsr2.Cd(kog2.brT);
            dsr2.Ce(arc.aTX);
            dsr2.ab(jtk2.EffectType);
            dsr2.lR(1);
            dsr2.fU(352);
            dsr2.fe(jtk2.jQn);
            dsr2.fd(0.0f);
            dsr2.ff(0.0f);
            this.a(dsr2, this.bu().getPosition());
            this.eCt = dsr2.getGUID();
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 768) {
            gbx gbx2 = (gbx)sFResponseBase;
            if (gbx2.gJ().equals((Object)this.vw)) {
                if (gbx2.getResult() == 0) {
                    this.vv = gbx2.Jr();
                    if (this.vt == null) {
                        this.caJ();
                    } else {
                        this.caK();
                        this.iP();
                        this.H(this.vt);
                    }
                } else {
                    dkh.c((int)5, (String)"SFMount", (String)"receiveResponse() ERROR IN RELATION!");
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
        } else if (sFResponseBase.azW() == 5380) {
            dwa dwa2 = (dwa)sFResponseBase;
            if (this.iK()) {
                return;
            }
            lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
            lcu2.V = true;
            lcu2.fWp = true;
        }
        super.receiveResponse(sFResponseBase);
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        assert (sFGUID != null);
        this.krt = false;
        this.f(sFGUID, sFGUID3, sFGUID4, sFGUID2);
        this.vK = bvd.dO((SFGUID)sFGUID);
        this.ju();
    }

    public void E(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (sFGUID.equals((Object)this.vq));
        this.krt = true;
        this.krw = 5;
        this.krv = -1;
        this.jA();
        this.jv();
        this.caH();
    }

    private void f(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4) {
        this.vq = sFGUID;
        this.vs = sFGUID4;
        this.vt = sFGUID2;
        this.vu = sFGUID3;
        this.caI();
        assert (this.getGUID() != null);
        fpr fpr2 = (fpr)this.MessageDelegator.a(5121, this.getGUID(), sFGUID);
        fpr2.cPO = 8;
        fpr2.fw = 4;
        fpr2.fv = this.getGUID();
        fpr2.cBh = this.bu().getGUID();
        fpr2.cBi = this.br();
        fpr2.cBj = 0;
        this.MessageDelegator.w((SFMessageBase)fpr2);
        this.c(this.bu().getGUID(), sFGUID4);
        this.d(this.bu().getGUID(), sFGUID4);
        if (hip.bqA()) {
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.Cn(1);
            igp2.i(this.GUID);
            igp2.c(this.bu().Jr());
            igp2.setCollider(false);
            this.MessageDelegator.a((jad)igp2);
        }
    }

    private void caH() {
        bga bga2;
        this.e(this.bu().getGUID(), this.vs);
        this.b(this.bu().getGUID(), this.vs);
        this.I(this.vt);
        this.caJ();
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
            bga2 = (igp)this.MessageDelegator.ef(3329);
            bga2.Cn(1);
            bga2.i(this.GUID);
            bga2.c(this.bu().Jr());
            bga2.setCollider(true);
            this.MessageDelegator.a((jad)bga2);
        }
        if ((bga2 = this.iH()) != null) {
            bga2.LI().GN(1);
        }
        this.cnF.pW().bOy();
    }

    private void caI() {
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.DeltaPos = this.caR();
        lcu2.DeltaRot = this.caQ();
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

    private void caJ() {
        if (this.vv == null) {
            return;
        }
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.DeltaPos = this.caR();
        clc2.DeltaRot = this.caQ();
        clc2.amv = this.getGUID();
        clc2.amw = this.getGUID();
        clc2.ada = this.getGUID();
        clc2.V = true;
        clc2.awP = true;
        clc2.RelationGUID = this.vv;
        clc2.dIO = 1;
        this.MessageDelegator.a((jad)clc2);
        this.vv = null;
        this.caL();
    }

    private void caK() {
        this.vx = this.MessageDelegator.DT();
        kkf kkf2 = (kkf)this.MessageDelegator.a(774, this.getGUID(), bvd.cVY);
        kkf2.bh(this.bu().getGUID());
        kkf2.bi(this.vt);
        kkf2.b(false);
        kkf2.E(true);
        kkf2.ze(1);
        kkf2.RelationType = 1281;
        kkf2.ac(false);
        kkf2.bd(this.caN());
        kkf2.bT(this.caP());
        kkf2.bU(this.caO());
        kkf2.G(this.vx);
        this.MessageDelegator.w((SFMessageBase)kkf2);
    }

    private void caL() {
        if (this.vx == null) {
            return;
        }
        bvf bvf2 = (bvf)this.MessageDelegator.a(770, this.getGUID(), bvd.cVY);
        bvf2.RelationType = 1281;
        bvf2.RelationGUID = this.vx;
        this.MessageDelegator.w((SFMessageBase)bvf2);
        this.vx = null;
    }

    public void a(efr efr2) {
        if (efr2.getType() == 352 && !this.vy) {
            fsm fsm2;
            this.vy = true;
            if (this.eCt != null) {
                this.MessageDelegator.gA(this.eCt);
                this.eCt = null;
            }
            if ((fsm2 = (fsm)this.aCw.bjm()) != null) {
                this.aCw.a(5, fsm2);
            }
            super.jp();
            jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.getGUID(), this.bu().getGUID());
            jgp2.jzv = 1442129;
            this.bu().receiveMessage((SFMessageBase)jgp2);
            assert (this.krr != null);
            this.cnF.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DIED);
            this.krr.a((ber)this);
        }
        super.a(efr2);
    }

    private void caM() {
        if (this.bu() == null) {
            return;
        }
        if (this.bu().Jr() == null) {
            return;
        }
        kwh kwh2 = (kwh)this.MessageDelegator.ef(3345);
        kwh2.i(this.getGUID());
        kwh2.ey(true);
        kwh2.c(this.bu().Jr());
        kwh2.Ir(1);
        kwh2.ok(false);
        this.MessageDelegator.a((jad)kwh2);
    }

    public int ac() {
        return this.bu;
    }

    public void j(int n) {
        this.bu = n;
    }

    public String caN() {
        return this.krq;
    }

    public void qj(String string) {
        this.krq = string;
    }

    public SFVector3 caO() {
        return this.krp;
    }

    public void cP(SFVector3 sFVector3) {
        this.krp = sFVector3;
    }

    public SFVector3 caP() {
        return this.kro;
    }

    public void cQ(SFVector3 sFVector3) {
        this.kro = sFVector3;
    }

    public jei caQ() {
        return this.krn;
    }

    public void T(jei jei2) {
        this.krn = jei2;
    }

    public SFVector3 caR() {
        return this.krm;
    }

    public void cR(SFVector3 sFVector3) {
        this.krm = sFVector3;
    }

    protected void q() {
        super.q();
        assert (this.bu().dY());
    }

    protected void eT() {
        super.eT();
    }

    public fof caS() {
        return this.krr;
    }

    public void a(fof fof2) {
        this.krr = fof2;
    }

    public double caT() {
        return this.krs;
    }

    public void bH(double d) {
        this.krs = d;
    }

    private void a(cdw cdw2) {
        if (cdw2.UL <= 0) {
            return;
        }
        if (!this.cnF.LI().isAlive()) {
            return;
        }
        jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, this.bu().getGUID());
        jgp2.jzv = cdw2.UL;
        this.MessageDelegator.x((SFMessageBase)jgp2);
    }

    private void a(arj arj2) {
        keb keb2 = arj2.aYI;
        if (keb2 == null) {
            return;
        }
        if (arj2.aYJ == null) {
            return;
        }
        this.cnF.b(arj2.aYJ);
        this.cnF.LC().a(keb2, true, false);
    }
}

