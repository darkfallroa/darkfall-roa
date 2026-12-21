// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ijq {
    private int iTY = -1;
    private String ivU = "";
    private int iwt = 0;
    private String ivY = "";
    private int iwx = 0;
    private String ivX = "";
    private int iTZ = 0;
    private String ivW = "";
    private int iwv = 0;
    private String ivV = "";
    private int iwu = 0;
    private String iUa = "";
    private int iUb = 0;
    private String lJU = "";
    private int lJV = 0;
    private String iUc = "";
    private String iUd = "";
    private String iUe = "";
    private String iUf = "";
    private String iwm = null;
    private String iwn = null;
    private String iwo = null;
    private String iwp = null;
    private String iwq = null;
    private String iwr = null;
    private String iws = null;
    private float iwj;
    private float iwk;
    private float iwl;
    private float amF = 0.1f;
    private float fVG = 0.1f;
    private float MaxVelocity = 0.1f;
    private float fVH = 0.1f;
    private float fVI = 0.1f;
    private float fVJ = 0.1f;
    private float fVK = 0.1f;
    private float iUg = 0.0f;
    private float iUh = 0.0f;
    private float iUi = 0.0f;
    private float iUj = 0.0f;
    private int iUk = -1;
    private int iUl = -1;

    public String buB() {
        return this.ivY;
    }

    public void mh(String string) {
        this.ivY = string;
    }

    public String buC() {
        return this.ivW;
    }

    public void mi(String string) {
        this.ivW = string;
    }

    public String buD() {
        return this.ivU;
    }

    public void mj(String string) {
        this.ivU = string;
    }

    public String buN() {
        return this.ivX;
    }

    public void mt(String string) {
        this.ivX = string;
    }

    public int bFk() {
        return this.iTY;
    }

    public void CS(int n2) {
        this.iTY = n2;
    }

    public String bFl() {
        return hsj.bvJ().getName(this.iTY);
    }

    public String bFm() {
        return this.iUa;
    }

    public void nG(String string) {
        this.iUa = string;
    }

    public void akg() {
        this.buR();
        this.buQ();
    }

    private int p(String string, boolean bl2) {
        int n2;
        if (string == null || string.equals("")) {
            if (!bl2) {
                return -1;
            }
            dkh.c(5, "SFWaterVesselInfo", "getResourceType() Unknown ResourceName: " + string);
            assert (false);
        }
        if ((n2 = hsj.bvJ().getType(string)) <= 0 && bl2) {
            dkh.c(5, "SFWaterVesselInfo", "getResourceType() Unknown ResourceName: " + string);
            assert (false);
        }
        return n2;
    }

    private void buR() {
        this.iUk = this.p(this.iUc, false);
        this.iUl = this.p(this.iUd, false);
    }

    private void buQ() {
        this.iwt = lut.Q(this.ivU);
        if (this.iwt <= 0) {
            dkh.c(5, "SFWaterVesselInfo", "checkEffectValues() Unknown Effect: " + this.ivU);
            assert (false);
        }
        this.iTZ = lut.Q(this.ivX);
        if (this.iTZ <= 0) {
            dkh.c(5, "SFWaterVesselInfo", "checkEffectValues() Unknown Effect: " + this.ivX);
            assert (false);
        }
        this.iwu = lut.Q(this.ivV);
        if (this.iwu <= 0) {
            dkh.c(5, "SFWaterVesselInfo", "checkEffectValues() Unknown Effect: " + this.ivV);
            assert (false);
        }
        this.iwv = lut.Q(this.ivW);
        if (this.iwv <= 0) {
            dkh.c(5, "SFWaterVesselInfo", "checkEffectValues() Unknown Effect: " + this.ivW);
            assert (false);
        }
        this.iUb = lut.Q(this.iUa);
        if (this.iUb <= 0) {
            dkh.c(5, "SFWaterVesselInfo", "checkEffectValues() Unknown Effect: " + this.iUa);
            assert (false);
        }
        this.iwx = lut.Q(this.ivY);
        if (this.iwx <= 0) {
            dkh.c(5, "SFWaterVesselInfo", "checkEffectValues() Unknown Effect: " + this.ivY);
            assert (false);
        }
        this.lJV = lut.Q(this.lJU);
        if (this.iwx <= 0) {
            dkh.c(5, "SFWaterVesselInfo", "checkEffectValues() Unknown Effect: " + this.lJU);
            assert (false);
        }
    }

    public int buT() {
        return this.iwv;
    }

    public int bFn() {
        return this.iUb;
    }

    public int buV() {
        return this.iwt;
    }

    public int bFo() {
        return this.iTZ;
    }

    public String buO() {
        return this.ivV;
    }

    public void mu(String string) {
        this.ivV = string;
    }

    public int buU() {
        return this.iwu;
    }

    public String bFp() {
        return this.iUf;
    }

    public void nH(String string) {
        this.iUf = string;
    }

    public String bFq() {
        return this.iUe;
    }

    public void nI(String string) {
        this.iUe = string;
    }

    public float bvn() {
        return this.iwj;
    }

    public void hn(float f2) {
        this.iwj = f2;
    }

    public float bvo() {
        return this.iwk;
    }

    public void ho(float f2) {
        this.iwk = f2;
    }

    public float bvp() {
        return this.iwl;
    }

    public void hp(float f2) {
        this.iwl = f2;
    }

    public float aKC() {
        return this.amF;
    }

    public void fO(float f2) {
        this.amF = f2;
    }

    public float aMK() {
        return this.fVG;
    }

    public void fX(float f2) {
        this.fVG = f2;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f2) {
        this.MaxVelocity = f2;
    }

    public float aML() {
        return this.fVI;
    }

    public void fY(float f2) {
        this.fVI = f2;
    }

    public float aMM() {
        return this.fVJ;
    }

    public void fZ(float f2) {
        this.fVJ = f2;
    }

    public float aMN() {
        return this.fVK;
    }

    public void ga(float f2) {
        this.fVK = f2;
    }

    public String bFr() {
        return this.iUc;
    }

    public void nJ(String string) {
        this.iUc = string;
    }

    public String bFs() {
        return this.iUd;
    }

    public void nK(String string) {
        this.iUd = string;
    }

    public int bFt() {
        return this.iUk;
    }

    public void CT(int n2) {
        this.iUk = n2;
    }

    public int bFu() {
        return this.iUl;
    }

    public void CU(int n2) {
        this.iUl = n2;
    }

    public String bvh() {
        return this.iwm;
    }

    public void mw(String string) {
        this.iwm = string;
    }

    public String bvg() {
        return this.iwn;
    }

    public void mv(String string) {
        this.iwn = string;
    }

    public String bvj() {
        return this.iwo;
    }

    public void my(String string) {
        this.iwo = string;
    }

    public String bvl() {
        return this.iwp;
    }

    public void mA(String string) {
        this.iwp = string;
    }

    public String bvk() {
        return this.iwq;
    }

    public void mz(String string) {
        this.iwq = string;
    }

    public String bvm() {
        return this.iwr;
    }

    public void mB(String string) {
        this.iwr = string;
    }

    public String bvi() {
        return this.iws;
    }

    public void mx(String string) {
        this.iws = string;
    }

    public float bFv() {
        return this.iUg;
    }

    public void hZ(float f2) {
        this.iUg = f2;
    }

    public float bFw() {
        return this.iUh;
    }

    public void ia(float f2) {
        this.iUh = f2;
    }

    public float bFx() {
        return this.iUi;
    }

    public void ib(float f2) {
        this.iUi = f2;
    }

    public float bFy() {
        return this.iUj;
    }

    public void ic(float f2) {
        this.iUj = f2;
    }

    public int buS() {
        return this.iwx;
    }

    public float aMO() {
        return this.fVH;
    }

    public void gb(float f2) {
        this.fVH = f2;
    }

    public final int cwq() {
        return this.lJV;
    }

    public final String cwr() {
        return this.lJU;
    }

    public final void su(String string) {
        this.lJU = string;
    }
}

