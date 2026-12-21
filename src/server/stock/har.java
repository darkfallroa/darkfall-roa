// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class har {
    private static final boolean hQU = true;
    private kna epB = null;
    private Map epC = kvs.cgz();
    private aji hQV = null;
    private ajo hQW = null;

    public har(kna kna2) {
        assert (kna2 != null);
        assert (kna2.getGUID() != null);
        this.epB = kna2;
        dyn dyn2 = new dyn();
        dyn2.setGUID(this.epB.getGUID());
        this.hQV = new aji();
        this.hQV.a(dyn2);
    }

    public final Map aoX() {
        return this.epC;
    }

    public final boolean bnq() {
        return this.iz(this.hQV.xA().getGUID());
    }

    public final boolean bnr() {
        if (this.hQW == null) {
            return false;
        }
        boolean bl2 = this.a(this.hQV.xA().getGUID(), this.hQW);
        if (!bl2) {
            return false;
        }
        this.hQW = null;
        return true;
    }

    public final boolean bns() {
        return this.la(false);
    }

    public final boolean la(boolean bl2) {
        if (this.hQW != null) {
            return false;
        }
        if (bl2 && this.bnt()) {
            return false;
        }
        this.hQW = this.iA(this.hQV.xA().getGUID());
        return this.hQW != null;
    }

    public final boolean ix(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (this.iz(sFGUID)) {
            return false;
        }
        aji aji2 = this.fp(sFGUID);
        if (aji2 != null) {
            assert (aji2.xA() != null);
            assert (aji2.xA() instanceof dyn);
            assert (((dyn)aji2.xA()).axF() == null);
            if (aji2.xB()) {
                return false;
            }
        }
        return true;
    }

    public final ajo iy(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (!this.epB.lZ(sFGUID)) {
            return null;
        }
        this.bnu();
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            return null;
        }
        assert (aji2.xA() != null);
        assert (aji2.xA() instanceof dyn);
        dyn dyn2 = (dyn)aji2.xA();
        if (dyn2.axF() == null) {
            return null;
        }
        return dyn2.axF().rZ;
    }

    public final boolean bnt() {
        this.bnu();
        return this.hQV.xB();
    }

    public final boolean iz(SFGUID sFGUID) {
        return this.q(sFGUID, true);
    }

    public final boolean q(SFGUID sFGUID, boolean bl2) {
        if (sFGUID == null) {
            return false;
        }
        if (!this.epB.lZ(sFGUID)) {
            return false;
        }
        this.bnu();
        akp akp2 = this.epB.ccW().fl(sFGUID);
        if (akp2 == null) {
            return false;
        }
        int n2 = akp2.ye().size();
        for (int i2 = 0; i2 < n2; ++i2) {
            aji aji2;
            aji aji3 = (aji)akp2.ye().get(i2);
            SFGUID sFGUID2 = aji3.xA().getGUID();
            if (i2 == n2 - 1) {
                assert (aji3.xA() instanceof agl);
                assert (aji3.xA().getGUID().equals(this.epB.getGUID()));
                if (!bl2) break;
            }
            if ((aji2 = this.fp(sFGUID2)) == null) continue;
            assert (aji2.xA() != null);
            assert (aji2.xA().getGUID() != null);
            assert (aji2.xA() instanceof dyn);
            dyn dyn2 = (dyn)aji2.xA();
            if (dyn2.axF() == null) continue;
            return true;
        }
        return false;
    }

    public final boolean a(SFGUID sFGUID, ajo ajo2) {
        if (sFGUID == null) {
            return false;
        }
        if (ajo2 == null) {
            return false;
        }
        this.bnu();
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            return false;
        }
        assert (aji2.xA() != null);
        assert (aji2.xA() instanceof dyn);
        dyn dyn2 = (dyn)aji2.xA();
        if (dyn2.axF() == null) {
            return false;
        }
        if (!dyn2.axF().ivk.equals(sFGUID)) {
            return false;
        }
        if (!dyn2.axF().rZ.equals(ajo2)) {
            return false;
        }
        dyn2.a(null);
        return true;
    }

    public final ajo iA(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (this.iz(sFGUID)) {
            return null;
        }
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            aji2 = this.iB(sFGUID);
            if (aji2 == null) {
                return null;
            }
        } else {
            assert (aji2.xA() != null);
            assert (aji2.xA() instanceof dyn);
            assert (((dyn)aji2.xA()).axF() == null);
            if (aji2.xB()) {
                return null;
            }
        }
        dyn dyn2 = (dyn)aji2.xA();
        dyn2.a(new hrc(sFGUID));
        return dyn2.axF().rZ;
    }

    public final boolean b(SFGUID sFGUID, ajo ajo2) {
        if (sFGUID == null) {
            return false;
        }
        if (ajo2 == null) {
            return false;
        }
        ajo ajo3 = this.iy(sFGUID);
        if (ajo3 == null) {
            return false;
        }
        return ajo3.equals(ajo2);
    }

    private void bnu() {
        assert (this.hQV != null);
        assert (this.hQV.xA() != null);
        this.k(this.hQV);
    }

    private boolean k(aji aji2) {
        Object object;
        assert (aji2 != null);
        assert (aji2.xA() != null);
        assert (aji2.xA() instanceof dyn);
        if (aji2.xB()) {
            object = aji2.xz().iterator();
            while (object.hasNext()) {
                aji aji3 = (aji)object.next();
                boolean bl2 = this.k(aji3);
                if (!bl2) continue;
                dyn dyn2 = (dyn)aji3.xA();
                assert (!dyn2.axG());
                assert (this.epC.containsKey(dyn2.getGUID()));
                this.epC.remove(aji3.xA().getGUID());
                object.remove();
            }
        }
        if (((dyn)(object = (dyn)aji2.xA())).axG()) {
            return false;
        }
        return !aji2.xB();
    }

    private aji iB(SFGUID sFGUID) {
        assert (sFGUID != null);
        akp akp2 = this.epB.ccW().fl(sFGUID);
        if (akp2 == null) {
            return null;
        }
        aji aji2 = null;
        for (int i2 = 0; i2 < akp2.ye().size(); ++i2) {
            aji aji3 = (aji)akp2.ye().get(i2);
            assert (aji3.xA() != null);
            assert (aji3.xA().getGUID() != null);
            aji aji4 = this.fp(aji3.xA().getGUID());
            if (aji4 != null) {
                assert (aji2 != null);
                assert (aji2.xA() != null);
                assert (aji2.xA().getGUID() != null);
                assert (aji2.xA() instanceof dyn);
                assert (((dyn)aji2.xA()).axF() == null);
                aji4.b(aji2);
                break;
            }
            dyn dyn2 = new dyn();
            dyn2.setGUID(aji3.xA().getGUID());
            aji4 = new aji();
            aji4.a(dyn2);
            dyn2.l(aji4);
            this.epC.put(dyn2.getGUID(), aji4);
            if (aji2 != null) {
                aji4.b(aji2);
            }
            aji2 = aji4;
        }
        aji aji5 = this.fp(sFGUID);
        assert (aji5 != null);
        assert (aji5.xA() != null);
        assert (aji5.xA().getGUID().equals(sFGUID));
        assert (aji5.xy() != null);
        return aji5;
    }

    private aji fp(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (this.hQV.xA().getGUID() != null && this.hQV.xA().getGUID().equals(sFGUID)) {
            return this.hQV;
        }
        return (aji)this.epC.get(sFGUID);
    }
}

