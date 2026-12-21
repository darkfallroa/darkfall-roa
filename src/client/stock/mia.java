// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class mia
extends mid {
    public static final int bkuh = 1;
    public static final int bkui = 2;
    public static final int bkuj = 4;
    public static final int bkuk = 8;
    public static final int bkul = 16;
    public static final int bkum = 32;
    public static final int bkun = 64;
    public static final int bkuo = 128;
    public static final int bkup = 256;
    public static final int bkuq = 512;
    public static final int bkur = 1024;
    public static final int bkus = 2048;
    public static final int bkut = 4096;
    public static final int bkuu = 8192;
    public static final int bkuv = 16384;
    private int ahqf;
    private String zri;
    private SFVector3 zrj;
    private float zrs;
    private nir zrk;
    private nir zrl;
    private SFColorRGBA zrp;
    private float zrr;
    private boolean Visible;
    private boolean Active;
    private SFVector3 zrm;
    private SFColorRGBA zrq;
    private float zrt;
    private nir zro;
    private SFVector3 zrn;

    mia() {
        this.clt(1800);
    }

    public int lbd() {
        return this.ahqf;
    }

    public void cnw(int n) {
        this.ahqf = n;
    }

    public SFVector3 jub() {
        return this.zrj;
    }

    public void agh(SFVector3 sFVector3) {
        this.zrj = sFVector3;
    }

    public nir rdy() {
        return this.zrk;
    }

    public void abq(nir nir2) {
        this.zrk = nir2;
    }

    public nir rdz() {
        return this.zrl;
    }

    public void abr(nir nir2) {
        this.zrl = nir2;
    }

    public SFVector3 juj() {
        return this.zrm;
    }

    public void agk(SFVector3 sFVector3) {
        this.zrm = sFVector3;
    }

    public float juk() {
        return this.zrs;
    }

    public void app(float f) {
        this.zrs = f;
    }

    public SFColorRGBA jul() {
        return this.zrp;
    }

    public void aao(SFColorRGBA sFColorRGBA) {
        this.zrp = sFColorRGBA;
    }

    public float jum() {
        return this.zrr;
    }

    public void apq(float f) {
        this.zrr = f;
    }

    public String getXMLName() {
        return this.zri;
    }

    public void setXMLName(String string) {
        this.zri = string;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public SFColorRGBA jud() {
        return this.zrq;
    }

    public void aan(SFColorRGBA sFColorRGBA) {
        this.zrq = sFColorRGBA;
    }

    public float juc() {
        return this.zrt;
    }

    public void apo(float f) {
        this.zrt = f;
    }

    public nir jue() {
        return this.zro;
    }

    public void abp(nir nir2) {
        this.zro = nir2;
    }

    public SFVector3 getScale() {
        return this.zrn;
    }

    public void setScale(SFVector3 sFVector3) {
        this.zrn = sFVector3;
    }

    @Override
    public String toString() {
        return nfe.abr(this);
    }

    public String blw(String string) {
        return null;
    }
}

