// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;
import spenefett.util.SFVector3;

public class fcw
extends ivj {
    public static final int buL = 1;
    public static final int buM = 2;
    public static final int buN = 4;
    public static final int buO = 8;
    public static final int buP = 16;
    public static final int buQ = 32;
    public static final int buR = 64;
    public static final int ModifyPosition = 128;
    public static final int buS = 256;
    public static final int buT = 512;
    public static final int buU = 1024;
    public static final int buV = 2048;
    public static final int buW = 4096;
    public static final int buX = 8192;
    protected int cpc = 0;
    protected SFColor Sg = new SFColor();
    protected SFColor Sh = new SFColor();
    protected SFColor Si = new SFColor();
    protected float Range = 0.0f;
    protected float aoH = 0.0f;
    protected float eic = 0.0f;
    protected float eid = 0.0f;
    protected SFVector3 aoG = new SFVector3();
    protected SFVector3 Direction = new SFVector3();
    protected SFVector3 Position = new SFVector3();
    protected boolean fWT = false;

    fcw() {
        super(1537);
    }

    public int aNb() {
        return this.cpc;
    }

    public void sD(int n2) {
        this.cpc = n2;
    }

    public SFColor nS() {
        return this.Sg;
    }

    public void a(SFColor sFColor) {
        this.Sg = sFColor;
    }

    public SFColor nO() {
        return this.Sh;
    }

    public void b(SFColor sFColor) {
        this.Sh = sFColor;
    }

    public SFColor nP() {
        return this.Si;
    }

    public void c(SFColor sFColor) {
        this.Si = sFColor;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f2) {
        this.Range = f2;
    }

    public SFVector3 uV() {
        return this.aoG;
    }

    public void w(SFVector3 sFVector3) {
        this.aoG = sFVector3;
    }

    public float uW() {
        return this.aoH;
    }

    public void aP(float f2) {
        this.aoH = f2;
    }

    public float amq() {
        return this.eic;
    }

    public void es(float f2) {
        this.eic = f2;
    }

    public float amr() {
        return this.eid;
    }

    public void et(float f2) {
        this.eid = f2;
    }

    public boolean aNc() {
        return this.fWT;
    }

    public void iw(boolean bl2) {
        this.fWT = bl2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }
}

