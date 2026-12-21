// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsTier;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class qvg {
    public static final int cjgb = 0;
    public static final int cjgc = 1;
    public static final int cjgd = 2;
    public static final int cjge = 3;
    public static final int cjgf = 4;
    public static final int cjgg = 5;
    private int cjgh;
    private SFBeneathTheRootsTier cjfh;
    private SFBeneathTheRootsArenaSize cjbz;
    private int State = 0;
    private double nkc;
    private double gfe;
    private SFVector3 aak;
    private String zjd;
    private SFGUID cjgi;
    private int cjgj = -1;
    private SFGUID pjv;
    private String cjgk;
    private String cjfi = "";
    private String cjgl = "";
    private String cjgm = "";

    public qvg(int n) {
        this.cjgh = n;
    }

    public String vrq() {
        return this.cjfi != null ? this.cjfi : "";
    }

    public String vsk() {
        return this.cjgl != null ? this.cjgl : "";
    }

    public String vsl() {
        return this.cjgm != null ? this.cjgm : "";
    }

    public boolean vsm() {
        return this.vrq().length() > 0 && this.vsk().length() > 0;
    }

    public void aak(String string, String string2, String string3) {
        this.cjfi = string != null ? string : "";
        this.cjgl = string2 != null ? string2 : "";
        this.cjgm = string3 != null ? string3 : "";
    }

    public void vsn() {
        this.cjfi = "";
        this.cjgl = "";
        this.cjgm = "";
    }

    public int vso() {
        return this.cjgh;
    }

    public SFBeneathTheRootsTier vrp() {
        return this.cjfh;
    }

    public void aab(SFBeneathTheRootsTier sFBeneathTheRootsTier) {
        this.cjfh = sFBeneathTheRootsTier;
    }

    public SFBeneathTheRootsArenaSize vns() {
        return this.cjbz;
    }

    public void aaa(SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        this.cjbz = sFBeneathTheRootsArenaSize;
    }

    public int hcv() {
        return this.State;
    }

    public void cef(int n) {
        this.State = n;
    }

    public double vsp() {
        return this.nkc;
    }

    public void all(double d) {
        this.nkc = d;
    }

    public double jpe() {
        return this.gfe;
    }

    public void agc(double d) {
        this.gfe = d;
    }

    public SFVector3 cvt() {
        return this.aak;
    }

    public void aea(SFVector3 sFVector3) {
        this.aak = sFVector3;
    }

    public String jpf() {
        return this.zjd;
    }

    public void arx(String string) {
        this.zjd = string;
    }

    public SFGUID vsq() {
        return this.cjgi;
    }

    public void bru(SFGUID sFGUID) {
        this.cjgi = sFGUID;
    }

    public int vsr() {
        return this.cjgj;
    }

    public void eov(int n) {
        this.cjgj = n;
    }

    public SFGUID fzv() {
        return this.pjv;
    }

    public void bdg(SFGUID sFGUID) {
        this.pjv = sFGUID;
    }

    public String vss() {
        return this.cjgk;
    }

    public void cfd(String string) {
        this.cjgk = string;
    }

    public void aan(double d, double d2) {
        this.State = 0;
        this.nkc = d + d2;
        this.aak = null;
        this.zjd = null;
        this.cjgi = null;
        this.cjgj = -1;
        this.pjv = null;
        this.cjfh = null;
        this.cjbz = null;
        this.cjgk = null;
    }
}

