// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class miq
extends min {
    public static int bkxt = 1;
    public static int bkxu = 2;
    public static int aiow = 4;
    public static int ModifyPosition = 8;
    public static int ModifyRotation = 16;
    public static int ajop = 32;
    public static int bkxv = 64;
    public static int ahpq = 128;
    public static int bkxw = 256;
    public static int bkxx = 512;
    private int bkxy = 0;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private int bkxz = 0;
    private float Radius = 1.0f;
    private SFVector3 zrn = null;
    private String kyl = null;
    private boolean njs = false;
    private boolean zwd = true;
    private boolean bkya = true;
    private SFColorRGBA bkyb = null;

    miq() {
        this.clt(1541);
    }

    public void aaa(miq miq2) {
        this.bkxy = miq2.bkxy;
        this.Position = miq2.Position;
        this.Rotation = miq2.Rotation;
        this.bkxz = miq2.bkxz;
        this.Radius = miq2.Radius;
        this.zrn = miq2.zrn;
        this.kyl = miq2.kyl;
        this.njs = miq2.njs;
        this.zwd = miq2.zwd;
        this.bkya = miq2.bkya;
        this.bkyb = miq2.bkyb;
        super.aaa(miq2);
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public int getColorNumber() {
        return this.bkxz;
    }

    public void setColorNumber(int n) {
        this.bkxz = n;
    }

    public String getMeshName() {
        return this.kyl;
    }

    public void setMeshName(String string) {
        this.kyl = string;
    }

    public boolean isOn() {
        return this.zwd;
    }

    public void setOn(boolean bl) {
        this.zwd = bl;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public SFVector3 getScale() {
        return this.zrn;
    }

    public void setScale(SFVector3 sFVector3) {
        this.zrn = sFVector3;
    }

    public int rem() {
        return this.bkxy;
    }

    public void dqf(int n) {
        this.bkxy = n;
    }

    public SFColorRGBA ren() {
        return this.bkyb;
    }

    public void acm(SFColorRGBA sFColorRGBA) {
        this.bkyb = sFColorRGBA;
    }

    public boolean isStaticGeometryOnly() {
        return this.bkya;
    }

    public void setStaticGeometryOnly(boolean bl) {
        this.bkya = bl;
    }
}

