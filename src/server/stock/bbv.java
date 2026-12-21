// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bbv {
    private SFGUID kb = null;
    private SFGUID aNd = null;
    private float bwi = 0.0f;
    private float bwj = 0.0f;
    private Map btk = kvs.cgz();
    private Map btj = kvs.cgz();
    private int bwk = 0;
    private int bwl = 0;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;
    private String fG = null;
    private ibv bwm = null;
    private bkq bwn = null;
    private Map bwo = kvs.cgz();
    private Map bwp = kvs.cgz();
    private boolean bwq = false;
    private SFCityType bwr = SFCityType.ClanCity;
    private fsj bws = null;

    public bbv(bkq bkq2) {
        assert (bkq2 != null);
        this.bwn = bkq2;
        this.bwm = new ibv(this.bwn.Lz());
    }

    public void initialize() {
        this.bwm.setGUID(this.bwn.getMessageDelegator().DT());
        this.bwm.c(this);
        this.bwn.getMessageDelegator().a(this.bwm);
    }

    public void cleanUp() {
        if (this.bwm.getGUID() != null) {
            this.bwn.getMessageDelegator().bv(this.bwm.getGUID());
        }
        for (SFGUID sFGUID : this.bwo.values()) {
            this.bwn.getMessageDelegator().gA(sFGUID);
        }
        for (SFGUID sFGUID : this.bwp.values()) {
            this.bwn.getMessageDelegator().gA(sFGUID);
        }
    }

    public void Ii() {
        for (Object object : this.bwm.bAS()) {
            SFGUID sFGUID = bvd.dO((SFGUID)object);
            this.g(sFGUID, false);
        }
        for (Object object : this.bwn.Lz().Dc().values()) {
            if (!((bxt)object).uC()) continue;
            this.g(((bxt)object).YO(), true);
        }
    }

    public void a(hr hr2) {
        this.bwm.a(hr2);
    }

    public SFGUID AY() {
        return this.aNd;
    }

    public void bB(SFGUID sFGUID) {
        this.aNd = sFGUID;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }

    public SFVector3 zl() {
        return this.aHb;
    }

    public void E(SFVector3 sFVector3) {
        this.aHb = sFVector3;
    }

    public float zn() {
        return this.aHc;
    }

    public void bp(float f2) {
        this.aHc = f2;
    }

    public int Ij() {
        return this.bwk;
    }

    public void gR(int n2) {
        this.bwk = n2;
    }

    public float Ik() {
        return this.bwj;
    }

    public void bW(float f2) {
        this.bwj = f2;
    }

    public void a(int[] nArray, float[] fArray) {
        if (nArray == null || fArray == null) {
            return;
        }
        assert (nArray.length == fArray.length);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            this.btk.put(nArray[i2], Float.valueOf(fArray[i2]));
        }
    }

    public void b(int[] nArray, float[] fArray) {
        boolean bl2 = this.a(this.btk, nArray, fArray, true);
    }

    public void c(int[] nArray, float[] fArray) {
        if (nArray == null || fArray == null) {
            return;
        }
        assert (nArray.length == fArray.length);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            this.btj.put(nArray[i2], Float.valueOf(fArray[i2]));
            this.a(nArray[i2], fArray[i2], false);
        }
    }

    public void d(int[] nArray, float[] fArray) {
        boolean bl2 = this.a(this.btj, nArray, fArray, false);
    }

    private boolean a(Map map2, int[] nArray, float[] fArray, boolean bl2) {
        boolean bl3 = false;
        assert (nArray != null);
        assert (fArray != null);
        assert (nArray.length == fArray.length);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n2 = nArray[i2];
            float f2 = fArray[i2];
            if (map2.containsKey(n2)) {
                if (((Float)map2.get(n2)).floatValue() == f2) continue;
                bl3 = true;
                this.b(n2, f2, bl2);
                map2.remove(n2);
                map2.put(n2, Float.valueOf(f2));
                continue;
            }
            bl3 = true;
            map2.put(n2, Float.valueOf(f2));
            this.a(n2, f2, bl2);
        }
        if (map2.size() != nArray.length) {
            Iterator iterator = map2.keySet().iterator();
            while (iterator.hasNext()) {
                Integer n3 = (Integer)iterator.next();
                boolean bl4 = false;
                for (int i3 = 0; i3 < nArray.length; ++i3) {
                    if (n3 != nArray[i3]) continue;
                    bl4 = true;
                    break;
                }
                if (bl4) continue;
                bl3 = true;
                this.h(n3, bl2);
                iterator.remove();
            }
        }
        return bl3;
    }

    private void f(SFGUID sFGUID, boolean bl2) {
        int n2;
        if (bl2 && this.btk.isEmpty()) {
            return;
        }
        if (!bl2 && this.btj.isEmpty()) {
            return;
        }
        int n3 = 0;
        Map map2 = null;
        if (bl2) {
            map2 = this.btk;
            n3 = this.btk.size();
        } else {
            map2 = this.btj;
            n3 = this.btj.size();
        }
        dsr[] dsrArray = new dsr[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            dsrArray[n2] = new dsr();
        }
        n2 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            SFGUID sFGUID2 = null;
            sFGUID2 = bl2 ? this.gT((Integer)entry.getKey()) : this.gS((Integer)entry.getKey());
            dsr dsr2 = dsrArray[n2];
            dsr2.setGUID(sFGUID2);
            dsr2.bm(-2.0);
            dsr2.Cb(6);
            dsr2.jU(this.bwn.Lz().getGUID());
            dsr2.Cd(lft.leB);
            dsr2.lR((Integer)entry.getKey());
            dsr2.kF(2);
            bei bei2 = (bei)hsj.bvG().pi((Integer)entry.getKey());
            assert (bei2 != null);
            assert (bei2.Kl() != null);
            assert (bei2.Kl().length == 1);
            dsr2.fU(bei2.Kl()[0].AttributeType);
            dsr2.fd(((Float)entry.getValue()).floatValue());
            dsr2.ff(((Float)entry.getValue()).floatValue());
            dsr2.ab(bei2.getType());
            if (bl2) {
                dsr2.Ce(arc.aUe);
            } else {
                dsr2.Ce(arc.aUf);
            }
            ++n2;
        }
        knr knr2 = (knr)this.bwn.getMessageDelegator().a(5377, this.bwn.getGUID(), sFGUID);
        knr2.hXf = true;
        knr2.kCX = dsrArray;
        this.bwn.getMessageDelegator().w(knr2);
    }

    private void g(SFGUID sFGUID, boolean bl2) {
        if (!bl2 && this.btj.isEmpty()) {
            return;
        }
        if (bl2 && this.btk.isEmpty()) {
            return;
        }
        int n2 = 0;
        Map map2 = null;
        if (bl2) {
            map2 = this.btk;
            n2 = this.btk.size();
        } else {
            map2 = this.btj;
            n2 = this.btj.size();
        }
        SFGUID[] sFGUIDArray = new SFGUID[n2];
        int n3 = 0;
        for (Integer n4 : map2.keySet()) {
            sFGUIDArray[n3] = bl2 ? this.gT(n4) : this.gS(n4);
            ++n3;
        }
        hgs hgs2 = (hgs)this.bwn.getMessageDelegator().a(5379, this.bwn.getGUID(), sFGUID);
        hgs2.apW = sFGUIDArray;
        hgs2.hXf = true;
        hgs2.aCq = null;
        this.bwn.getMessageDelegator().w(hgs2);
    }

    private void a(int n2, float f2, boolean bl2) {
        SFGUID sFGUID = null;
        sFGUID = bl2 ? this.gT(n2) : this.gS(n2);
        dsr[] dsrArray = new dsr[]{new dsr()};
        dsr dsr2 = dsrArray[0];
        dsr2.setGUID(sFGUID);
        dsr2.bm(-2.0);
        dsr2.Cb(6);
        dsr2.jU(this.bwn.Lz().getGUID());
        dsr2.Cd(lft.leB);
        dsr2.lR(n2);
        dsr2.kF(2);
        bei bei2 = (bei)hsj.bvG().pi(n2);
        assert (bei2 != null);
        assert (bei2.Kl() != null);
        assert (bei2.Kl().length == 1);
        dsr2.fU(bei2.Kl()[0].AttributeType);
        dsr2.fd(f2);
        dsr2.ff(f2);
        dsr2.ab(bei2.getType());
        if (bl2) {
            dsr2.Ce(arc.aUe);
        } else {
            dsr2.Ce(arc.aUf);
        }
        if (bl2) {
            for (bxt bxt2 : this.bwn.Lz().Dc().values()) {
                if (!bxt2.uC()) continue;
                knr knr2 = (knr)this.bwn.getMessageDelegator().a(5377, this.bwn.getGUID(), bxt2.YO());
                knr2.hXf = true;
                knr2.kCX = dsrArray;
                this.bwn.getMessageDelegator().w(knr2);
            }
        } else {
            for (SFGUID sFGUID2 : this.bwm.bAS()) {
                SFGUID sFGUID3 = bvd.dO(sFGUID2);
                knr knr3 = (knr)this.bwn.getMessageDelegator().a(5377, this.bwn.getGUID(), sFGUID3);
                knr3.hXf = true;
                knr3.kCX = dsrArray;
                this.bwn.getMessageDelegator().w(knr3);
            }
        }
    }

    private void h(int n2, boolean bl2) {
        SFGUID[] sFGUIDArray = new SFGUID[]{bl2 ? this.gT(n2) : this.gS(n2)};
        for (SFGUID sFGUID : this.bwm.bAS()) {
            SFGUID sFGUID2 = bvd.dO(sFGUID);
            hgs hgs2 = (hgs)this.bwn.getMessageDelegator().a(5379, this.bwn.getGUID(), sFGUID2);
            hgs2.apW = sFGUIDArray;
            hgs2.hXf = true;
            hgs2.aCq = null;
            this.bwn.getMessageDelegator().w(hgs2);
        }
    }

    private void b(int n2, float f2, boolean bl2) {
        SFGUID sFGUID = null;
        sFGUID = bl2 ? this.gT(n2) : this.gS(n2);
        for (SFGUID sFGUID2 : this.bwm.bAS()) {
            SFGUID sFGUID3 = bvd.dO(sFGUID2);
            ecs ecs2 = (ecs)this.bwn.getMessageDelegator().a(5380, this.bwn.getGUID(), sFGUID3);
            ecs2.WM = sFGUID;
            ecs2.eCU = f2;
            this.bwn.getMessageDelegator().w(ecs2);
        }
    }

    private SFGUID gS(int n2) {
        if (this.bwo.containsKey(n2)) {
            return (SFGUID)this.bwo.get(n2);
        }
        SFGUID sFGUID = this.bwn.getMessageDelegator().DT();
        this.bwo.put(n2, sFGUID);
        return sFGUID;
    }

    private SFGUID gT(int n2) {
        if (this.bwp.containsKey(n2)) {
            return (SFGUID)this.bwp.get(n2);
        }
        SFGUID sFGUID = this.bwn.getMessageDelegator().DT();
        this.bwp.put(n2, sFGUID);
        return sFGUID;
    }

    public int Il() {
        return this.bwl;
    }

    public void gU(int n2) {
        this.bwl = n2;
    }

    public float Im() {
        return this.bwi;
    }

    public void bX(float f2) {
        this.bwi = f2;
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        this.fG = string;
        if (this.fG != null) {
            this.bws = new fsj(this.fG);
        }
    }

    private boolean In() {
        return !this.btj.isEmpty();
    }

    public void cz(SFGUID sFGUID) {
        if (!this.In()) {
            return;
        }
        SFGUID sFGUID2 = bvd.dO(sFGUID);
        this.f(sFGUID2, false);
    }

    public void cA(SFGUID sFGUID) {
        if (!this.In()) {
            return;
        }
        SFGUID sFGUID2 = bvd.dO(sFGUID);
        this.g(sFGUID2, false);
    }

    public void cB(SFGUID sFGUID) {
        this.g(sFGUID, false);
        this.bwm.cB(sFGUID);
    }

    public void cC(SFGUID sFGUID) {
        this.f(sFGUID, true);
    }

    public void cD(SFGUID sFGUID) {
        this.g(sFGUID, true);
    }

    public void cE(SFGUID sFGUID) {
        this.f(sFGUID, true);
        this.bwm.cE(sFGUID);
    }

    public boolean Io() {
        return this.bwq;
    }

    public void cb(boolean bl2) {
        this.bwq = bl2;
    }

    public fsj Ip() {
        return this.bws;
    }

    public SFCityType Iq() {
        return this.bwr;
    }

    public void a(SFCityType sFCityType) {
        this.bwr = sFCityType;
    }
}

