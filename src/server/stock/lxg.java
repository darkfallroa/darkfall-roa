// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lxg
extends esw
implements cuf,
lug {
    private final jgg lAJ;
    private int lAK = 0;
    private Set lAL = kvs.cgA();
    private Map lAM = kvs.cgz();
    private static final int lAN = 1;
    private static final int lAO = 2;
    private static final float lAP = 10.0f;

    public lxg(jgg jgg2) {
        this.lAJ = jgg2;
    }

    public void pw(boolean bl2) {
        for (fot fot2 : this.lAL) {
            boolean bl3 = !bl2;
            fot2.aG(bl3);
        }
    }

    public boolean nd(SFGUID sFGUID) {
        for (fot fot2 : this.lAL) {
            if (fot2.aR(sFGUID) != 13) continue;
            return true;
        }
        return false;
    }

    public boolean r(SFGUID sFGUID, String string) {
        for (fot fot2 : this.lAL) {
            if (!fot2.wC().equalsIgnoreCase(string) || fot2.aR(sFGUID) != 13) continue;
            return true;
        }
        return false;
    }

    public boolean Y(SFGUID sFGUID, int n2) {
        for (fot fot2 : this.lAL) {
            if (!fot2.aQ(sFGUID)) continue;
            fot2.w(sFGUID, 9);
            return true;
        }
        return false;
    }

    public void bPM() {
        if (!this.lAM.isEmpty()) {
            for (Object object : this.lAM.values()) {
                if (((bvi)object).Xw()) continue;
                ((bvi)object).Xu();
            }
        }
        for (Object object : this.lAL) {
            ((fot)object).tW(12);
            this.d((fot)object);
            this.MessageDelegator.bv(((kof)object).getGUID());
        }
        this.lAL.clear();
        this.lAM.clear();
        this.lAK = 0;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17412: {
                this.a((ddr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.lAM.isEmpty()) {
            boolean bl2 = true;
            for (bvi bvi2 : this.lAM.values()) {
                bvi2.doTick(sFGameTime);
                if (bvi2.Xw()) continue;
                bl2 = false;
            }
            if (bl2) {
                this.lAM.clear();
            }
        }
    }

    public void i(int n2, SFVector3 sFVector3) {
        float f2 = (float)(Math.PI * 2 * Math.random());
        ++this.lAK;
        String string = this.lAJ.jM.oP() + " " + ete.rv(this.lAK);
        jjb jjb2 = (jjb)this.MessageDelegator.a(17411, this.getGUID(), bvd.cWz);
        jjb2.ResourceType = n2;
        jjb2.j(1);
        jjb2.qo = string;
        jjb2.Position = sFVector3;
        jjb2.Rotation = new jei(new SFVector3(0.0f, f2, 0.0f));
        jjb2.dBa = true;
        jjb2.kZ(this.getGUID());
        this.MessageDelegator.w(jjb2);
    }

    public void b(int n2, SFVector3 sFVector3, String string) {
        float f2 = (float)(Math.PI * 2 * Math.random());
        ++this.lAK;
        jjb jjb2 = (jjb)this.MessageDelegator.a(17411, this.getGUID(), bvd.cWz);
        jjb2.ResourceType = n2;
        jjb2.j(2);
        jjb2.qo = string;
        jjb2.Position = sFVector3;
        jjb2.Rotation = new jei(new SFVector3(0.0f, f2, 0.0f));
        jjb2.dBa = true;
        jjb2.kZ(this.getGUID());
        this.MessageDelegator.w(jjb2);
    }

    private void b(ddr ddr2) {
        if (ddr2.aoN() == null) {
            assert (false);
            --this.lAK;
            if (this.lAK < 0) {
                assert (false);
                this.lAK = 0;
            }
            return;
        }
        if (!(ddr2.aoN() instanceof fot)) {
            assert (false);
            --this.lAK;
            if (this.lAK < 0) {
                assert (false);
                this.lAK = 0;
            }
            return;
        }
        fot fot2 = (fot)ddr2.aoN();
        if (!this.lAJ.uI()) {
            this.d(fot2);
            return;
        }
        fot2.c(this);
        fot2.c(this);
        fot2.hh(this.lAJ.jM.getGUID());
        fot2.jp(this.lAJ.jM.oP());
        fot2.jo();
        SFVector3 sFVector3 = this.e(fot2);
        SFVector3 sFVector32 = fot2.bu().getPosition();
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector32.subtract(sFVector3);
        fot2.bu().setPosition(sFVector32);
        this.MessageDelegator.a(fot2);
        fot2.aG(true);
        this.lAL.add(fot2);
        SFVector3 sFVector34 = sFVector32;
        SFVector3 sFVector35 = sFVector33;
        jei jei2 = fot2.bu().getRotation();
        bvi bvi2 = new bvi();
        bvi2.setServerObject(true);
        bvi2.dM(false);
        bvi2.b(fot2.bu());
        bvi2.setMessageDelegator(this.MessageDelegator);
        bvi2.P(10.0);
        bvi2.Z(sFVector34);
        bvi2.p(jei2);
        bvi2.aa(sFVector35);
        bvi2.q(jei2);
        bvi2.setStartTime(this.MessageDelegator.yx().TotalTime);
        bvi2.initialize();
        this.lAM.put(fot2, bvi2);
        tp tp2 = (tp)this.MessageDelegator.a(1038, fot2.getGUID(), fot2.getGUID());
        tp2.StartPosition = sFVector34;
        tp2.EndPosition = sFVector35;
        tp2.QX = jei2;
        tp2.QY = jei2;
        tp2.Duration = 10.0;
        tp2.StartTime = this.MessageDelegator.yx().TotalTime;
        cyc cyc2 = (cyc)this.MessageDelegator.a(11055, this.getGUID(), bvd.cVZ);
        cyc2.egE = (float)this.MessageDelegator.yx().TotalTime + 10.0f;
        cyc2.dzr = tp2;
        this.MessageDelegator.w(cyc2);
        this.lAJ.a(fot2);
    }

    private void c(ddr ddr2) {
        assert (ddr2.aoN() != null);
        assert (ddr2.aoN() instanceof fot);
        fot fot2 = (fot)ddr2.aoN();
        fot2.c(this);
        fot2.c(this);
        fot2.hh(this.lAJ.jM.getGUID());
        fot2.jp(this.lAJ.jM.oP());
        fot2.jo();
        this.MessageDelegator.a(fot2);
        fot2.aG(true);
        this.lAL.add(fot2);
        this.lAJ.b(fot2);
    }

    private void a(ddr ddr2) {
        if (ddr2.ac() == 1) {
            this.b(ddr2);
        } else if (ddr2.ac() == 2) {
            this.c(ddr2);
        } else {
            dkh.c(5, "SFClanConquestSiegeStoneManager", "handleBindStoneCreateResponseMessage() ");
        }
    }

    private void d(fot fot2) {
        assert (fot2 != null);
        fpp fpp2 = (fpp)this.MessageDelegator.a(17414, this.getGUID(), bvd.cWz);
        fpp2.iU(true);
        fpp2.bB(fot2.getGUID());
        this.MessageDelegator.w(fpp2);
    }

    public int crS() {
        return this.lAK;
    }

    public final Set crT() {
        return this.lAL;
    }

    @Override
    public void b(gcu gcu2) {
        assert (gcu2 instanceof fot);
        fot fot2 = (fot)gcu2;
        assert (this.lAL.contains(gcu2));
        --this.lAK;
        fot2.tW(12);
        bvi bvi2 = (bvi)this.lAM.remove(fot2);
        if (bvi2 != null && !bvi2.Xw()) {
            bvi2.Xu();
        }
        this.lAL.remove(fot2);
        this.lAJ.c(fot2);
        this.d(fot2);
        this.MessageDelegator.bv(fot2.getGUID());
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        switch (sFMessageBase.caC()) {
            case 17409: {
                assert (esw2 instanceof fot);
                if (!(esw2 instanceof fot)) {
                    return false;
                }
                this.a((lbp)sFMessageBase, (fot)esw2);
                return true;
            }
        }
        return false;
    }

    private void a(lbp lbp2, fot fot2) {
        int n2 = -1;
        n2 = fot2.a(lbp2);
        if (n2 != 1) {
            fot2.a(lbp2, n2, this.lAJ.jM.getGUID());
            return;
        }
        if (this.lAJ.jM.getGUID().equals(lbp2.aBI())) {
            fot2.ac(lbp2.aBJ(), lbp2.aBI());
            fot2.a(lbp2, n2, this.lAJ.jM.getGUID());
            return;
        }
        fot2.a(lbp2, 11, this.lAJ.jM.getGUID());
    }

    public fot a(SFGUID sFGUID, SFGUID sFGUID2, String string) {
        for (fot fot2 : this.lAL) {
            if (fot2.wC() == null || !fot2.wC().toLowerCase().equals(string.toLowerCase())) continue;
            fot2.ac(sFGUID, sFGUID2);
            return fot2;
        }
        return null;
    }

    protected SFVector3 e(fot fot2) {
        SFVector3 sFVector3 = null;
        bdf bdf2 = fot2.bu();
        if (bdf2 == null) {
            dkh.c(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() MO == NULL");
            sFVector3 = new SFVector3();
            return sFVector3;
        }
        Map map2 = ezk.iG(bdf2.getFileName());
        if (map2 == null) {
            assert (false);
            dkh.c(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() AttMap == null");
            sFVector3 = new SFVector3();
            return sFVector3;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint_Structure Spawn Delta");
        if (dqc2 == null) {
            assert (false);
            dkh.c(5, "SFClanConquestSiegeStoneManager", "setupSpawnDelta() SpawnPoint == null");
            sFVector3 = new SFVector3();
            return sFVector3;
        }
        sFVector3 = new SFVector3(dqc2.kD());
        sFVector3.z = 0.0f;
        sFVector3.x = 0.0f;
        return sFVector3;
    }
}

