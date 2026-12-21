// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class mig
extends mid {
    public static final int bkvs = 1;
    public static final int bkvt = 2;
    public static final int bkvu = 4;
    public static final int bkvv = 8;
    public static final int bkvw = 16;
    public static final int bkvx = 32;
    public static final int bkvy = 64;
    public static final int bkvz = 128;
    public static final int bkwa = 256;
    public static final int bkwb = 512;
    public static final int bkwc = 1;
    public static final int bkwd = 2;
    public static final int bkwe = 3;
    public static final int bkwf = 4;
    public static final int bkwg = 5;
    protected int ahrm = 0;
    protected SFColorRGBA zuh = SFColorRGBA.BRIGHT_WHITE;
    protected float rvd = 0.0f;
    protected float rve = 0.0f;
    protected boolean zum = false;
    protected float zui = 0.0f;
    protected boolean zuj = false;
    protected boolean zuk = false;
    protected int ahrn = 0;
    protected boolean bkwh;
    protected SFGUID ayg = SFGUID.DUMMY_GUID;

    mig() {
        this.clt(1794);
    }

    public float jvj() {
        return this.rvd;
    }

    public void afl(float f) {
        this.rvd = f;
    }

    public float jvk() {
        return this.rve;
    }

    public void afk(float f) {
        this.rve = f;
    }

    public boolean jvp() {
        return this.zum;
    }

    public void atx(boolean bl) {
        this.zum = bl;
    }

    public float jvl() {
        return this.zui;
    }

    public void afh(float f) {
        this.zui = f;
    }

    public boolean jvm() {
        return this.zuj;
    }

    public void atv(boolean bl) {
        this.zuj = bl;
    }

    public boolean jvn() {
        return this.zuk;
    }

    public void atw(boolean bl) {
        this.zuk = bl;
    }

    public int lbg() {
        return this.ahrm;
    }

    public void coa(int n) {
        this.ahrm = n;
    }

    public int lbh() {
        return this.ahrn;
    }

    public void cob(int n) {
        this.ahrn = n;
    }

    public SFColorRGBA jvi() {
        return this.zuh;
    }

    public void aae(SFColorRGBA sFColorRGBA) {
        this.zuh = sFColorRGBA;
    }

    public boolean red() {
        return this.bkwh;
    }

    public void bmh(boolean bl) {
        this.bkwh = bl;
    }

    public SFGUID krc() {
        return this.ayg;
    }

    public void bgk(SFGUID sFGUID) {
        this.ayg = sFGUID;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SFGlobalLinearFogRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("GlobalLinearFogRequestType=");
        stringBuilder.append(mig.dqa(this.ahrm));
        stringBuilder.append(",");
        stringBuilder.append("FogColor=");
        stringBuilder.append(this.zuh);
        stringBuilder.append(",");
        stringBuilder.append("FogStart=");
        stringBuilder.append(this.rvd);
        stringBuilder.append(",");
        stringBuilder.append("FogEnd=");
        stringBuilder.append(this.rve);
        stringBuilder.append(",");
        stringBuilder.append("FogOn=");
        stringBuilder.append(this.zum);
        stringBuilder.append(",");
        stringBuilder.append("FogDensity=");
        stringBuilder.append(this.zui);
        stringBuilder.append(",");
        stringBuilder.append("RangeBased=");
        stringBuilder.append(this.zuj);
        stringBuilder.append(",");
        stringBuilder.append("VertexFog=");
        stringBuilder.append(this.zuk);
        stringBuilder.append(",");
        stringBuilder.append("GlobalLinearFogMethod=");
        stringBuilder.append(mig.dpz(this.ahrn));
        stringBuilder.append(",");
        stringBuilder.append("UseCameraForFogStartEnd=");
        stringBuilder.append(this.bkwh);
        stringBuilder.append(",");
        stringBuilder.append("CamGUID=");
        stringBuilder.append(this.ayg);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String dpz(int n) {
        switch (n) {
            case 1: {
                return "LINEAR";
            }
            case 2: {
                return "EXP";
            }
            case 3: {
                return "EXP2";
            }
            case 4: {
                return "NO";
            }
            case 5: {
                return "DEFAULT";
            }
        }
        return "unknown(" + n + ")";
    }

    private static String dqa(int n) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n = mig.aaa(stringBuilder, n, 1, "NewFog");
        n = mig.aaa(stringBuilder, n, 2, "DeleteFog");
        n = mig.aaa(stringBuilder, n, 4, "ModifyFogColor");
        n = mig.aaa(stringBuilder, n, 8, "ModifyFogStart");
        n = mig.aaa(stringBuilder, n, 16, "ModifyFogEnd");
        n = mig.aaa(stringBuilder, n, 32, "ModifyFogOn");
        n = mig.aaa(stringBuilder, n, 64, "ModifyFogDensity");
        n = mig.aaa(stringBuilder, n, 128, "ModifyRangeBased");
        n = mig.aaa(stringBuilder, n, 256, "ModifyTableOrVertexFog");
        if ((n = mig.aaa(stringBuilder, n, 512, "ModifyFogMethod")) != 0) {
            assert (false) : n;
            stringBuilder.append("+" + n);
        }
        return stringBuilder.toString();
    }
}

