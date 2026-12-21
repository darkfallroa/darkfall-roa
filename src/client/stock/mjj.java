// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mjj
extends mje {
    public static final int blci = 1;
    public static final int blcj = 2;
    public static final int blck = 16;
    public static final int blcl = 32;
    public static final int blcm = 64;
    public static final int blcn = 128;
    public static final int blco = 256;
    public static final int blcp = 512;
    public static final int blcq = 1024;
    private int Type = 0;
    private int[] blcr = null;
    private boolean blcs = false;
    private boolean pso = false;
    private boolean pst;
    private boolean psu;
    private int psv;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private float Scale = 1.0f;
    private boolean psw;
    private boolean psx;
    public int bkoy = 0;
    private int psy;
    private float psz;
    private float Radius;
    private int blct = 10;
    private SFVector3 pta = null;
    private float ptb;

    public mjj() {
        this.clt(1037);
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public int[] rff() {
        return this.blcr;
    }

    public void acw(int[] nArray) {
        this.blcr = nArray;
    }

    public void anc(boolean bl) {
        this.pso = bl;
    }

    public boolean rfg() {
        return this.pso;
    }

    public void ang(boolean bl) {
        this.pst = bl;
    }

    public boolean rfh() {
        return this.pst;
    }

    public void bml(boolean bl) {
        this.psu = bl;
    }

    public boolean rfi() {
        return this.psu;
    }

    public void dqq(int n) {
        this.psv = n;
    }

    public int rfj() {
        return this.psv;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public void dqr(int n) {
        this.psy = n;
    }

    public int rfk() {
        return this.psy;
    }

    public void awt(float f) {
        this.psz = f;
    }

    public float rfl() {
        return this.psz;
    }

    public void bmm(boolean bl) {
        this.psw = bl;
    }

    public boolean rfm() {
        return this.psw;
    }

    public void bmn(boolean bl) {
        this.psx = bl;
    }

    public boolean rfn() {
        return this.psx;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void dqs(int n) {
        this.blct = n;
    }

    public int rfo() {
        return this.blct;
    }

    public void aeb(SFVector3 sFVector3) {
        this.pta = sFVector3;
    }

    public SFVector3 gfw() {
        return this.pta;
    }

    public void awu(float f) {
        this.ptb = f;
    }

    public float rfp() {
        return this.ptb;
    }

    public final boolean rfq() {
        return this.blcs;
    }

    public final void bmo(boolean bl) {
        this.blcs = bl;
    }
}

