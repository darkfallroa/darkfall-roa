// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cjd {
    private int dGA = 0;
    private int dGB = 0;
    private int dGC = 0;
    private SFGUID[] dGD = null;
    private int dGE = 0;
    private boolean dGF = false;
    private bdf nH = null;
    private exv MessageDelegator = null;
    private boolean dGG = false;
    private int dGH = -1;
    private int dGI = 0;
    private int dGJ = 0;
    private final boolean dGK;

    public cjd(boolean bl2) {
        this.dGK = bl2;
    }

    public void d(String string, int n2, int n3) {
        dqc dqc2;
        assert (this.nH != null);
        this.dGJ = 0;
        this.dGH = n3;
        if (this.dGH <= 0) {
            return;
        }
        assert (this.dGH > 0);
        this.dGG = true;
        Map map2 = ezk.iG(this.nH.getFileName());
        if (map2 == null) {
            this.dGJ = 0;
            return;
        }
        String[] stringArray = ezk.aLb();
        this.dGI = ezk.iF(string);
        if (this.dGI < 0) {
            this.dGJ = 0;
            return;
        }
        for (int i2 = 0; i2 < n2 && (dqc2 = (dqc)map2.get(stringArray[this.dGI + i2])) != null; ++i2) {
            this.dGJ = i2 + 1;
        }
    }

    public void e(String string, int n2, int n3) {
        dqc dqc2;
        assert (this.nH != null);
        this.dGE = n3;
        this.dGB = 0;
        Map map2 = ezk.iG(this.nH.getFileName());
        if (map2 == null) {
            this.dGB = 0;
            return;
        }
        String[] stringArray = ezk.aLb();
        this.dGC = ezk.iF(string);
        if (this.dGC < 0) {
            this.dGB = 0;
            return;
        }
        for (int i2 = 0; i2 < n2 && (dqc2 = (dqc)map2.get(stringArray[this.dGC + i2])) != null; ++i2) {
            this.dGB = i2 + 1;
        }
    }

    private int dz(float f2) {
        return this.dGE;
    }

    public void c(efr efr2, float f2) {
        if (this.dGB <= 0) {
            return;
        }
        if (this.nH == null) {
            return;
        }
        float f3 = efr2.OX();
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > f2) {
            f3 = f2;
        }
        float f4 = f3 / f2;
        float f5 = 1.0f - f4;
        float f6 = this.dGB;
        int n2 = (int)(f6 * f5);
        int n3 = this.dGA;
        if (n2 > this.dGB) {
            n2 = this.dGB;
        }
        if (n3 == n2) {
            return;
        }
        int n4 = 0;
        int n5 = 0;
        boolean bl2 = true;
        if (n2 > n3) {
            n4 = n2 - n3;
            n5 = n3 + n4;
            assert (n5 <= this.dGB);
        } else {
            n4 = n3 - n2;
            n5 = n3 - n4;
            assert (n5 >= 0);
            bl2 = false;
        }
        assert (n4 != 0);
        if (bl2) {
            int n6 = 0;
            for (int i2 = this.dGA; i2 < n5; ++i2) {
                ++n6;
                this.h(i2, f4);
            }
            this.dGA += n6;
        } else {
            int n7 = 0;
            for (int i3 = this.dGA; i3 > 0 && i3 > n5; --i3) {
                ++n7;
                this.lA(i3 - 1);
            }
            this.dGA -= n7;
        }
    }

    private void h(int n2, float f2) {
        SFGUID sFGUID = this.MessageDelegator.bk(bvd.cUT);
        if (this.dGD == null) {
            this.dGD = new SFGUID[this.dGB];
            for (int i2 = 0; i2 < this.dGB; ++i2) {
                this.dGD[i2] = null;
            }
        }
        SFGUID sFGUID2 = null;
        Map map2 = null;
        sFGUID2 = this.nH.getGUID();
        map2 = ezk.iG(this.nH.getFileName());
        this.dGD[n2] = sFGUID;
        assert (map2 != null);
        assert (sFGUID2 != null);
        String[] stringArray = ezk.aLb();
        int n3 = this.dGC;
        dqc dqc2 = (dqc)map2.get(stringArray[n3 + n2]);
        assert (dqc2 != null);
        int n4 = this.dz(f2);
        assert (n4 > 0);
        SFGUID sFGUID3 = bvd.cZb;
        if (this.isServerObject()) {
            sFGUID3 = bvd.cZc;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.nH.getGUID(), sFGUID3);
        gmp2.setSpecialEffectType(n4);
        gmp2.setSourceObjectGUID(null);
        gmp2.setTargetObjectGUID(sFGUID2);
        SFVector3 sFVector3 = new SFVector3(dqc2.kD());
        gmp2.setTargetPosition(sFVector3);
        gmp2.fL(sFGUID);
        this.MessageDelegator.w(gmp2);
    }

    private void lA(int n2) {
        assert (this.dGD != null);
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = null;
        sFGUID = this.dGD[n2];
        assert (sFGUID != null);
        this.dGD[n2] = null;
        sFGUID2 = this.nH.getGUID();
        SFGUID sFGUID3 = bvd.cZb;
        if (this.isServerObject()) {
            sFGUID3 = bvd.cZc;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.nH.getGUID(), sFGUID3);
        cvu2.eer = 1;
        cvu2.kl = sFGUID;
        this.MessageDelegator.w(cvu2);
    }

    public void kill() {
        if (!this.dGG) {
            return;
        }
        if (this.dGJ <= 0) {
            return;
        }
        if (this.nH == null) {
            return;
        }
        Map map2 = null;
        map2 = ezk.iG(this.nH.getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        for (int i2 = 0; i2 < this.dGJ; ++i2) {
            dqc dqc2 = (dqc)map2.get(stringArray[this.dGI + i2]);
            assert (dqc2 != null);
            assert (this.dGH > 0);
            SFGUID sFGUID = bvd.cZb;
            if (this.isServerObject()) {
                sFGUID = bvd.cZc;
            }
            gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.nH.getGUID(), sFGUID);
            gmp2.setSpecialEffectType(this.dGH);
            gmp2.setSourceObjectGUID(null);
            gmp2.setTargetObjectGUID(null);
            SFVector3 sFVector3 = new SFVector3(dqc2.kD());
            sFVector3.add(this.nH.Js());
            gmp2.setTargetPosition(sFVector3);
            this.MessageDelegator.w(gmp2);
        }
    }

    public void cleanUp() {
        if (this.dGD != null) {
            for (int i2 = 0; i2 < this.dGD.length; ++i2) {
                if (this.dGD[i2] == null) continue;
                SFGUID sFGUID = bvd.cZb;
                if (this.isServerObject()) {
                    sFGUID = bvd.cZc;
                }
                cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.nH.getGUID(), sFGUID);
                cvu2.eer = 1;
                cvu2.kl = this.dGD[i2];
                this.MessageDelegator.w(cvu2);
                this.dGD[i2] = null;
            }
            this.dGD = null;
        }
        this.kill();
    }

    public bdf bu() {
        return this.nH;
    }

    public void b(bdf bdf2) {
        this.nH = bdf2;
    }

    public exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public boolean aeu() {
        return this.dGF;
    }

    public void ev(boolean bl2) {
        this.dGF = bl2;
    }

    public final boolean isServerObject() {
        return this.dGK;
    }
}

