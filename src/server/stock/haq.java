// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class haq
extends qw
implements cuf {
    private flg hQz;
    private dvv hQA;
    private hxb hQB;
    private static final int hQC = 1;
    private static final int hQD = 2;
    private static final int hQE = 3;
    private static final int hQF = 4;
    private static final int hQG = 5;
    private SFVector3 hQH = new SFVector3();
    private SFVector3 hQI = new SFVector3();
    private jei hQJ = new jei();
    private jei hQK = new jei();
    frf hQL = null;
    frf hQM = null;
    frf hQN = null;
    frf hQO = null;
    frf hQP = null;
    private double hQQ = 0.0;
    private double hQR = 0.0;
    private double hQS = 0.0;
    private int hQT = 0;

    @Override
    public void initialize() {
        super.initialize();
    }

    public boolean isOpen() {
        return this.hQR > 0.0;
    }

    public boolean bnh() {
        return this.hQT + this.hQB.byE() <= this.hQB.byD();
    }

    public boolean yA(int n2) {
        if (this.hQT + n2 > this.hQB.byD()) {
            return false;
        }
        this.hQT += n2;
        return true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.hQA == null) {
            return;
        }
        if (this.hQS > 0.0) {
            this.hQS -= sFGameTime.FrameTime;
            if (this.hQS <= 0.0) {
                this.bnj();
            }
        } else {
            assert (this.hQR > 0.0);
            this.hQR -= sFGameTime.FrameTime;
            if (this.hQR <= 0.0) {
                this.bnk();
            }
        }
    }

    public void bni() {
        if (this.hQP == null) {
            return;
        }
        assert (this.hQP.bu() != null);
        if (this.hQP.bu() == null) {
            return;
        }
        if (this.isOpen()) {
            this.hQP.bu().setPosition(this.hQH);
            this.hQP.bu().setRotation(this.hQJ);
            this.hQP.bu().JB();
        } else {
            this.hQP.bu().setPosition(this.hQI);
            this.hQP.bu().setRotation(this.hQK);
            this.hQP.bu().JB();
        }
    }

    private void bnj() {
        this.hQS = 0.0;
        this.hQT = 0;
        this.hQR = this.hQB.byJ();
        this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_OPENED_GLOBAL, this.hQB.byB());
        this.bni();
    }

    private void bnk() {
        this.hQR = 0.0;
        this.hQS = this.hQB.byK();
        this.aJ(this.hQS);
        this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_CLOSED_TIMER_GLOBAL, this.hQB.byB());
        this.bni();
    }

    private void bnl() {
        this.hQR = 0.0;
        this.hQS = this.hQB.byK();
        this.aJ(this.hQS);
        this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_CLOSED_EMPTY_GLOBAL, this.hQB.byB());
        this.bni();
    }

    private void aJ(double d2) {
        assert (this.hQL != null);
        if (this.hQL == null) {
            return;
        }
        btz btz2 = (btz)this.MessageDelegator.a(11099, this.getGUID(), bvd.cZv);
        btz2.Position = this.hQL.bu().getPosition();
        btz2.Duration = d2;
        btz2.amg = this.MessageDelegator.yx().TotalTime;
        btz2.bxp = 0;
        btz2.cQS = this.getGUID();
        btz2.DisplayName = this.hQA.awC();
        btz2.ResourceType = lft.lcb;
        this.MessageDelegator.w(btz2);
    }

    public double bnm() {
        if (this.hQS > 0.0) {
            return this.hQS;
        }
        return 0.0;
    }

    public void a(dvv dvv2) {
        this.hQA = dvv2;
        assert (dvv2.awx());
        assert (dvv2.aww());
        this.hQB = (hxb)hsj.bwP().get(dvv2.awC());
        assert (this.hQB != null);
        this.hQB.byz();
        this.hQS = izc.g(this.hQB.byL(), this.hQB.byK(), Math.random());
        if (this.hQS < this.hQB.byL()) {
            this.hQS = this.hQB.byL();
        }
        this.hQR = 0.0;
        hqd hqd2 = this.hQA.awu();
        assert (hqd2 != null);
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.Position = hqd2.Hl();
        lkj2.Rotation = hqd2.Hm();
        lkj2.ResourceType = hqd2.br();
        lkj2.dBa = true;
        lkj2.eu(this.getGUID());
        lkj2.j(1);
        this.MessageDelegator.w(lkj2);
        hqd2 = this.hQA.awv();
        assert (hqd2 != null);
        lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.Position = hqd2.Hl();
        lkj2.Rotation = hqd2.Hm();
        lkj2.ResourceType = hqd2.br();
        lkj2.dBa = true;
        lkj2.eu(this.getGUID());
        lkj2.j(2);
        this.MessageDelegator.w(lkj2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25346: {
                this.b((dh)sFMessageBase);
                break;
            }
            case 25607: {
                this.a((djf)sFMessageBase);
                break;
            }
            case 25609: {
                this.a((jel)sFMessageBase);
                break;
            }
            case 25612: {
                this.a((ilb)sFMessageBase);
                break;
            }
            case 25610: {
                this.a((jed)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void b(dh dh2) {
        assert (dh2.fo != null);
        assert (dh2.fp != null);
        frf frf2 = dh2.fp;
        this.MessageDelegator.a(frf2);
        frf2.a(this);
        switch (dh2.ac()) {
            case 1: {
                this.hQL = frf2;
                this.aJ(this.hQS);
                this.a(frf2, 3);
                this.d(frf2);
                break;
            }
            case 2: {
                this.hQM = frf2;
                this.a(frf2, 4);
                break;
            }
            case 3: {
                this.hQN = frf2;
                break;
            }
            case 4: {
                this.hQO = frf2;
                break;
            }
            case 5: {
                this.hQP = frf2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void bnn() {
    }

    private void bno() {
    }

    private void bnp() {
    }

    private void a(jel jel2) {
        this.bno();
    }

    private void a(djf djf2) {
        anv anv2 = (anv)this.MessageDelegator.a(25608, this.getGUID(), djf2.cC());
        this.MessageDelegator.a(djf2, anv2);
        if (!this.isOpen()) {
            anv2.cW = 1;
            this.MessageDelegator.w(anv2);
            return;
        }
        if (!this.bnh()) {
            anv2.cW = 2;
            this.MessageDelegator.w(anv2);
            return;
        }
        if (djf2.esG < this.hQB.byE()) {
            anv2.cW = 1;
            this.MessageDelegator.w(anv2);
            return;
        }
        if (!this.yA(djf2.esG)) {
            anv2.cW = 2;
            this.MessageDelegator.w(anv2);
            this.bnl();
            return;
        }
        this.bnn();
        anv2.jW = djf2.esG;
        anv2.cW = 3;
        anv2.aLD = hip.cb(this.hQO.bu().Js());
        anv2.TargetPosition = this.hQO.bu().getPosition();
        this.MessageDelegator.w(anv2);
    }

    private void a(jed jed2) {
        aop aop2 = (aop)this.MessageDelegator.a(25611, this.getGUID(), jed2.cC());
        this.MessageDelegator.a(jed2, aop2);
        if (jed2.dNe + this.hQB.byM() > this.MessageDelegator.yx().TotalTime) {
            aop2.cW = 2;
            this.MessageDelegator.w(aop2);
            return;
        }
        if (jed2.dNe + this.hQB.byN() < this.MessageDelegator.yx().TotalTime) {
            aop2.cW = 3;
            this.MessageDelegator.w(aop2);
            return;
        }
        this.bnp();
        aop2.cW = 5;
        double d2 = this.MessageDelegator.yx().TotalTime - jed2.dNe;
        assert (d2 > 0.0);
        if (d2 <= 0.0) {
            d2 = this.hQB.byP() + 1.0;
        }
        List list = this.hQB.e(jed2.jW, d2);
        int[] nArray = new int[list.size()];
        int[] nArray2 = new int[list.size()];
        int n2 = 0;
        for (gms gms2 : list) {
            nArray[n2] = (Integer)gms2.fGI;
            nArray2[n2] = (Integer)gms2.fGJ;
            ++n2;
        }
        aop2.ResourceTypes = nArray;
        aop2.aMt = nArray2;
        aop2.aMu = this.hQB.bb(d2);
        this.MessageDelegator.w(aop2);
    }

    private void a(frf frf2, int n2) {
        assert (frf2 != null);
        String string = frf2.getResourceName() + " Vendor";
        int n3 = hsj.bvJ().getType(string);
        assert (n3 > 0);
        Map map2 = ezk.iG(frf2.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint_Structure Vendor 01");
        SFVector3 sFVector3 = new SFVector3();
        jei jei2 = new jei();
        if (dqc2 == null) {
            assert (false);
        } else {
            dqc2.a(frf2.bu().Js(), frf2.bu().Jt(), sFVector3, jei2);
        }
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.Position = sFVector3;
        lkj2.Rotation = jei2;
        lkj2.ResourceType = n3;
        lkj2.dBa = true;
        lkj2.eu(this.getGUID());
        lkj2.j(n2);
        this.MessageDelegator.w(lkj2);
    }

    private void d(frf frf2) {
        jei jei2;
        SFVector3 sFVector3;
        assert (frf2 != null);
        String string = frf2.getResourceName();
        string = string.replace(" Start", " Window");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        Map map2 = ezk.iG(frf2.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint TradeRoute Window Open");
        dqc dqc3 = (dqc)map2.get("AttachPoint TradeRoute Window Closed");
        if (dqc2 == null) {
            assert (false);
        } else {
            dqc2.a(frf2.bu().Js(), frf2.bu().Jt(), this.hQH, this.hQJ);
        }
        if (dqc3 == null) {
            assert (false);
        } else {
            dqc3.a(frf2.bu().Js(), frf2.bu().Jt(), this.hQI, this.hQK);
        }
        if (this.isOpen()) {
            sFVector3 = this.hQH;
            jei2 = this.hQJ;
        } else {
            sFVector3 = this.hQI;
            jei2 = this.hQK;
        }
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.Position = sFVector3;
        lkj2.Rotation = jei2;
        lkj2.ResourceType = n2;
        lkj2.dBa = true;
        lkj2.eu(this.getGUID());
        lkj2.j(5);
        this.MessageDelegator.w(lkj2);
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        if (esw2 == this.hQN) {
            switch (sFMessageBase.caC()) {
                case 25604: {
                    this.a((gtr)sFMessageBase);
                    return true;
                }
                case 25612: {
                    this.a((ilb)sFMessageBase);
                    return true;
                }
            }
            return false;
        }
        if (esw2 == this.hQO) {
            switch (sFMessageBase.caC()) {
                case 25612: {
                    this.a((ilb)sFMessageBase);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private void a(ilb ilb2) {
        dne dne2 = (dne)this.MessageDelegator.a(25613, this.getGUID(), ilb2.cC());
        dne2.ewQ = this.getGUID();
        this.MessageDelegator.w(dne2);
    }

    private void a(gtr gtr2) {
        assert (gtr2.mD != null);
        hcv hcv2 = (hcv)this.MessageDelegator.a(25605, this.getGUID(), gtr2.cC());
        this.MessageDelegator.a(gtr2, hcv2);
        hcv2.dNc = this.hQB.byA();
        hcv2.hTO = this.bnm();
        hcv2.dMX = this.hQB.ahp();
        hcv2.dMY = this.hQB.ahw();
        hcv2.dMZ = this.hQB.ahu();
        hcv2.dNa = this.hQB.ahx();
        hcv2.hTQ = this.hQB.byC();
        hcv2.dMU = this.getGUID();
        hcv2.dNf = this.hQL.br();
        hcv2.hTP = this.hQB.byE();
        if (!this.isOpen() || gtr2.mD == null) {
            hcv2.cW = 1;
            this.MessageDelegator.w(hcv2);
            return;
        }
        if (!this.bnh()) {
            hcv2.cW = 3;
            this.MessageDelegator.w(hcv2);
            return;
        }
        hcv2.cW = 2;
        this.MessageDelegator.w(hcv2);
    }

    public void b(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        anq anq2 = (anq)this.MessageDelegator.a(2332, this.getGUID(), bvd.cWb);
        anq2.a(sFChatConstants$ChatNotificationType);
        anq2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(anq2);
    }
}

