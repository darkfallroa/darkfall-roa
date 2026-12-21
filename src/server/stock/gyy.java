// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gyy
extends fhc
implements hbm {
    public static final int hOt = 0;
    public static final int hOu = 1;
    public static final int hOv = 2;
    public static final int hOw = 3;
    public static final int hOx = 4;
    public static final int hOy = 5;
    public static final int hOz = 6;
    public static final int hOA = 7;
    public static final int hOB = 8;
    public static final int hOC = 9;
    public static final int hOD = 10;
    public static final int hOE = 11;
    public static final int hOF = 12;
    public static final int hOG = 13;
    public static final int hOH = 14;
    public static final int hOI = 15;
    public static final int hOJ = 16;
    private int bu = -1;
    private int iE = -1;
    private SFGUID kT = null;
    private String cV = null;
    private int hOK = -1;
    private int hOL = -1;
    private boolean hOM = false;

    gyy() {
        super(12832);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int dx() {
        return this.iE;
    }

    public void R(int n2) {
        this.iE = n2;
    }

    public SFGUID yc() {
        return this.kT;
    }

    public void bq(SFGUID sFGUID) {
        this.kT = sFGUID;
    }

    public String kQ() {
        return this.cV;
    }

    public void al(String string) {
        this.cV = string;
    }

    public int bmj() {
        return this.hOK;
    }

    public void yi(int n2) {
        this.hOK = n2;
    }

    public int bmk() {
        return this.hOL;
    }

    public void yj(int n2) {
        this.hOL = n2;
    }

    public boolean bml() {
        return this.hOM;
    }

    public void kX(boolean bl2) {
        this.hOM = bl2;
    }
}

