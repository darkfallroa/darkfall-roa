// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gik {
    private int nD = -1;
    private SFGUID[] nE = null;
    private izh gcE = null;
    private exv MessageDelegator = null;
    private int nI = -1;
    private int nL = 0;
    private int nN = 0;

    public void v(String string, int n2) {
        dqc dqc2;
        this.nL = 0;
        Map map2 = ezk.iG(this.gcE.getMeshXML());
        if (map2 == null) {
            dkh.c(0, "SFWorldObjectDamageEffectManager", "setupKillEffects() NO attachpointmap for this: " + this.gcE.getMeshXML());
            assert (false);
            return;
        }
        String[] stringArray = ezk.aLb();
        this.nN = ezk.iF(string);
        if (this.nN < 0) {
            dkh.c(5, "SFWorldObjectDamageEffectManager", "setupKillEffects() Could not get start for this: " + this.gcE.getMeshXML());
            assert (false);
            return;
        }
        for (int i2 = 0; i2 < n2 && (dqc2 = (dqc)map2.get(stringArray[this.nN + i2])) != null; ++i2) {
            this.nL = i2 + 1;
        }
        if (this.nL > 0) {
            this.nE = new SFGUID[this.nL];
        }
    }

    public void bJ(SFVector3 sFVector3) {
        dkh.c(0, "SFWorldObjectAnimatorEffectManager", "startAnimating() Starting the animationeffects: " + this.nL);
        Map map2 = null;
        map2 = ezk.iG(this.gcE.getMeshXML());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        for (int i2 = 0; i2 < this.nL; ++i2) {
            dqc dqc2 = (dqc)map2.get(stringArray[this.nN + i2]);
            assert (dqc2 != null);
            assert (this.nI > 0);
            gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.gcE.getGUID(), bvd.cZb);
            gmp2.setSpecialEffectType(this.nI);
            gmp2.setSourceObjectGUID(null);
            gmp2.setTargetObjectGUID(null);
            SFVector3 sFVector32 = new SFVector3(dqc2.kD());
            sFVector32.add(sFVector3);
            gmp2.setTargetPosition(sFVector32);
            dkh.c(0, "SFWorldObjectAnimatorEffectManager", "startAnimating() Setting Up at this pos:" + dqc2.kD());
            SFGUID sFGUID = this.MessageDelegator.bk(bvd.cUT);
            gmp2.fL(sFGUID);
            this.MessageDelegator.w(gmp2);
            this.nE[i2] = sFGUID;
        }
    }

    public void cleanUp() {
        this.fX();
    }

    private void fX() {
        if (this.nE == null) {
            return;
        }
        for (int i2 = 0; i2 < this.nL; ++i2) {
            assert (this.nE != null);
            assert (this.nE[i2] != null);
            cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.gcE.getGUID(), bvd.cZb);
            cvu2.eer = 1;
            cvu2.kl = this.nE[i2];
            this.MessageDelegator.w(cvu2);
        }
        this.nE = null;
    }

    public void f(SFVector3 sFVector3) {
        this.fX();
        if (this.nD <= 0) {
            return;
        }
        Map map2 = null;
        map2 = ezk.iG(this.gcE.getMeshXML());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        for (int i2 = 0; i2 < this.nL; ++i2) {
            dqc dqc2 = (dqc)map2.get(stringArray[this.nN + i2]);
            assert (dqc2 != null);
            assert (this.nD > 0);
            gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.gcE.getGUID(), bvd.cZb);
            gmp2.setSpecialEffectType(this.nD);
            gmp2.setSourceObjectGUID(null);
            gmp2.setTargetObjectGUID(null);
            SFVector3 sFVector32 = new SFVector3(dqc2.kD());
            sFVector32.add(sFVector3);
            gmp2.setTargetPosition(sFVector32);
            this.MessageDelegator.w(gmp2);
        }
    }

    public int ga() {
        return this.nI;
    }

    public void ak(int n2) {
        this.nI = n2;
    }

    public exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public int gb() {
        return this.nD;
    }

    public void al(int n2) {
        this.nD = n2;
    }

    public izh aOR() {
        return this.gcE;
    }

    public void c(izh izh2) {
        this.gcE = izh2;
    }
}

