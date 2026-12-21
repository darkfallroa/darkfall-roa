// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class hsd {
    private int ivT;
    private String ivU;
    private String ivV;
    private String ivW;
    private String ivX;
    private String ivY;
    private String ivZ;
    private String iwa;
    private String iwb;
    private String iwc;
    private String iwd;
    private String iwe;
    private String iwf;
    private String iwg;
    private String iwh;
    private String iwi;
    private float iwj;
    private float iwk;
    private float iwl;
    private String iwm = null;
    private String iwn = null;
    private String iwo = null;
    private String iwp = null;
    private String iwq = null;
    private String iwr = null;
    private String iws = null;
    private int iwt;
    private int iwu;
    private int iwv;
    private int iww;
    private int iwx;
    private int iwy;
    private int iwz;
    private int iwA;
    private int iwB;
    private int iwC;
    private int iwD;
    private int iwE;
    private int iwF;
    private int iwG;
    private float iwH;
    private int iwI;
    private float iwJ;
    private float iwK;
    private float iwL;
    private float iwM;
    private float iwN;
    private float iwO;
    private float iwP;
    private float iwQ;
    private float iwR;
    private float iwS;
    private float iwT;
    private float iwU;
    private List iwV = kvs.Il(20);

    public void mg(String string) {
        int n2 = this.a(string, true);
        this.iwV.add(new Integer(n2));
    }

    public String buA() {
        return hsj.bvJ().getName(this.ivT);
    }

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

    public String buE() {
        return this.iwa;
    }

    public void mk(String string) {
        this.iwa = string;
    }

    public String buF() {
        return this.iwb;
    }

    public void ml(String string) {
        this.iwb = string;
    }

    public String buG() {
        return this.iwc;
    }

    public void mm(String string) {
        this.iwc = string;
    }

    public String buH() {
        return this.iwd;
    }

    public void mn(String string) {
        this.iwd = string;
    }

    public String buI() {
        return this.iwe;
    }

    public void mo(String string) {
        this.iwe = string;
    }

    public String buJ() {
        return this.iwf;
    }

    public void mp(String string) {
        this.iwf = string;
    }

    public String buK() {
        return this.iwg;
    }

    public void mq(String string) {
        this.iwg = string;
    }

    public String buL() {
        return this.iwh;
    }

    public void mr(String string) {
        this.iwh = string;
    }

    public String buM() {
        return this.ivZ;
    }

    public void ms(String string) {
        this.ivZ = string;
    }

    public String buN() {
        return this.ivX;
    }

    public void mt(String string) {
        this.ivX = string;
    }

    public String buO() {
        return this.ivV;
    }

    public void mu(String string) {
        this.ivV = string;
    }

    public int buP() {
        return this.ivT;
    }

    public void Av(int n2) {
        this.ivT = n2;
    }

    public void akg() {
        this.buR();
        this.buQ();
    }

    private void buQ() {
        this.iwt = this.a(this.ivU, true);
        this.iwu = this.a(this.ivV, true);
        this.iwv = this.a(this.ivW, true);
        this.iww = this.a(this.ivX, true);
        this.iwx = this.a(this.ivY, true);
    }

    private void buR() {
        this.iwy = this.p(this.ivZ, false);
        this.iwz = this.p(this.iwa, false);
        this.iwA = this.p(this.iwb, false);
        this.iwB = this.p(this.iwc, false);
        this.iwC = this.p(this.iwd, false);
        this.iwD = this.p(this.iwe, false);
        this.iwE = this.p(this.iwf, false);
        this.iwF = this.p(this.iwg, false);
        this.iwG = this.p(this.iwh, false);
        this.iwI = this.p(this.iwi, false);
    }

    private int a(String string, boolean bl2) {
        int n2;
        if (string == null || string.equals("")) {
            if (!bl2) {
                return -1;
            }
            assert (false);
        }
        if ((n2 = lut.Q(string)) <= 0 && bl2) assert (false);
        return n2;
    }

    private int p(String string, boolean bl2) {
        int n2;
        if (string == null || string.equals("")) {
            if (!bl2) {
                return -1;
            }
            assert (false);
        }
        if ((n2 = hsj.bvJ().getType(string)) <= 0 && bl2) assert (false);
        return n2;
    }

    public int buS() {
        return this.iwx;
    }

    public void Aw(int n2) {
        this.iwx = n2;
    }

    public int buT() {
        return this.iwv;
    }

    public void Ax(int n2) {
        this.iwv = n2;
    }

    public int buU() {
        return this.iwu;
    }

    public void Ay(int n2) {
        this.iwu = n2;
    }

    public int buV() {
        return this.iwt;
    }

    public void Az(int n2) {
        this.iwt = n2;
    }

    public int buW() {
        return this.iwz;
    }

    public void AA(int n2) {
        this.iwz = n2;
    }

    public int buX() {
        return this.iwA;
    }

    public void AB(int n2) {
        this.iwA = n2;
    }

    public int buY() {
        return this.iwB;
    }

    public void AC(int n2) {
        this.iwB = n2;
    }

    public int buZ() {
        return this.iwC;
    }

    public void AD(int n2) {
        this.iwC = n2;
    }

    public int bva() {
        return this.iwD;
    }

    public void AE(int n2) {
        this.iwD = n2;
    }

    public int bvb() {
        return this.iwE;
    }

    public void AF(int n2) {
        this.iwE = n2;
    }

    public int bvc() {
        return this.iwF;
    }

    public void AG(int n2) {
        this.iwF = n2;
    }

    public int bvd() {
        return this.iwG;
    }

    public void AH(int n2) {
        this.iwG = n2;
    }

    public int bve() {
        return this.iwy;
    }

    public void AI(int n2) {
        this.iwy = n2;
    }

    public int bvf() {
        return this.iww;
    }

    public void AJ(int n2) {
        this.iww = n2;
    }

    public String bvg() {
        return this.iwn;
    }

    public void mv(String string) {
        this.iwn = string;
    }

    public String bvh() {
        return this.iwm;
    }

    public void mw(String string) {
        this.iwm = string;
    }

    public String bvi() {
        return this.iws;
    }

    public void mx(String string) {
        this.iws = string;
    }

    public String bvj() {
        return this.iwo;
    }

    public void my(String string) {
        this.iwo = string;
    }

    public String bvk() {
        return this.iwq;
    }

    public void mz(String string) {
        this.iwq = string;
    }

    public String bvl() {
        return this.iwp;
    }

    public void mA(String string) {
        this.iwp = string;
    }

    public String bvm() {
        return this.iwr;
    }

    public void mB(String string) {
        this.iwr = string;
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

    public String bvq() {
        return this.iwi;
    }

    public void mC(String string) {
        this.iwi = string;
    }

    public int bvr() {
        return this.iwI;
    }

    public void AK(int n2) {
        this.iwI = n2;
    }

    public float bvs() {
        return this.iwH;
    }

    public void hq(float f2) {
        this.iwH = f2;
    }

    public void hr(float f2) {
        this.iwJ = f2;
    }

    public float bvt() {
        return this.iwJ;
    }

    public void hs(float f2) {
        this.iwK = f2;
    }

    public float bvu() {
        return this.iwK;
    }

    public void ht(float f2) {
        this.iwL = f2;
    }

    public float bvv() {
        return this.iwL;
    }

    public void hu(float f2) {
        this.iwM = f2;
    }

    public float bvw() {
        return this.iwM;
    }

    public void hv(float f2) {
        this.iwN = f2;
    }

    public float bvx() {
        return this.iwN;
    }

    public void hw(float f2) {
        this.iwO = f2;
    }

    public float bvy() {
        return this.iwO;
    }

    public void hx(float f2) {
        this.iwP = f2;
    }

    public float bvz() {
        return this.iwP;
    }

    public void hy(float f2) {
        this.iwQ = f2;
    }

    public float bvA() {
        return this.iwQ;
    }

    public void hz(float f2) {
        this.iwR = f2;
    }

    public float bvB() {
        return this.iwR;
    }

    public void hA(float f2) {
        this.iwS = f2;
    }

    public float bvC() {
        return this.iwS;
    }

    public void hB(float f2) {
        this.iwT = f2;
    }

    public float bvD() {
        return this.iwT;
    }

    public void hC(float f2) {
        this.iwU = f2;
    }

    public float bvE() {
        return this.iwU;
    }
}

