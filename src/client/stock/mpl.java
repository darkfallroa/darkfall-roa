// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mpl
extends mpu {
    public static final int bmtt = 1;
    public static final int bmtu = 2;
    public static final int bmtv = 4;
    public static final int bmtw = 8;
    public static final int bmtx = 16;
    public static final int bmty = 32;
    private int aksl;
    private float aksm;
    private SFGUID eer;
    private boolean akso;
    private boolean aksp;
    private String aksq;
    private String qno;
    private String XMLFileName;
    private String aksr;
    private String akss;
    private String akst;
    private boolean aksu;
    private float Scale = 1.0f;

    mpl() {
        this.bmvd = 4;
    }

    public int ltm() {
        return this.aksl;
    }

    public void cvv(int n) {
        this.aksl = n;
    }

    public float ltn() {
        return this.aksm;
    }

    public void ass(float f) {
        this.aksm = f;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public boolean lto() {
        return this.akso;
    }

    public void azw(boolean bl) {
        this.akso = bl;
    }

    public boolean ltp() {
        return this.aksp;
    }

    public void azx(boolean bl) {
        this.aksp = bl;
    }

    public String ltq() {
        return this.aksq;
    }

    public void axe(String string) {
        this.aksq = string;
    }

    public String kfe() {
        return this.qno;
    }

    public void ata(String string) {
        this.qno = string;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }

    public String ltr() {
        return this.aksr;
    }

    public void axf(String string) {
        this.aksr = string;
    }

    public String lts() {
        return this.akss;
    }

    public void axg(String string) {
        this.akss = string;
    }

    public String ltt() {
        return this.akst;
    }

    public void axh(String string) {
        this.akst = string;
    }

    public boolean ltu() {
        return this.aksu;
    }

    public void azy(boolean bl) {
        this.aksu = bl;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }
}

