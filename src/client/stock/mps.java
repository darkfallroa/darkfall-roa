// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mps
extends mpu {
    public static final int bmum = 1;
    public static final int bmun = 2;
    public static final int bmuo = 4;
    public static final int bmup = 8;
    public static final int bmuq = 16;
    public static final int bmur = 32;
    public static final int bmus = 64;
    public static final int bmut = 128;
    public static final int bmuu = 256;
    public static final int bmuv = 512;
    public static final int bmuw = 1024;
    public static final int bmux = 2048;
    public static final int bmuy = 4096;
    public static final int bmuz = 8192;
    public static final int bmva = 16384;
    public static final int bmvb = 32768;
    public static final int bmvc = 65536;
    private int aktx;
    public String TextureName;
    public String kyl;
    public String oia;
    public String akty;
    public String aktz;
    public String akua;
    public String akub;
    public String akuc;
    private boolean akpx;

    mps() {
        this.bmvd = 12;
    }

    public String lus() {
        return this.akty;
    }

    public void axr(String string) {
        this.akty = string;
    }

    public String lut() {
        return this.aktz;
    }

    public void axs(String string) {
        this.aktz = string;
    }

    public String luu() {
        return this.akub;
    }

    public void axt(String string) {
        this.akub = string;
    }

    public String luv() {
        return this.akuc;
    }

    public void axu(String string) {
        this.akuc = string;
    }

    public String luw() {
        return this.akua;
    }

    public void axv(String string) {
        this.akua = string;
    }

    public String getMeshName() {
        return this.kyl;
    }

    public void setMeshName(String string) {
        this.kyl = string;
    }

    public int lux() {
        return this.aktx;
    }

    public void cwc(int n) {
        this.aktx = n;
    }

    public String gtz() {
        return this.oia;
    }

    public void setShaderName(String string) {
        this.oia = string;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean lsj() {
        return this.akpx;
    }

    public void azr(boolean bl) {
        this.akpx = bl;
    }
}

