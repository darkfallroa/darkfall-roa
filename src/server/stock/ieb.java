// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ieb
extends jvb
implements lct {
    private SFGUID iMe;
    private aoy aCw = null;
    private lug aCz = null;
    private static final float iMf = 3.0f;
    private bvi vM = null;
    private SFVector3 iMg = null;
    private boolean iMh = false;
    private String vQ = "";
    private double iMi = 0.0;
    private double gYk = 0.0;
    protected Map iMj = kvs.cgz();
    protected Set iMk = kvs.cgA();
    protected int qD = 0;

    public ieb() {
        this.aCw = new aoy(this);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vM != null) {
            this.vM.doTick(this.MessageDelegator.yx());
        }
    }

    protected void a(lkm lkm2) {
        assert (lkm2.mD != null);
        if (lkm2.mD == null) {
            dkh.c(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + lkm2.mD);
            return;
        }
        if (lft.JS(this.br())) {
            assert (this.iMe != null);
            if (this.iMe == null) {
                dkh.c(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest()  OwnerPlayerPSOGUID==" + this.iMe);
                return;
            }
        }
        if (this.bsI() == null) {
            exh exh2 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh2);
            exh2.aeC = false;
            exh2.fGM = this.br();
            this.MessageDelegator.w(exh2);
            return;
        }
        if (lft.JT(this.br())) {
            exh exh3 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh3);
            exh3.aeC = true;
            exh3.aNR = this.bsI().getGUID();
            exh3.fGM = this.br();
            this.MessageDelegator.w(exh3);
            return;
        }
        if (this.iMk.contains(lkm2.mD)) {
            dkh.c(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + lkm2.mD + " has already a pending request");
            exh exh4 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh4);
            exh4.aeC = false;
            exh4.fGM = this.br();
            this.MessageDelegator.w(exh4);
            return;
        }
        int n2 = this.br();
        if (lkm2.mD.equals(this.iMe)) {
            exh exh5 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh5);
            exh5.aeC = true;
            exh5.aNR = this.bsI().getGUID();
            exh5.fGM = this.br();
            this.MessageDelegator.w(exh5);
            return;
        }
        if (n2 == lft.laX) {
            hgv hgv2 = (hgv)this.MessageDelegator.a(11109, this.getGUID(), this.iMe);
            hgv2.hXj = lkm2.mD;
            hgv2.cT = this.iMe;
            hgv2.hXk = 1;
            hgv2.bu = this.qD;
            this.MessageDelegator.w(hgv2);
            this.iMk.add(lkm2.mD);
            this.iMj.put(this.qD, lkm2);
            ++this.qD;
            return;
        }
        if (n2 == lft.laY) {
            hgv hgv3 = (hgv)this.MessageDelegator.a(11109, this.getGUID(), this.iMe);
            hgv3.hXj = lkm2.mD;
            hgv3.cT = this.iMe;
            hgv3.hXk = 0;
            hgv3.bu = this.qD;
            this.MessageDelegator.w(hgv3);
            this.iMk.add(lkm2.mD);
            this.iMj.put(this.qD, lkm2);
            ++this.qD;
            return;
        }
        if (n2 == lft.laW) {
            if (!lkm2.mD.equals(this.iMe)) {
                exh exh6 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
                this.MessageDelegator.a(lkm2, exh6);
                exh6.aeC = false;
                exh6.fGM = this.br();
                this.MessageDelegator.w(exh6);
            }
            return;
        }
    }

    protected void a(lyj lyj2) {
        if (!this.iMj.containsKey(lyj2.ac())) {
            dkh.c(5, "SFLocalStorageStrongBox", "handlePartyCheckPlayerResponseMessage() There is no entry for message tag " + lyj2.ac());
            assert (false);
            return;
        }
        boolean bl2 = lyj2.lBN;
        lkm lkm2 = (lkm)this.iMj.remove(lyj2.ac());
        assert (lkm2 != null);
        boolean bl3 = this.iMk.remove(lkm2.mD);
        assert (bl3);
        if (this.bsI() == null) {
            dkh.c(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest() Bank has not been created.");
            exh exh2 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh2);
            exh2.aeC = false;
            exh2.fGM = this.br();
            this.MessageDelegator.w(exh2);
            assert (false);
            return;
        }
        if (bl2) {
            exh exh3 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh3);
            exh3.aeC = true;
            exh3.aNR = this.bsI().getGUID();
            exh3.fGM = this.br();
            this.MessageDelegator.w(exh3);
        } else {
            exh exh4 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh4);
            exh4.aeC = false;
            exh4.fGM = this.br();
            this.MessageDelegator.w(exh4);
        }
    }

    public void bBS() {
        this.bBT();
        SFVector3 sFVector3 = this.bu().getPosition();
        sFVector3.subtract(this.iMg);
        this.bu().setPosition(sFVector3);
        this.bu().setRotation(this.bu().getRotation());
        this.lD();
        this.iMh = true;
    }

    protected void bBT() {
        bdf bdf2 = this.bu();
        if (bdf2 == null) {
            dkh.c(5, "SFLocalStorageStrongBoxServer", "setupSpawnDelta() MO == NULL");
            this.iMg = new SFVector3();
            return;
        }
        Map map2 = ezk.iG(bdf2.getFileName());
        if (map2 == null) {
            assert (false) : "no attach points for : " + this.getResourceName();
            dkh.c(5, "SFLocalStorageStrongBoxServer", "setupSpawnDelta() AttMap == null");
            this.iMg = new SFVector3();
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint_Structure Spawn Delta");
        if (dqc2 == null) {
            assert (false);
            dkh.c(5, "SFLocalStorageStrongBoxServer", "setupSpawnDelta() SpawnPoint == null");
            this.iMg = new SFVector3();
            return;
        }
        this.iMg = new SFVector3(dqc2.kD());
        this.iMg.z = 0.0f;
        this.iMg.x = 0.0f;
    }

    private void l(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (this.bu().Jv() == null) {
            assert (false);
            return;
        }
        bdf bdf2 = this.bu();
        this.vM = new bvi();
        this.vM.setServerObject(true);
        this.vM.dM(false);
        this.vM.b(bdf2);
        this.vM.setMessageDelegator(this.MessageDelegator);
        this.vM.P(3.0);
        this.vM.Z(sFVector3);
        this.vM.p(this.bu().getRotation());
        this.vM.aa(sFVector32);
        this.vM.q(this.bu().getRotation());
        this.vM.setStartTime(this.MessageDelegator.yx().TotalTime);
        this.vM.initialize();
    }

    private void m(SFVector3 sFVector3, SFVector3 sFVector32) {
        tp tp2 = (tp)this.MessageDelegator.a(1038, this.bu().Jv().getGUID(), this.bu().Jv().getGUID());
        tp2.StartPosition = sFVector3;
        tp2.EndPosition = sFVector32;
        tp2.QX = this.bu().getRotation();
        tp2.QY = this.bu().getRotation();
        tp2.Duration = 3.0;
        tp2.StartTime = this.MessageDelegator.yx().TotalTime;
        cyc cyc2 = (cyc)this.MessageDelegator.a(11055, this.getGUID(), bvd.cVZ);
        cyc2.egE = (float)this.MessageDelegator.yx().TotalTime + 3.0f;
        cyc2.dzr = tp2;
        this.MessageDelegator.w(cyc2);
    }

    protected void lD() {
        if (this.bu().Jv() == null) {
            assert (false);
            return;
        }
        if (this.iMg == null) {
            dkh.c(5, "SFLocalStorageStrongBoxServer", "startAnimatingUp(): SpawnDelta == null");
            assert (false);
            return;
        }
        SFVector3 sFVector3 = this.bu().getPosition();
        SFVector3 sFVector32 = this.bu().getPosition();
        sFVector32.add(this.iMg);
        this.l(sFVector3, sFVector32);
        this.m(sFVector3, sFVector32);
    }

    public boolean Xw() {
        if (this.vM == null) {
            return true;
        }
        return this.vM.Xw();
    }

    protected void Xu() {
    }

    protected void a(gcu gcu2, float f2, SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        dkx dkx2 = new dkx();
        dkx2.setGUID(this.MessageDelegator.DT());
        dkx2.bm(f2);
        dkx2.Cb(1);
        dkx2.fU(352);
        dkx2.Cc(0);
        dkx2.jU(this.getGUID());
        dkx2.Cd(gcu2.br());
        dkx2.Ce(arc.aQQ);
        dkx2.ab(mk.uC);
        dkx2.lR(1);
        dkx2.a(sFAttributeTypes$AttributeBlockingTypes);
        gcu2.baZ().a((bxz)dkx2);
    }

    protected void a(gcu gcu2, boolean bl2) {
        bka bka2 = (bka)gcu2.aup().js(352);
        if (bka2 == null) {
            dkh.c(5, "SFLocalStorageStrongBoxServer", "setInfiniteHealthBlocker(): No Health attribute");
            assert (false);
            return;
        }
        if (bl2) {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    protected void tz() {
        dsy dsy2 = this.aup().js(352);
        if (dsy2 == null) {
            dkh.c(5, "SFLocalStorageStrongBoxServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(dsy2 instanceof cbw)) {
            dkh.c(5, "SFLocalStorageStrongBoxServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        cbw cbw2 = (cbw)dsy2;
        cbw2.ef(true);
    }

    @Override
    public void a(efr efr2) {
        if (this.aCz != null && !this.aCz.b(this, efr2)) {
            return;
        }
        if (efr2.getType() == 352) {
            fsm fsm2 = (fsm)this.aCw.bjm();
            if (fsm2 != null) {
                this.aCw.a(5, fsm2);
            }
            if (this.aCz != null) {
                this.aCz.b(this);
            }
        }
        super.a(efr2);
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
    }

    @Override
    protected void q() {
        super.q();
        this.vQ = this.bbj();
        if (this.vQ == null) {
            this.vQ = "";
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25860: {
                this.a((lkm)sFMessageBase);
                break;
            }
            case 11110: {
                this.a((lyj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void jo() {
        this.q();
    }

    public SFGUID bBU() {
        return this.iMe;
    }

    public void jS(SFGUID sFGUID) {
        this.iMe = sFGUID;
    }

    public void bBV() {
        this.aCz = null;
    }

    public void f(lug lug2) {
        this.aCz = lug2;
    }

    public aoy bBW() {
        return this.aCw;
    }

    public final String bBX() {
        return this.vQ;
    }

    public final void nr(String string) {
        this.vQ = string;
    }

    public final double bBY() {
        return this.iMi;
    }

    public final void bj(double d2) {
        this.iMi = d2;
    }

    public final double bBZ() {
        return this.gYk;
    }

    public final void bk(double d2) {
        this.gYk = d2;
    }

    public Set bCa() {
        return this.iMk;
    }

    public boolean bCb() {
        return this.iMh;
    }
}

