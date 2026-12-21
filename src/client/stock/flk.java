// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class flk
extends fln {
    public static final int ahps = 1;
    public static final int ahpt = 2;
    public static final int ahpu = 4;
    public static final int ahpv = 8;
    public static final int ahpw = 16;
    public static final int ahpx = 32;
    public static final int ahpy = 64;
    public static final int ahpz = 128;
    public static final int ahqa = 256;
    public static final int ahqb = 512;
    public static final int ahqc = 1024;
    public static final int ahqd = 2048;
    public static final int ahqe = 4096;
    private int ahqf;
    private SFVector3 zrj;
    private SFVector3 ahqg;
    private SFVector3 ahqh;
    private SFVector3 zrm;
    private float zrs;
    private SFColorRGBA zrp;
    private float zrr;
    private String zri;
    private boolean Visible;
    private boolean Active;
    private SFVector3 zrw = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 zrx = new SFVector3(0.0f, 0.0f, 0.0f);

    public flk() {
        super(1797);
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

    public SFVector3 juh() {
        return this.ahqg;
    }

    public void agi(SFVector3 sFVector3) {
        this.ahqg = sFVector3;
    }

    public SFVector3 jui() {
        return this.ahqh;
    }

    public void agj(SFVector3 sFVector3) {
        this.ahqh = sFVector3;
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

    public SFVector3 jug() {
        return this.zrw;
    }

    public void agg(SFVector3 sFVector3) {
        this.zrw = sFVector3;
    }

    public SFVector3 juo() {
        return this.zrx;
    }

    public void agf(SFVector3 sFVector3) {
        this.zrx = sFVector3;
    }
}

