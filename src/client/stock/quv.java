// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaBuff;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsTier;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class quv {
    public static final int cjaw = 0;
    public static final int cjax = 1;
    public static final int cjay = 2;
    public static final int cjaz = 3;
    public static final int cjba = 4;
    public static final int cjbb = 5;
    public static final int cjbc = 6;
    private static final String[] cjbd = new String[]{"AVAILABLE", "PREPARING", "PVE_PHASE", "PVP_PHASE", "CLOSING", "COMPLETED", "CLEANUP"};
    private quw cjbe;
    private int State = 0;
    private qve cjbf;
    private qve cjbg;
    private SFBeneathTheRootsTier cjbh;
    private qvf cjbi;
    private double cjbj;
    private double cjbk;
    private double cjbl;
    private int cjbm;
    private float cjbn = 1.0f;
    private SFGUID[] cjbo = null;
    private boolean cjbp = false;
    private double cjbq = 0.0;
    private List cjbr = ner.rzj();
    private SFGUID ajmt;
    private SFGUID cjbs;
    private SFGUID cjbt;
    private int cjbu;
    private boolean cjbv;
    private boolean cjbw;
    private SFBeneathTheRootsArenaBuff cjbx = SFBeneathTheRootsArenaBuff.NONE;

    public quv(quw quw2) {
        this.cjbe = quw2;
        this.cjbf = new qve(0);
        this.cjbg = new qve(1);
    }

    public quw vnq() {
        return this.cjbe;
    }

    public int vnr() {
        return this.cjbe.vnr();
    }

    public SFBeneathTheRootsArenaSize vns() {
        return this.cjbe.vns();
    }

    public int hcv() {
        return this.State;
    }

    public String vnt() {
        if (this.State >= 0 && this.State < cjbd.length) {
            return cjbd[this.State];
        }
        return "UNKNOWN";
    }

    public void aaj(int n, double d) {
        this.State = n;
        this.cjbj = d;
    }

    public boolean isAvailable() {
        return this.State == 0;
    }

    public qve vnu() {
        return this.cjbf;
    }

    public qve vnv() {
        return this.cjbg;
    }

    public boolean vnw() {
        return this.cjbf.vry() > 0;
    }

    public boolean vnx() {
        return this.cjbg.vry() > 0;
    }

    public boolean vny() {
        return this.vnw() && this.vnx();
    }

    public SFBeneathTheRootsTier vnz() {
        return this.cjbh;
    }

    public void aaa(SFBeneathTheRootsTier sFBeneathTheRootsTier) {
        this.cjbh = sFBeneathTheRootsTier;
    }

    public qvf voa() {
        return this.cjbi;
    }

    public void aaa(qvf qvf2) {
        this.cjbi = qvf2;
    }

    public double vob() {
        return this.cjbj;
    }

    public double voc() {
        return this.cjbk;
    }

    public void ala(double d) {
        this.cjbk = d;
    }

    public double vod() {
        return this.cjbl;
    }

    public void alb(double d) {
        this.cjbl = d;
    }

    public int voe() {
        return this.cjbm;
    }

    public void vof() {
        ++this.cjbm;
    }

    public float vog() {
        return this.cjbn;
    }

    public void bdc(float f) {
        this.cjbn = Math.max(0.0f, f);
    }

    public void enw(int n) {
        this.cjbo = new SFGUID[n];
        this.cjbp = false;
        this.cjbq = 0.0;
    }

    public void abg(int n, SFGUID sFGUID) {
        if (this.cjbo == null || n < 0 || n >= this.cjbo.length) {
            return;
        }
        this.cjbo[n] = sFGUID;
    }

    public SFGUID[] voh() {
        return this.cjbo;
    }

    public boolean voi() {
        return this.cjbp;
    }

    public void bub(boolean bl) {
        this.cjbp = bl;
    }

    public double voj() {
        return this.cjbq;
    }

    public void alc(double d) {
        this.cjbq = d;
    }

    public List vok() {
        return this.cjbr;
    }

    public void brh(SFGUID sFGUID) {
        this.cjbr.add(sFGUID);
    }

    public SFGUID vol() {
        return this.ajmt;
    }

    public void bri(SFGUID sFGUID) {
        this.ajmt = sFGUID;
    }

    public SFGUID vom() {
        return this.cjbs;
    }

    public void brj(SFGUID sFGUID) {
        this.cjbs = sFGUID;
    }

    public SFGUID von() {
        return this.cjbt;
    }

    public void brk(SFGUID sFGUID) {
        this.cjbt = sFGUID;
    }

    public int voo() {
        return this.cjbu;
    }

    public void vop() {
        ++this.cjbu;
    }

    public boolean voq() {
        return this.cjbv;
    }

    public void buc(boolean bl) {
        this.cjbv = bl;
    }

    public boolean vor() {
        return this.cjbw;
    }

    public void bud(boolean bl) {
        this.cjbw = bl;
    }

    public SFBeneathTheRootsArenaBuff vos() {
        return this.cjbx;
    }

    public void aaa(SFBeneathTheRootsArenaBuff sFBeneathTheRootsArenaBuff) {
        this.cjbx = sFBeneathTheRootsArenaBuff;
    }

    public SFVector3 vot() {
        return this.cjbe.vot();
    }

    public float vou() {
        return this.cjbe.vou();
    }

    public SFVector3 vov() {
        return this.cjbe.vov();
    }

    public SFVector3 vow() {
        return this.cjbe.vow();
    }

    public SFVector3 vox() {
        return this.cjbe.vox();
    }

    public SFVector3 voy() {
        return this.cjbe.voy();
    }

    public boolean als(SFVector3 sFVector3) {
        SFVector3 sFVector32 = this.vot();
        if (sFVector32 == null || sFVector3 == null) {
            return true;
        }
        float f = sFVector3.x - sFVector32.x;
        float f2 = sFVector3.z - sFVector32.z;
        float f3 = f * f + f2 * f2;
        float f4 = this.cjbe.vou() * this.cjbn;
        return f3 <= f4 * f4;
    }

    public int alt(SFVector3 sFVector3) {
        SFVector3 sFVector32 = this.vot();
        if (sFVector32 == null || sFVector3 == null) {
            return 0;
        }
        float f = sFVector3.x - sFVector32.x;
        float f2 = sFVector3.z - sFVector32.z;
        float f3 = (float)Math.sqrt(f * f + f2 * f2);
        float f4 = this.cjbe.vou() * this.cjbn;
        float f5 = f4 + (this.cjbe.vou() - f4) * 0.5f;
        if (f3 <= f4) {
            return 0;
        }
        if (f3 <= f5) {
            return 1;
        }
        return 2;
    }

    public boolean brl(SFGUID sFGUID) {
        return this.cjbf.vrk().contains(sFGUID) || this.cjbg.vrk().contains(sFGUID);
    }

    public qve brm(SFGUID sFGUID) {
        if (this.cjbf.vrk().contains(sFGUID)) {
            return this.cjbf;
        }
        if (this.cjbg.vrk().contains(sFGUID)) {
            return this.cjbg;
        }
        return null;
    }

    public qve brn(SFGUID sFGUID) {
        if (this.cjbf.vrk().contains(sFGUID)) {
            return this.cjbg;
        }
        if (this.cjbg.vrk().contains(sFGUID)) {
            return this.cjbf;
        }
        return null;
    }

    public void aiq(double d) {
        this.cjbf.reset();
        this.cjbg.reset();
        this.cjbh = null;
        this.cjbi = null;
        this.cjbr.clear();
        this.ajmt = null;
        this.cjbs = null;
        this.cjbt = null;
        this.cjbu = 0;
        this.cjbv = false;
        this.cjbw = false;
        this.cjbx = SFBeneathTheRootsArenaBuff.NONE;
        this.cjbm = 0;
        this.cjbn = 1.0f;
        this.cjbo = null;
        this.cjbp = false;
        this.cjbq = 0.0;
        this.cjbl = 0.0;
        this.cjbk = 0.0;
        this.aaj(0, d);
    }
}

