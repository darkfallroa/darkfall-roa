// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ith
extends jfm {
    private jxq jfT = null;
    private Map jfU = kvs.cgz();
    private int jV = 0;
    private Map lGY = kvs.cgz();
    private int lGZ = 0;
    private List jfV = kvs.cgy();

    public Set bIU() {
        return this.jfT.bIU();
    }

    @Override
    public void bIV() {
        if (!(this.jfT instanceof iax)) {
            return;
        }
        iax iax2 = (iax)this.jfT;
        iax2.jF(this.jxX.aiw());
        iax2.bp(this.jxX.pe());
        iax2.E(this.jxX.zl());
        iax2.bp(this.jxX.zn());
        iax2.r(this.jxX.getGUID());
    }

    public SFGUID AY() {
        if (this.jfT == null) {
            return null;
        }
        return this.jfT.getGUID();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.bIW();
    }

    private void bIW() {
        if (this.jfV.isEmpty()) {
            return;
        }
        if (this.jfT == null) {
            return;
        }
        for (knp knp2 : this.jfV) {
            this.a(knp2);
        }
        this.jfV.clear();
    }

    public void cb(boolean bl2) {
        this.a((gcu)this.jfT, !bl2);
        if (bl2) {
            this.tz();
        }
    }

    public void ty() {
        this.tz();
        ((bka)this.jfT.baZ().jt(352)).abq();
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        if (sFMessageBase.caF() == 18688) {
            this.jxX.receiveMessage(sFMessageBase);
            return true;
        }
        switch (sFMessageBase.caC()) {
            case 17415: {
                this.a((fjy)sFMessageBase);
                return true;
            }
            case 17409: {
                this.c((lbp)sFMessageBase);
                return true;
            }
            case 17417: {
                this.a((cfz)sFMessageBase);
                return true;
            }
            case 17424: {
                this.a((knp)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public void lF() {
        super.lF();
    }

    @Override
    protected void n(int n2, int n3) {
        jjb jjb2 = (jjb)this.MessageDelegator.a(17411, this.getGUID(), bvd.cWz);
        jjb2.S(this.jxW.bcL());
        jjb2.j(n3);
        jjb2.ep(true);
        jjb2.setPosition(this.jxW.getPosition());
        jjb2.setRotation(this.jxW.getRotation());
        jjb2.kZ(this.getGUID());
        jjb2.ca(this.jxX.pe());
        this.MessageDelegator.w(jjb2);
    }

    @Override
    protected void a(gcu gcu2) {
        assert (gcu2 instanceof jxq);
        jxq jxq2 = (jxq)gcu2;
        fpp fpp2 = (fpp)this.MessageDelegator.a(17414, this.getGUID(), bvd.cWz);
        fpp2.bB(jxq2.getGUID());
        fpp2.iU(true);
        this.MessageDelegator.w(fpp2);
        this.MessageDelegator.bv(jxq2.getGUID());
        super.a(gcu2);
    }

    @Override
    public void lG() {
        this.jfT = null;
        super.lG();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17412: {
                this.a((ddr)sFMessageBase);
                break;
            }
            case 13860: {
                this.a((dqs)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ddr ddr2) {
        if (ddr2.ac() < jya) {
            assert (false);
            return;
        }
        this.jxV = true;
        if (ddr2.aoN() == null) {
            return;
        }
        if (ddr2.ac() == jyb) {
            assert (false);
            return;
        }
        if (ddr2.ac() == jya) {
            this.a(this.jfT);
            this.jfT = null;
            this.acg = null;
        }
        this.jfT = ddr2.aoN();
        this.acg = this.jfT;
        this.jfT.c(this);
        this.jfT.c(this);
        this.bIV();
        if (ddr2.ac() == jyd) {
            this.bPs();
        } else {
            this.bBS();
        }
        this.jfT.jo();
        this.a(this.acg, true);
    }

    private void a(fjy fjy2) {
        aru aru2 = (aru)this.MessageDelegator.a(17416, this.getGUID(), fjy2.cC());
        this.MessageDelegator.a(fjy2, aru2);
        assert (this.jxX != null);
        aru2.r(this.jxX.getGUID());
        aru2.ai(this.jxX.aiv());
        aru2.bu(true);
        aru2.bp(this.jxX.pe());
        aru2.ct(this.jxX.pd());
        if (this.jfT != null && this.jfT.bu() != null) {
            aru2.E(this.jfT.bu().Js());
        } else {
            aru2.E(new SFVector3());
        }
        aru2.bp(this.jxX.zn());
        gms gms2 = this.jxX.bZb();
        aru2.fx((Integer)gms2.fGI);
        aru2.fy((Integer)gms2.fGJ);
        this.MessageDelegator.w(aru2);
    }

    private void a(cfz cfz2) {
        assert (this.jfT != null);
        if (!this.jfT.aQ(cfz2.kT)) {
            return;
        }
        this.km(cfz2.kT);
    }

    public int G(SFGUID sFGUID, int n2) {
        if (this.jfT == null) {
            return 21;
        }
        if (!this.jfT.aQ(sFGUID)) {
            return 20;
        }
        int n3 = this.jfT.w(sFGUID, n2);
        this.jxX.bYV();
        this.z(sFGUID, false);
        return n3;
    }

    public int aa(SFGUID sFGUID, int n2) {
        if (this.jfT == null) {
            return 21;
        }
        if (!(this.jfT instanceof iax)) {
            return 11;
        }
        iax iax2 = (iax)this.jfT;
        List list = iax2.ni(sFGUID);
        if (list == null || list.isEmpty()) {
            return 25;
        }
        for (SFGUID sFGUID2 : list) {
            int n3 = iax2.w(sFGUID2, n2);
            if (n3 != 13) continue;
            this.z(sFGUID2, false);
        }
        this.jxX.bYV();
        return 23;
    }

    private void a(knp knp2) {
        if (this.jfT == null) {
            this.jfV.add(knp2);
            return;
        }
        if (this.jfT instanceof iax) {
            if (this.jxX.aiv().equals(knp2.eKK)) {
                this.ac(knp2.fip, knp2.eKK);
                this.jfT.a(knp2, 1, this.jxX.getGUID());
                return;
            }
            this.lGY.put(this.lGZ, knp2);
            efj efj2 = (efj)this.MessageDelegator.a(13859, this.getGUID(), this.jxX.aiv());
            efj2.bu = this.lGZ++;
            efj2.fiq = knp2.fiq;
            efj2.eKK = knp2.eKK;
            efj2.fip = knp2.fip;
            this.MessageDelegator.w(efj2);
            return;
        }
        this.jfT.ac(knp2.fip, knp2.eKK);
        this.jfT.a(knp2, 1, this.jxX.getGUID());
    }

    private void c(lbp lbp2) {
        if (this.jfT == null) {
            assert (false);
            czb czb2 = (czb)this.MessageDelegator.a(17410, this.getGUID(), lbp2.cC());
            this.MessageDelegator.a(lbp2, czb2);
            czb2.azf = 12;
            czb2.aik = null;
            czb2.ain = false;
            czb2.qo = "";
            czb2.azg = -1;
            this.MessageDelegator.w(czb2);
            return;
        }
        int n2 = -1;
        if (this.jxX.aiv() == null) {
            this.jfT.a(lbp2, 12, this.jxX.getGUID());
            return;
        }
        n2 = this.jfT.a(lbp2);
        if (n2 != 1) {
            this.jfT.a(lbp2, n2, this.jxX.getGUID());
            return;
        }
        if (this.jfT instanceof iax) {
            if (this.jxX.aiv().equals(lbp2.eKK)) {
                this.ac(lbp2.fip, lbp2.eKK);
                this.jfT.a(lbp2, n2, this.jxX.getGUID());
                return;
            }
            this.jfU.put(this.jV, lbp2);
            efj efj2 = (efj)this.MessageDelegator.a(13859, this.getGUID(), this.jxX.aiv());
            efj2.bu = this.jV++;
            efj2.fiq = lbp2.fiq;
            efj2.eKK = lbp2.eKK;
            efj2.fip = lbp2.fip;
            this.MessageDelegator.w(efj2);
            return;
        }
        this.jfT.a(lbp2, n2, this.jxX.getGUID());
    }

    private void a(dqs dqs2) {
        lbp lbp2 = (lbp)this.jfU.remove(dqs2.ac());
        if (lbp2 != null) {
            if (this.jfT == null) {
                assert (false);
                czb czb2 = (czb)this.MessageDelegator.a(17410, this.getGUID(), lbp2.cC());
                this.MessageDelegator.a(lbp2, czb2);
                czb2.azf = 12;
                czb2.aik = null;
                czb2.ain = false;
                czb2.qo = "";
                czb2.azg = -1;
                this.MessageDelegator.w(czb2);
                return;
            }
            int n2 = -1;
            if (!dqs2.cC().equals(this.jxX.aiv())) {
                this.jfT.a(lbp2, 10, this.jxX.getGUID());
                return;
            }
            n2 = this.jfT.a(lbp2);
            if (n2 != 1) {
                this.jfT.a(lbp2, n2, this.jxX.getGUID());
                return;
            }
            if (dqs2.azf != 1) {
                this.jfT.a(lbp2, dqs2.azf, this.jxX.getGUID());
                return;
            }
            this.ac(lbp2.fip, lbp2.eKK);
            this.jfT.a(lbp2, dqs2.azf, this.jxX.getGUID());
            return;
        }
        knp knp2 = (knp)this.lGY.remove(dqs2.ac());
        if (knp2 != null) {
            if (this.jfT == null) {
                assert (false);
                czb czb3 = (czb)this.MessageDelegator.a(17410, this.getGUID(), knp2.cC());
                this.MessageDelegator.a(knp2, czb3);
                czb3.azf = 12;
                czb3.aik = null;
                czb3.ain = false;
                czb3.qo = "";
                czb3.azg = -1;
                this.MessageDelegator.w(czb3);
                return;
            }
            if (!dqs2.cC().equals(this.jxX.aiv())) {
                this.jfT.a(knp2, 10, this.jxX.getGUID());
                return;
            }
            if (dqs2.azf != 1) {
                this.jfT.a(knp2, dqs2.azf, this.jxX.getGUID());
                return;
            }
            this.ac(knp2.fip, knp2.eKK);
            this.jfT.a(knp2, dqs2.azf, this.jxX.getGUID());
            return;
        }
    }

    private void ac(SFGUID sFGUID, SFGUID sFGUID2) {
        this.jfT.ac(sFGUID, sFGUID2);
        this.jxX.bYV();
        this.z(sFGUID, true);
    }

    private void km(SFGUID sFGUID) {
        this.jfT.aR(sFGUID);
        this.jxX.bYV();
        this.z(sFGUID, false);
    }

    private void z(SFGUID sFGUID, boolean bl2) {
        if (this.jxX.aiv() != null) {
            hr hr2 = (hr)this.MessageDelegator.a(18706, this.getGUID(), this.jxX.aiv());
            hr2.mE = bl2;
            hr2.kb = this.jxX.getGUID();
            hr2.mD = sFGUID;
            this.MessageDelegator.w(hr2);
        }
    }

    @Override
    public void b(gcu gcu2) {
        assert (gcu2 instanceof jxq);
        assert (gcu2 == this.jfT);
        this.jxX.bYN();
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    public void DK(int n2) {
        int n3 = this.jfT.tc() + n2;
        if (n3 < 0) {
            assert (false);
            n3 = 0;
        }
        this.jfT.dc(n3);
    }

    public void bIX() {
        this.jfT.tW(10);
    }

    public int bIY() {
        if (this.jfT == null) {
            return 0;
        }
        return this.jfT.tb();
    }

    public int tc() {
        if (this.jfT == null) {
            return 0;
        }
        return this.jfT.tc();
    }

    @Override
    public ld jE() {
        return this.jfT.jE();
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        super.a(gcu2, efr2);
    }
}

