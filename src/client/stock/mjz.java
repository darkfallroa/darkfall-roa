// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mjz
extends mkn {
    public static final int blix = 1;
    public static final int bliy = 2;
    public static final int bliz = 4;
    public static final int blja = 8;
    public static final int bljb = 16;
    public static final int bljc = 32;
    public static final int bljd = 64;
    public static final int blje = 0;
    public static final int bljf = 1;
    private int bljg;
    private boolean njs = false;
    private boolean Active;
    private boolean bljh;
    private nmm blji = null;
    private nir Rotation = null;
    private int ipk;
    private int bljj;
    private boolean bljk;
    public int bljl;
    public double bljm;
    public SFVector3 bljn;
    public nir bljo;
    public double bljp;
    public SFVector3 bljq;
    public nir bljr;

    public mjz() {
        this.clt(3348);
    }

    public void setType(int n) {
        this.bljg = n;
    }

    public int getType() {
        return this.bljg;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public boolean reg() {
        return this.njs;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public boolean qzv() {
        return this.Active;
    }

    public void bmq(boolean bl) {
        this.bljh = bl;
    }

    public boolean rgg() {
        return this.bljh;
    }

    public void aaa(nmm nmm2) {
        this.blji = nmm2;
    }

    public nmm rgh() {
        return this.blji;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void drb(int n) {
        this.ipk = n;
    }

    public int rgi() {
        return this.ipk;
    }

    public void drc(int n) {
        this.bljj = n;
    }

    public int rgj() {
        return this.bljj;
    }

    public void bmr(boolean bl) {
        this.bljk = bl;
    }

    public boolean rgk() {
        return this.bljk;
    }

    public int rgl() {
        return this.bljl;
    }

    public void drd(int n) {
        this.bljl = n;
    }

    public double rgm() {
        return this.bljm;
    }

    public void aii(double d) {
        this.bljm = d;
    }

    public SFVector3 rgn() {
        return this.bljn;
    }

    public void aig(SFVector3 sFVector3) {
        this.bljn = sFVector3;
    }

    public nir rgo() {
        return this.bljo;
    }

    public void ach(nir nir2) {
        this.bljo = nir2;
    }

    public double rgp() {
        return this.bljp;
    }

    public void aij(double d) {
        this.bljp = d;
    }

    public SFVector3 rgq() {
        return this.bljq;
    }

    public void aih(SFVector3 sFVector3) {
        this.bljq = sFVector3;
    }

    public nir rgr() {
        return this.bljr;
    }

    public void aci(nir nir2) {
        this.bljr = nir2;
    }
}

