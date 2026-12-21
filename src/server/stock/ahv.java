// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class ahv
extends esw
implements iwa,
lct,
tj {
    private static boolean axT = true;
    private static final float axU = (float)hpf.f(1.0, 2.0);
    protected static final int axV = 1;
    protected static final int axW = 0;
    private final Set axX = kvs.cgA();
    private lwi axY;
    private boolean axZ;
    private SFGUID aya = null;
    private SFGUID ab = null;
    private boolean ayb;
    private boolean ayc;
    protected boolean ayd = false;
    protected double aye;
    protected final elt ayf;
    protected final Set ayg = kvs.cgA();
    protected final Set ayh = kvs.cgA();
    protected final SFGUID bp;
    protected final gcu acg;
    protected final SFVector3 Position;
    protected final Map ayi = kvs.cgz();
    protected boolean ayj = true;
    protected SFGuardTowerKOSPolicy ayk = SFGuardTowerKOSPolicy.KillOnlyEnemies;
    protected Set ayl = kvs.cgA();

    public static final void bb(boolean bl2) {
        axT = bl2;
    }

    protected ahv(SFVector3 sFVector3, elt elt2, gcu gcu2) {
        this.Position = sFVector3;
        this.acg = gcu2;
        this.ayf = elt2;
        this.bp = this.acg.cp();
        this.ObjectType = 103;
        this.setActive(false);
    }

    @Override
    public boolean e(Set set) {
        this.wn();
        return this.ayh.addAll(set);
    }

    @Override
    public boolean ad(SFGUID sFGUID) {
        this.wn();
        return this.ayh.add(sFGUID);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        for (kgj kgj2 : this.ayi.values()) {
            kgj2.b(this);
        }
        this.axX.clear();
        this.ayg.clear();
        this.ayh.clear();
        this.ayi.clear();
        this.ayl.clear();
    }

    @Override
    public void nq() {
        this.wn();
        this.ayh.clear();
    }

    @Override
    public void nr() {
        this.wk();
        this.selfDestruct();
    }

    @Override
    public void ns() {
        this.wk();
        this.ayl.clear();
        this.ayi.clear();
        this.ayg.clear();
        this.ayb = false;
        this.setActive(false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!axT) {
            return;
        }
        this.aye = sFGameTime.TotalTime;
        if (this.ayk == SFGuardTowerKOSPolicy.NeverAttack) {
            return;
        }
        if (this.axZ) {
            this.wm();
        }
        if (this.ayg.isEmpty()) {
            return;
        }
        if (this.axY.cl(this.aye)) {
            this.wl();
            ArrayList arrayList = kvs.Il(this.axX.size());
            for (fhg fhg2 : this.axX) {
                if (!fhg2.px()) continue;
                arrayList.add(fhg2.aOP());
            }
            if (arrayList.size() <= 0) {
                return;
            }
            SFGUID[] sFGUIDArray = this.ayl.toArray(new SFGUID[this.ayl.size()]);
            if (sFGUIDArray.length <= 0) {
                return;
            }
            int n2 = hpf.zV(arrayList.size());
            this.a((ibk)arrayList.get(n2), sFGUIDArray);
        }
    }

    @Override
    public void nt() {
        if (this.ayb) {
            return;
        }
        if (!this.ayc) {
            this.ayc = true;
            this.Position.add(this.acg.bu().getPosition());
            this.wj();
        }
        this.wi();
        this.ayb = true;
        this.setActive(true);
    }

    @Override
    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    @Override
    public float getRadius() {
        return this.ayf.getRadius();
    }

    public SFAIGuardTowerInfo$SFGuardTowerTypes wh() {
        return this.ayf.aEr();
    }

    @Override
    public boolean nv() {
        return this.ayd;
    }

    @Override
    public boolean nw() {
        return this.ayb;
    }

    @Override
    public boolean nx() {
        return this.ayj;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12548: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.getResult() != 0) {
            return;
        }
        switch (sFResponseBase.azW()) {
            case 532: {
                this.a((kqf)sFResponseBase);
                break;
            }
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public boolean ah(SFGUID sFGUID) {
        this.wn();
        return this.ayh.remove(sFGUID);
    }

    @Override
    public void Y(boolean bl2) {
        this.wn();
        this.ayd = bl2;
    }

    @Override
    public void Z(boolean bl2) {
        this.wn();
        this.ayj = bl2;
    }

    @Override
    public String toString() {
        return null;
    }

    private void wi() {
        if (this.ab == null) {
            assert (this.ayf.getRadius() > 0.0f);
            assert (this.Position != null);
            fkv fkv2 = (fkv)this.MessageDelegator.ef(534);
            fkv2.wE = true;
            fkv2.wD = true;
            fkv2.wF = false;
            fkv2.ada = this.GUID;
            fkv2.awP = true;
            fkv2.V = true;
            fkv2.ab = SFGUID.DUMMY_GUID;
            fkv2.wA = 0;
            fkv2.wB = axU;
            fkv2.wC = this.ayf.getRadius();
            fkv2.ggh = this.Position;
            this.aya = fkv2.GUID;
            this.MessageDelegator.a(fkv2);
        }
    }

    private void a(fwe fwe2) {
        if (this.aya != null && this.aya.equals(fwe2.pt)) {
            this.ab = fwe2.ckF;
            if (!this.ayb) {
                this.wk();
            }
        } else {
            dkh.c(5, "SFAIGuardTower", "handleSensorResponse() Unknown SensorResponse");
        }
    }

    private void wj() {
        this.axY = new lwi(1.0 / (double)this.ayf.aEo());
        for (ibk ibk2 : this.ayf.aEn()) {
            this.axX.add(new fhg(this, ibk2));
        }
    }

    private boolean dN(int n2) {
        if (this.ayj && n2 != lft.kYd) {
            return this.ayf.dN(n2);
        }
        if (this.ayd) {
            return lft.kYd == n2;
        }
        return false;
    }

    private float aR(float f2) {
        double d2 = hpf.btR();
        int n2 = 5;
        while ((float)n2 > 1.0f) {
            double d3 = 0.5 / Math.pow(2.0, n2 - 2);
            if (d2 <= d3) {
                return f2 * (float)n2;
            }
            --n2;
        }
        return f2;
    }

    private void wk() {
        if (this.ab != null) {
            agc agc2 = (agc)this.MessageDelegator.ef(535);
            agc2.ey(false);
            agc2.i(this.GUID);
            agc2.a(this.ab);
            this.MessageDelegator.a(agc2);
            this.ab = null;
        }
    }

    private void a(ibk ibk2, SFGUID[] sFGUIDArray) {
        crw crw2 = (crw)this.MessageDelegator.a(9231, this.GUID, this.MessageDelegator.getGUID());
        crw2.EffectType = ibk2.bAO();
        crw2.SpecialEffectType = ibk2.bAQ();
        crw2.Magnitude = this.aR(ibk2.OQ());
        crw2.dYj = this.bp;
        crw2.SourceObjectGUID = this.GUID;
        crw2.TargetObjectGUID = this.GUID;
        crw2.IW = this.GUID;
        crw2.bt = lmr.lnM;
        crw2.SourcePosition = this.Position;
        crw2.dYk = sFGUIDArray;
        crw2.NG = this.acg.br();
        crw2.IY = arc.aUa;
        this.MessageDelegator.w(crw2);
    }

    protected abstract void wl();

    protected void a(kqf kqf2) {
        Object object;
        SFGUID[] sFGUIDArray = kqf2.kGC;
        SFGUID[] sFGUIDArray2 = kqf2.kGE;
        int[] nArray = kqf2.egv;
        if (sFGUIDArray2 != null && sFGUIDArray2.length > 0) {
            for (SFGUID sFGUID : sFGUIDArray2) {
                if (this.ayi.containsKey(sFGUID) && this.ayi.get(sFGUID) != null) {
                    object = (kgj)this.ayi.remove(sFGUID);
                    ((kgj)object).terminate();
                }
                this.ayg.remove(sFGUID);
            }
        }
        if (sFGUIDArray != null) {
            for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                int n2 = nArray[i2];
                if (n2 <= 0) continue;
                SFGUID sFGUID = sFGUIDArray[i2];
                if (hip.bqA() && sFGUID.getNodeID() != 3 || !hsj.bvJ().isDescendant(n2, lft.kYb) || hsj.bvJ().isDescendant(n2, lft.kYe)) continue;
                int n3 = this.ayf.qG(n2);
                if (this.ayi.containsKey(sFGUID)) continue;
                object = bvd.dO(sFGUID);
                kgj kgj2 = null;
                if (n3 == lft.kYd) continue;
                SFAIGuardTowerInfo$SFGuardTowerTypes sFAIGuardTowerInfo$SFGuardTowerTypes = this.wh();
                switch (sFAIGuardTowerInfo$SFGuardTowerTypes) {
                    case CITY: {
                        kgj2 = new up(sFGUID, (SFGUID)object, n3, this.dN(n3));
                        break;
                    }
                    case CLAN: {
                        kgj2 = new kab(sFGUID, (SFGUID)object, n3, this.dN(n3));
                        break;
                    }
                    default: {
                        assert (false);
                        return;
                    }
                }
                kgj2.a(this);
                kgj2.setGUID(this.MessageDelegator.DT());
                this.MessageDelegator.a(kgj2);
                this.ayi.put(sFGUID, kgj2);
            }
        }
    }

    protected void wm() {
        this.axZ = false;
        if (this.ayi.isEmpty()) {
            return;
        }
        this.ayg.clear();
        Map map2 = kvs.Im(this.ayi.size());
        map2.putAll(this.ayi);
        this.ayi.clear();
        for (kgj kgj2 : map2.values()) {
            if (kgj2 == null) continue;
            SFGUID sFGUID = kgj2.yc();
            int n2 = kgj2.br();
            SFGUID sFGUID2 = kgj2.cp();
            kgj2.terminate();
            kgj kgj3 = null;
            if (n2 == lft.kYd) continue;
            SFAIGuardTowerInfo$SFGuardTowerTypes sFAIGuardTowerInfo$SFGuardTowerTypes = this.wh();
            switch (sFAIGuardTowerInfo$SFGuardTowerTypes) {
                case CITY: {
                    kgj3 = new up(sFGUID2, sFGUID, n2, this.dN(n2));
                    break;
                }
                case CLAN: {
                    kgj3 = new kab(sFGUID2, sFGUID, n2, this.dN(n2));
                    break;
                }
                default: {
                    assert (false);
                    return;
                }
            }
            kgj3.a(this);
            kgj3.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(kgj3);
            this.ayi.put(sFGUID2, kgj3);
        }
        map2.clear();
    }

    protected void wn() {
        this.axZ = true;
    }
}

