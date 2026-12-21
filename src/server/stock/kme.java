// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kme
extends esw
implements izg,
lct,
mw {
    public static final double kAc = 1.0;
    public static final float kAd = 10.0f;
    private double kAe = 0.0;
    private int kAf = 0;
    private int kAg = 0;
    private LinkedList kAh = kvs.cgD();
    private LinkedList kAi = kvs.cgD();
    private dho kAj = null;
    private dho kAk = null;
    private int aLy = -1;
    private int aLx = -1;
    private List aGc = null;
    public final jis kAl;
    private final Map kAm = kvs.cgz();

    public kme(jis jis2) {
        this.kAl = jis2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.kAe + 1.0 > sFGameTime.TotalTime) {
            return;
        }
        this.kAe += 1.0;
        if (this.kAe + 1.0 < sFGameTime.TotalTime) {
            this.kAe = sFGameTime.TotalTime;
        }
        this.ccJ();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.yD();
        this.kAe = this.MessageDelegator.yx().TotalTime - 1.0;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.a((dky)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (!this.Initialized) {
            if (this.aGc == null) {
                this.aGc = kvs.cgD();
            }
            this.aGc.add(sFMessageBase);
            return;
        }
        switch (sFMessageBase.caC()) {
            case 26625: {
                this.a((ql)sFMessageBase);
                break;
            }
            case 26627: {
                this.a((leo)sFMessageBase);
                break;
            }
            case 26629: {
                this.a((lqi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void yD() {
        if (!this.Initialized) {
            assert (false);
            return;
        }
        if (this.aGc != null) {
            for (SFMessageBase sFMessageBase : this.aGc) {
                this.receiveMessage(sFMessageBase);
            }
            this.aGc = null;
        }
    }

    private final void a(ql ql2) {
        fqk fqk2 = (fqk)this.MessageDelegator.a(26626, this.getGUID(), ql2.sk);
        fqk2.fjB = ql2.Lx;
        fqk2.bu = ql2.bu;
        fqk2.cV = ql2.cV;
        if (this.kAm.containsKey(ql2.sk)) {
            fqk2.bBy = 1;
            this.MessageDelegator.d(fqk2);
            return;
        }
        int n2 = this.S(ql2.sk, ql2.Lx);
        if (n2 == 0) {
            fqk2.bBy = 3;
            this.MessageDelegator.d(fqk2);
            return;
        }
        lt lt2 = new lt(this, ql2.sk, ql2.cC());
        lt2.sm = n2;
        this.kAm.put(lt2.sk, lt2);
        fqk2.gS = this.kAl.getUserName();
        fqk2.gmT = n2;
        fqk2.cV = this.kAl.kQ();
        fqk2.gle = this.kAl.uy();
        fqk2.dCD = this.kAl.uw();
        fqk2.glf = this.kAl.bQR() != null ? this.kAl.bQR().br() : this.kAl.bQU();
        this.ccI();
        this.MessageDelegator.d(fqk2);
        if (this.kAm.size() == 1) {
            this.kAg = 0;
        }
    }

    private final void a(leo leo2) {
        lgs lgs2 = (lgs)this.MessageDelegator.a(26628, this.getGUID(), leo2.cC());
        lgs2.bu = leo2.bu;
        lt lt2 = (lt)this.kAm.remove(leo2.cC());
        if (lt2 == null) {
            lgs2.bBy = 2;
        } else {
            this.ccI();
        }
        this.MessageDelegator.d(lgs2);
    }

    private final void a(dky dky2) {
        lt lt2 = (lt)this.kAm.remove(dky2.euc);
        if (lt2 == null) {
            return;
        }
        this.ccI();
    }

    private final void a(lqi lqi2) {
        ege ege2 = (ege)this.MessageDelegator.a(26630, this.getGUID(), lqi2.cC());
        ege2.fjB = lqi2.Lx;
        lt lt2 = (lt)this.kAm.get(lqi2.cC());
        if (lt2 == null) {
            ege2.bBy = 2;
            this.MessageDelegator.d(ege2);
            return;
        }
        int n2 = this.S(lt2.sl, lqi2.Lx);
        if (n2 == 0) {
            ege2.bBy = 3;
            this.MessageDelegator.d(ege2);
            return;
        }
        ege2.sm = n2;
        lt2.sm = n2;
        this.MessageDelegator.d(ege2);
        this.ccI();
    }

    private final int S(SFGUID sFGUID, int n2) {
        return n2 & 0x1F;
    }

    private final void ccI() {
        int n2;
        int n3 = 0;
        for (lt lt2 : this.kAm.values()) {
            n3 |= lt2.sm;
        }
        if (n3 == this.kAf) {
            return;
        }
        for (int i2 = 0; i2 < 32 && ((n2 = 1 << i2) & 0x1F) != 0; ++i2) {
            boolean bl2;
            boolean bl3 = (this.kAf & n2) != 0;
            boolean bl4 = bl2 = (n3 & n2) != 0;
            if (bl3 == bl2) continue;
            this.kAf = bl2 ? (this.kAf |= n2) : (this.kAf &= ~n2);
            this.O(n2, bl2);
        }
        assert (n3 == this.kAf);
    }

    private final void O(int n2, boolean bl2) {
        switch (n2) {
            case 4: {
                beo beo2 = this.kAl.bQR();
                if (beo2 != null && beo2.bu() != null && beo2.bu() instanceof biw) {
                    ((biw)beo2.bu()).a(bl2 ? this : null);
                }
                this.kAh.clear();
                break;
            }
            case 8: {
                beo beo3 = this.kAl.bQR();
                if (beo3 != null && beo3.aty() != null) {
                    beo3.aty().a(this);
                }
                this.kAi.clear();
                break;
            }
        }
    }

    private final float b(dxl dxl2, int n2) {
        dsy dsy2 = dxl2.js(n2);
        if (dsy2 instanceof efr) {
            return ((efr)dsy2).OX();
        }
        return 0.0f;
    }

    private final void ccJ() {
        Object object;
        Object object22;
        Object object3;
        Object object4;
        ++this.kAg;
        if (this.kAm.isEmpty()) {
            return;
        }
        beo beo2 = this.kAl.bQR();
        ict ict2 = (ict)this.MessageDelegator.a(26631, this.getGUID(), this.getGUID());
        ict2.aLe = this.MessageDelegator.yx().TotalTime;
        if ((this.kAf & 1) != 0 && beo2 != null && beo2.bu() != null && beo2.bu().Js() != null) {
            ict2.iKN |= 1;
            ict2.Position = beo2.bu().getPosition();
        }
        if ((this.kAf & 2) != 0 && beo2 != null && beo2.iH() != null && beo2.iH().LI() != null && beo2.aty() != null && beo2.baZ() != null) {
            object4 = beo2.iH().LI();
            ict2.iKN |= 2;
            ict2.aLh = ((keb)object4).bXH();
            ict2.aLi = ((keb)object4).bXI();
            ict2.aLj = ((keb)object4).bBF();
            ict2.Ys = ((keb)object4).aYG();
            ict2.Yr = ((keb)object4).aYH();
            ict2.aLk = ((keb)object4).bXJ();
            ict2.aLl = ((keb)object4).bXK();
            ict2.aLm = beo2.atx();
            object3 = beo2.aty().jm(arc.aTN);
            if (object3 != null) {
                ict2.aLn = lgv.a((knc)beo2, 1.0f);
            }
            ict2.ani = this.kAl.uB();
            ict2.K = this.kAl.oP();
            ict2.Ld = this.b(beo2.baZ(), 352);
            ict2.aLo = this.b(beo2.baZ(), 354);
            ict2.aLp = this.b(beo2.baZ(), 400);
            ict2.aLq = this.b(beo2.baZ(), 402);
            ict2.aLr = this.b(beo2.baZ(), 384);
            ict2.aLs = this.b(beo2.baZ(), 386);
            boolean bl2 = ict2.aLt = this.kAl.bRE() > 1.0;
            if (ict2.aLt) {
                ict2.aLu = this.MessageDelegator.yx().TotalTime - this.kAl.bRE();
            }
        }
        if ((this.kAf & 4) != 0 && beo2 != null && beo2.bu() != null && beo2.bu() instanceof biw) {
            ict2.iKN |= 4;
            ((biw)beo2.bu()).a(this);
            ict2.iKO = this.kAh.toArray(new cwz[this.kAh.size()]);
            this.kAh.clear();
        }
        if ((this.kAf & 8) != 0 && beo2 != null && beo2.aty() != null) {
            ict2.iKN |= 8;
            beo2.aty().a(this);
            ict2.iKP = this.kAi.toArray(new dbb[this.kAi.size()]);
            this.kAi.clear();
        }
        if ((this.kAf & 0x10) != 0) {
            if (beo2 != null && beo2.bu() != null) {
                this.bnL();
            } else {
                this.aLy = -1;
                this.aLx = -1;
            }
            if (this.aLy >= 0) {
                ict2.iKN |= 0x10;
                ict2.aLy = this.aLy;
                ict2.aLx = this.aLx;
            }
        }
        object4 = kvs.cgK();
        for (Object object22 : this.kAm.keySet()) {
            ict ict3 = ict2.bBx();
            ict3.hD((SFGUID)object22);
            this.MessageDelegator.d(ict3);
            object4.add(((lt)this.kAm.get((Object)object22)).sl.getObjectSpaceGUID());
        }
        if (hip.bqA()) {
            return;
        }
        object3 = kvs.cgJ();
        object3.put("TS", "NOW()");
        object3.put("Sequence", "" + this.kAg);
        object3.put("GameID", "" + hip.bba);
        object3.put("WorldID", "" + hip.bbb);
        object3.put("CharacterID", "" + this.kAl.getGUID().getObjectSpaceGUID());
        object3.put("GameTime", "" + ict2.aLe);
        object3.put("Elements", "" + ict2.iKN);
        object3.put("PositionX", ict2.Position == null ? "null" : "" + ict2.Position.x);
        object3.put("PositionY", ict2.Position == null ? "null" : "" + ict2.Position.y);
        object3.put("PositionZ", ict2.Position == null ? "null" : "" + ict2.Position.z);
        object3.put("FlyingMode", "" + ict2.aLh);
        object3.put("LeaningMode", "" + ict2.aLi);
        object3.put("LifeMode", "" + ict2.aLj);
        object3.put("MovementMode", "" + ict2.Ys);
        object3.put("PostureMode", "" + ict2.Yr);
        object3.put("WaterContactMode", "" + ict2.aLk);
        object3.put("WeaponMode", "" + ict2.aLl);
        object3.put("Encumbered", ict2.aLm ? "1" : "0");
        object3.put("RunSpeedFactor", "" + ict2.aLn);
        object3.put("ClanAccessLevel", "" + ict2.ani);
        object3.put("Health", "" + ict2.Ld);
        object3.put("HealthMax", "" + ict2.aLo);
        object3.put("Stamina", "" + ict2.aLp);
        object3.put("StaminaMax", "" + ict2.aLq);
        object3.put("Mana", "" + ict2.aLr);
        object3.put("ManaMax", "" + ict2.aLs);
        object3.put("LoggedIn", ict2.aLt ? "1" : "0");
        object3.put("OnlineTime", "" + ict2.aLu);
        object3.put("ResourceTypeAbove", "" + ict2.aLy);
        object3.put("ResourceTypeBelow", "" + ict2.aLx);
        if (ict2.K == null) {
            object3.put("ClanName", "null");
        } else {
            object3.put("ClanName", "\"" + eml.ic(ict2.K) + "\"");
        }
        if (ict2.iKO == null || ict2.iKO.length == 0) {
            object3.put("AnimationStates", "\"\"");
        } else {
            object22 = new StringBuilder();
            for (int i2 = 0; i2 < ict2.iKO.length; ++i2) {
                object = ict2.iKO[i2];
                if (i2 != 0) {
                    ((StringBuilder)object22).append(",");
                }
                ((StringBuilder)object22).append(((cwz)object).aLe);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((cwz)object).UL);
            }
            object3.put("AnimationStates", "\"" + ((StringBuilder)object22).toString() + "\"");
        }
        if (ict2.iKP == null || ict2.iKP.length == 0) {
            object3.put("SkillHistory", "\"\"");
        } else {
            object22 = new StringBuilder();
            for (int i3 = 0; i3 < ict2.iKP.length; ++i3) {
                object = ict2.iKP[i3];
                if (i3 != 0) {
                    ((StringBuilder)object22).append(",");
                }
                ((StringBuilder)object22).append(((dbb)object).aLe);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((dbb)object).SkillType);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((dbb)object).SkillLevel);
                ((StringBuilder)object22).append(":");
                ((StringBuilder)object22).append(((dbb)object).elZ ? 1 : 0);
            }
            object3.put("SkillHistory", "\"" + ((StringBuilder)object22).toString() + "\"");
        }
        if (object4.isEmpty()) {
            object3.put("ConnectedGMs", "");
        } else {
            object22 = new StringBuilder();
            int n2 = 0;
            object = object4.iterator();
            while (object.hasNext()) {
                Object object5 = (Integer)object.next();
                if (n2 != 0) {
                    ((StringBuilder)object22).append(",");
                }
                ((StringBuilder)object22).append((Integer)object5);
                ++n2;
            }
            object3.put("ConnectedGMs", "\"" + ((StringBuilder)object22).toString() + "\"");
        }
        object22 = "INSERT INTO monitor(";
        int n3 = 0;
        for (Object object5 : object3.keySet()) {
            object22 = n3 > 0 ? (String)object22 + "," + (String)object5 : (String)object22 + (String)object5;
            ++n3;
        }
        object22 = (String)object22 + ") VALUES (";
        n3 = 0;
        for (Object object5 : object3.values()) {
            object22 = n3 > 0 ? (String)object22 + "," + (String)object5 : (String)object22 + (String)object5;
            ++n3;
        }
        object22 = (String)object22 + ")";
        object = (bck)this.MessageDelegator.b(259, SFGUID.RESERVED_GUID, bvd.cUx);
        ((bck)object).dw("Darkfall");
        ((bck)object).setContext(0);
        ((bck)object).dx((String)object22);
        this.MessageDelegator.b((SFMiddlewareMessage)object);
    }

    private final void bnL() {
        SFVector3 sFVector3;
        bdf bdf2;
        if (this.kAj == null) {
            this.kAj = (dho)this.MessageDelegator.ef(2818);
            this.kAj.GUID = this.MessageDelegator.DT();
            this.kAj.fk(true);
            this.kAj.fl(true);
            this.kAj.ada = this.GUID;
            this.kAj.hdj = 0;
            this.kAj.nR(2);
            this.kAj.nS(2);
            bdf2 = this.kAl.bQR().bu();
            sFVector3 = bdf2.getPosition();
            sFVector3.y += 1.0f;
            this.kAj.r(sFVector3);
            this.kAj.Y(new SFVector3(0.0f, 1.0f, 0.0f));
            this.kAj.setLength(10.0f);
            this.MessageDelegator.a(this.kAj);
        }
        if (this.kAk == null) {
            this.kAk = (dho)this.MessageDelegator.ef(2818);
            this.kAk.GUID = this.MessageDelegator.DT();
            this.kAk.fk(true);
            this.kAk.fl(true);
            this.kAk.ada = this.GUID;
            this.kAk.hdj = 0;
            this.kAk.nR(2);
            this.kAk.nS(2);
            bdf2 = this.kAl.bQR().bu();
            sFVector3 = bdf2.getPosition();
            sFVector3.y += 1.0f;
            this.kAk.r(sFVector3);
            this.kAk.Y(new SFVector3(0.0f, -1.0f, 0.0f));
            this.kAk.setLength(10.0f);
            this.MessageDelegator.a(this.kAk);
        }
    }

    private final void handleLineContainmentResponse(bpi bpi2) {
        int n2;
        SFVector3 sFVector3;
        float f2;
        if (this.kAj == null && this.kAk == null) {
            return;
        }
        if (this.kAl.bQR() == null || this.kAl.bQR().bu() == null) {
            if (this.kAj != null && bpi2.pt.equals(this.kAj.GUID)) {
                this.MessageDelegator.gA(this.kAj.GUID);
                this.kAj = null;
            }
            if (this.kAk != null && bpi2.pt.equals(this.kAk.GUID)) {
                this.MessageDelegator.gA(this.kAk.GUID);
                this.kAk = null;
            }
            return;
        }
        bdf bdf2 = this.kAl.bQR().bu();
        if (this.kAj != null && bpi2.pt.equals(this.kAj.GUID)) {
            this.aLy = 0;
            f2 = 30.0f;
            sFVector3 = this.kAj.kA();
            if (bpi2.cKs != null) {
                for (n2 = 0; n2 < bpi2.cKs.length; ++n2) {
                    if (bpi2.cKp[n2].equals(bdf2.Jr()) || hip.bqA() && bpi2.cKp[n2].getNodeID() >= 1024 || this.aLy > 0 && !(Math.abs(bpi2.cKr[n2]) < f2)) continue;
                    this.aLy = bpi2.ResourceTypes[n2];
                    f2 = Math.abs(bpi2.cKr[n2]);
                }
            }
            this.MessageDelegator.gA(this.kAj.GUID);
            this.kAj = null;
        }
        if (this.kAk != null && bpi2.pt.equals(this.kAk.GUID)) {
            this.aLx = 0;
            f2 = 30.0f;
            sFVector3 = this.kAk.kA();
            if (bpi2.cKs != null) {
                for (n2 = 0; n2 < bpi2.cKs.length; ++n2) {
                    if (bpi2.cKp[n2].equals(bdf2.Jr()) || hip.bqA() && bpi2.cKp[n2].getNodeID() >= 1024 || this.aLx > 0 && !(Math.abs(bpi2.cKr[n2]) < f2)) continue;
                    this.aLx = bpi2.ResourceTypes[n2];
                    f2 = Math.abs(bpi2.cKr[n2]);
                }
            }
            this.MessageDelegator.gA(this.kAk.GUID);
            this.kAk = null;
        }
    }

    @Override
    public void Ez(int n2) {
        if ((this.kAf & 4) != 0) {
            this.kAh.add(new cwz(n2, this.MessageDelegator.yx().TotalTime));
        } else if (!this.kAh.isEmpty()) {
            this.kAh.clear();
        }
    }

    @Override
    public void a(loa loa2) {
        if ((this.kAf & 8) != 0) {
            jgj[] jgjArray = loa2.aty().Gv(loa2.gQ());
            this.kAi.add(new dbb(true, loa2, jgjArray, this.MessageDelegator.yx().TotalTime));
        } else if (!this.kAi.isEmpty()) {
            this.kAi.clear();
        }
    }

    @Override
    public void b(loa loa2) {
        if ((this.kAf & 8) != 0) {
            jgj[] jgjArray = loa2.aty().Gv(loa2.gQ());
            this.kAi.add(new dbb(false, loa2, jgjArray, this.MessageDelegator.yx().TotalTime));
        } else if (!this.kAi.isEmpty()) {
            this.kAi.clear();
        }
    }
}

