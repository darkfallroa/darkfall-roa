// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class mhw
extends mid {
    public static final int bkte = 1;
    public static final int bktf = 2;
    public static final int bktg = 4;
    public static final int bkth = 8;
    public static final int bkti = 16;
    public static final int bktj = 32;
    private int ahpk;
    private float zqg;
    private SFColorRGBA zqi;
    private float zqh;
    private SFColorRGBA zqj;

    mhw() {
        this.clt(1798);
        this.zqi = SFColorRGBA.BRIGHT_WHITE;
        this.zqj = SFColorRGBA.BRIGHT_WHITE;
    }

    public int lbb() {
        return this.ahpk;
    }

    public void cnu(int n) {
        this.ahpk = n;
    }

    public float jtv() {
        return this.zqg;
    }

    public void afj(float f) {
        this.zqg = f;
    }

    public float jtw() {
        return this.zqh;
    }

    public void afi(float f) {
        this.zqh = f;
    }

    public SFColorRGBA jtx() {
        return this.zqi;
    }

    public void aaf(SFColorRGBA sFColorRGBA) {
        this.zqi = sFColorRGBA;
    }

    public SFColorRGBA jty() {
        return this.zqj;
    }

    public void aam(SFColorRGBA sFColorRGBA) {
        this.zqj = sFColorRGBA;
    }

    @Override
    public String toString() {
        return null;
    }

    private static String dps(int n) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n = mhw.aaa(stringBuilder, n, 1, "NewAtmosphere");
        n = mhw.aaa(stringBuilder, n, 2, "DeleteAtmosphere");
        n = mhw.aaa(stringBuilder, n, 4, "ModifyCloudCover");
        n = mhw.aaa(stringBuilder, n, 8, "ModifyCloudColor");
        n = mhw.aaa(stringBuilder, n, 16, "ModifyCloudThickness");
        if ((n = mhw.aaa(stringBuilder, n, 32, "ModifyAtmosphericLight")) != 0) {
            assert (false) : n;
            stringBuilder.append("+" + n);
        }
        return stringBuilder.toString();
    }
}

