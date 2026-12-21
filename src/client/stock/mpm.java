// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mpm
extends mpu {
    public static final int bmtz = 1;
    public static final int bmua = 2;
    private int akta;
    private int aktb;
    private int aktc;
    private String aah;
    private SFVector3 bmub;
    private ndz[] bmuc;

    mpm() {
        this.bmvd = 5;
    }

    public int ltz() {
        return this.aktb;
    }

    public void cvw(int n) {
        this.aktb = n;
    }

    public int lua() {
        return this.aktc;
    }

    public void cvx(int n) {
        this.aktc = n;
    }

    public ndz[] rmy() {
        return this.bmuc;
    }

    public void aaa(ndz[] ndzArray) {
        this.bmuc = ndzArray;
    }

    public int luc() {
        return this.akta;
    }

    public void cvy(int n) {
        this.akta = n;
    }

    public String gxm() {
        return this.aah;
    }

    public void avs(String string) {
        this.aah = string;
    }

    public SFVector3 rmz() {
        return this.bmub;
    }

    public void ait(SFVector3 sFVector3) {
        this.bmub = sFVector3;
    }
}

