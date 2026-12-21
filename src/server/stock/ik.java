// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ik {
    private int nD = -1;
    private SFGUID[] nE = null;
    private SFGUID[] nF = null;
    private SFGUID nG = null;
    private bdf nH = null;
    private exv MessageDelegator = null;
    private int nI = -1;
    private int nJ = -1;
    private int nK = -1;
    private int nL = 0;
    private int nM = 0;
    private int nN = 0;
    private int nO = 0;

    public bdf bu() {
        return this.nH;
    }

    public void b(bdf bdf2) {
        this.nH = bdf2;
    }

    public void b(String string, int n2) {
        this.nM = 0;
        if (string != null && n2 > 0) {
            this.nO = ezk.iF(string);
            this.nM = ezk.b(this.nH.getFileName(), string, n2, this.nO);
            if (this.nM > 0) {
                this.nF = new SFGUID[this.nM];
            }
        }
    }

    public void c(String string, int n2) {
        assert (string != null);
        this.nL = 0;
        this.nN = ezk.iF(string);
        if (this.nN < 0) {
            dkh.c(5, "SFMeshObjectAnimatorEffectManager", "setupKillEffects() Could not get start for this: " + this.nH.getFileName());
            assert (false);
            return;
        }
        this.nL = ezk.b(this.nH.getFileName(), string, n2, this.nN);
        if (this.nL > 0) {
            this.nE = new SFGUID[this.nL];
        }
    }

    public void b(SFVector3 sFVector3, jei jei2) {
        SFGUID sFGUID;
        SFVector3 sFVector32;
        gmp gmp2;
        Comparable comparable;
        int n2;
        dkh.c(0, "SFMeshObjectAnimatorEffectManager", "startAnimating() Starting the animationeffects: " + this.nL);
        Map map2 = null;
        map2 = ezk.iG(this.nH.getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        for (n2 = 0; n2 < this.nL; ++n2) {
            comparable = (dqc)map2.get(stringArray[this.nN + n2]);
            assert (comparable != null);
            assert (this.nI > 0);
            gmp2 = (gmp)this.MessageDelegator.a(13057, this.nH.getGUID(), bvd.cZb);
            gmp2.setSpecialEffectType(this.nI);
            gmp2.setSourceObjectGUID(null);
            gmp2.setTargetObjectGUID(null);
            sFVector32 = new SFVector3(((dqc)comparable).kD());
            sFVector32 = jei2.cx(sFVector32);
            sFVector32.add(sFVector3);
            gmp2.setTargetPosition(sFVector32);
            sFGUID = this.MessageDelegator.bk(bvd.cUT);
            gmp2.fL(sFGUID);
            this.MessageDelegator.w(gmp2);
            this.nE[n2] = sFGUID;
        }
        for (n2 = 0; n2 < this.nM; ++n2) {
            comparable = (dqc)map2.get(stringArray[this.nO + n2]);
            assert (comparable != null);
            assert (this.nJ > 0);
            gmp2 = (gmp)this.MessageDelegator.a(13057, this.nH.getGUID(), bvd.cZb);
            gmp2.setSpecialEffectType(this.nJ);
            gmp2.setSourceObjectGUID(null);
            gmp2.setTargetObjectGUID(null);
            sFVector32 = new SFVector3(((dqc)comparable).kD());
            sFVector32 = jei2.cx(sFVector32);
            sFVector32.add(sFVector3);
            gmp2.setTargetPosition(sFVector32);
            sFGUID = this.MessageDelegator.bk(bvd.cUT);
            gmp2.fL(sFGUID);
            this.MessageDelegator.w(gmp2);
            this.nF[n2] = sFGUID;
        }
        assert (this.nK > 0);
        gmp gmp3 = (gmp)this.MessageDelegator.a(13057, this.nH.getGUID(), bvd.cZb);
        gmp3.setSpecialEffectType(this.nK);
        gmp3.setSourceObjectGUID(null);
        gmp3.setTargetObjectGUID(null);
        gmp3.setTargetPosition(new SFVector3(sFVector3));
        comparable = this.MessageDelegator.bk(bvd.cUT);
        gmp3.fL((SFGUID)comparable);
        this.MessageDelegator.w(gmp3);
        this.nG = comparable;
    }

    public void cleanUp() {
        this.fX();
        this.fY();
        this.fZ();
    }

    private void fX() {
        if (this.nE == null) {
            return;
        }
        for (int i2 = 0; i2 < this.nL; ++i2) {
            assert (this.nE != null);
            if (this.nE[i2] == null) continue;
            cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.nH.getGUID(), bvd.cZb);
            cvu2.eer = 1;
            cvu2.kl = this.nE[i2];
            this.MessageDelegator.w(cvu2);
        }
        this.nE = null;
    }

    private void fY() {
        if (this.nF == null) {
            return;
        }
        for (int i2 = 0; i2 < this.nM; ++i2) {
            assert (this.nF != null);
            if (this.nF[i2] == null) continue;
            cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.nH.getGUID(), bvd.cZb);
            cvu2.eer = 1;
            cvu2.kl = this.nF[i2];
            this.MessageDelegator.w(cvu2);
        }
        this.nF = null;
    }

    private void fZ() {
        if (this.nG == null) {
            return;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.nH.getGUID(), bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.nG;
        this.MessageDelegator.w(cvu2);
        this.nG = null;
    }

    public void f(SFVector3 sFVector3) {
        this.fX();
        this.fY();
        this.fZ();
        if (this.nD <= 0) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.nH.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(this.nD);
        gmp2.setSourceObjectGUID(null);
        gmp2.setTargetObjectGUID(null);
        gmp2.setTargetPosition(new SFVector3(sFVector3));
        this.MessageDelegator.w(gmp2);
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

    public int gc() {
        return this.nK;
    }

    public void am(int n2) {
        this.nK = n2;
    }

    public int gd() {
        return this.nJ;
    }

    public void an(int n2) {
        this.nJ = n2;
    }
}

