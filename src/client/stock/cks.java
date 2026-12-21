// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;

public class cks {
    public static final int ptj = -1;
    public static final int ptk = 1000;
    public static final float ptl = 0.0f;
    public static final float ptm = 4.0f;
    public static final float ptn = 0.0f;
    public static final double pto = Math.PI;
    public static final float ptp = 0.0f;
    public static final double ptq = Math.PI;
    public static final float ptr = 0.0f;
    public static final float pts = 5.0f;
    public static final float ptt = 0.0f;
    public static final float ptu = 100.0f;
    public static final float ptv = 0.0f;
    public static final float ptw = 50.0f;
    public static final float ptx = 0.0f;
    public static final float pty = 10.0f;
    public static final float ptz = 0.0f;
    public static final float pua = 50.0f;
    private int ResourceType = -1;
    private String pub = "";
    private int puc = -1;
    private String pud = "";
    private int pue = -1;
    private float puf = -1.0f;
    private int pug = -1;
    private int puh = -1;
    private float mut = -1.0f;
    private int pui = -1;
    private float puj = 0.0f;
    private float puk = 0.0f;
    private float pul = 0.0f;
    private float pum = 0.0f;
    private float pun = 0.0f;
    private float etu = -1.0f;
    private float puo = 0.0f;
    private float pup = 0.0f;
    private float puq = 0.0f;
    private String pur = "";
    private String pus = "";
    private String put = "";
    private String puu = "";
    private String puv = "";
    private String puw = "";
    private String pux = "";
    private String puy = "";
    private String puz = "";
    private int pva = -1;
    private int pvb = -1;
    private int pvc = -1;
    private int pvd = -1;
    private int pve = -1;
    private int pvf = -1;
    private int pvg = -1;
    private int pvh = -1;
    private int pvi = -1;
    private boolean pvj = false;

    public void clj() {
        this.pva = SFSpecialEffectConstants.ago(this.pur);
        if (this.pva <= 0) assert (false);
        this.pvb = SFSpecialEffectConstants.ago(this.pus);
        if (this.pvb <= 0) assert (false);
        this.pvc = SFSpecialEffectConstants.ago(this.put);
        if (this.pvc <= 0) assert (false);
        this.pvd = SFSpecialEffectConstants.ago(this.puu);
        if (this.pvd <= 0) assert (false);
        this.pve = SFSpecialEffectConstants.ago(this.puv);
        if (this.pve <= 0) assert (false);
        this.pvh = SFSpecialEffectConstants.ago(this.puy);
        if (this.pvh <= 0) assert (false);
        this.pvf = SFSpecialEffectConstants.ago(this.puw);
        if (this.pvf <= 0) assert (false);
        this.pvi = this.puz != null && !this.puz.equals("") ? SFSpecialEffectConstants.ago(this.puz) : -1;
        this.puc = cyo.aph(this.pub);
        if (this.puc <= 0) assert (false);
        if (this.pux != "") {
            this.pvg = SFSpecialEffectConstants.ago(this.pux);
            if (this.pvg <= 0) assert (false);
        }
    }

    public float eyh() {
        return this.mut;
    }

    public void agq(float f) {
        this.mut = f;
    }

    public int gfx() {
        return this.pug;
    }

    public void ben(int n) {
        this.pug = n;
    }

    public float gfy() {
        return this.puf;
    }

    public void aie(float f) {
        this.puf = f;
    }

    public int gfz() {
        return this.pue;
    }

    public void beo(int n) {
        this.pue = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public String gga() {
        return this.pud;
    }

    public void amu(String string) {
        this.pud = string;
    }

    public float ggb() {
        return this.pum;
    }

    public void aif(float f) {
        this.pum = f;
    }

    public int ggc() {
        return this.pui;
    }

    public void bep(int n) {
        this.pui = n;
    }

    public float ggd() {
        return this.puj;
    }

    public void aig(float f) {
        this.puj = f;
    }

    public float gge() {
        return this.pul;
    }

    public void aih(float f) {
        this.pul = f;
    }

    public float ggf() {
        return this.puk;
    }

    public void aii(float f) {
        this.puk = f;
    }

    public float ggg() {
        return this.pun;
    }

    public void aij(float f) {
        this.pun = f;
    }

    public int ggh() {
        return this.puh;
    }

    public void beq(int n) {
        this.puh = n;
    }

    public String ggi() {
        return this.pus;
    }

    public void amv(String string) {
        this.pus = string;
    }

    public String ggj() {
        return this.put;
    }

    public void amw(String string) {
        this.put = string;
    }

    public String ggk() {
        return this.pur;
    }

    public void amx(String string) {
        this.pur = string;
    }

    public String ggl() {
        return this.puu;
    }

    public void amy(String string) {
        this.puu = string;
    }

    public String ggm() {
        return this.puv;
    }

    public void amz(String string) {
        this.puv = string;
    }

    public String ggn() {
        return this.puw;
    }

    public void ana(String string) {
        this.puw = string;
    }

    public int ggo() {
        return this.pvb;
    }

    public int ggp() {
        return this.pve;
    }

    public int ggq() {
        return this.pvf;
    }

    public int ggr() {
        return this.pvc;
    }

    public int ggs() {
        return this.pvd;
    }

    public int ggt() {
        return this.pva;
    }

    public int ggu() {
        return this.puc;
    }

    public String ggv() {
        return this.pub;
    }

    public void anb(String string) {
        this.pub = string;
    }

    public boolean ggw() {
        return this.pvj;
    }

    public void anh(boolean bl) {
        this.pvj = bl;
    }

    public String ggx() {
        return this.pux;
    }

    public void anc(String string) {
        this.pux = string;
    }

    public int ggy() {
        return this.pvg;
    }

    public void ber(int n) {
        this.pvg = n;
    }

    public float ggz() {
        return this.etu;
    }

    public void aik(float f) {
        this.etu = f;
    }

    public float gha() {
        return this.puo;
    }

    public void ail(float f) {
        this.puo = f;
    }

    public float ghb() {
        return this.pup;
    }

    public void aim(float f) {
        this.pup = f;
    }

    public String ghc() {
        return this.puy;
    }

    public void and(String string) {
        this.puy = string;
    }

    public int ghd() {
        return this.pvh;
    }

    public float ghe() {
        return this.puq;
    }

    public void ain(float f) {
        this.puq = f;
    }

    public final String ghf() {
        return this.puz;
    }

    public final void ane(String string) {
        this.puz = string;
    }

    public final int ghg() {
        return this.pvi;
    }
}

