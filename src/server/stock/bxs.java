// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class bxs
extends lyx {
    public static final int aNz = 1;
    public static final int dep = 2;
    public static final int aNA = 4;
    public static final int aNB = 8;
    public static final int aNC = 16;
    public static final int aND = 32;
    public static final int deq = 64;
    public static final int der = 128;
    public static final int des = 256;
    public static final int det = 512;
    public static final int deu = 1;
    public static final int EXP = 2;
    public static final int dev = 3;
    public static final int NO = 4;
    public static final int DEFAULT = 5;
    protected int dew = 0;
    protected SFColorRGBA dex = SFColorRGBA.BRIGHT_WHITE;
    protected float aNF = 0.0f;
    protected float aNG = 0.0f;
    protected boolean aNH = false;
    protected float dey = 0.0f;
    protected boolean dez = false;
    protected boolean deA = false;
    protected int deB = 0;
    protected boolean deC;
    protected SFGUID anu = SFGUID.DUMMY_GUID;

    bxs() {
        this.cd(1794);
    }

    public float Bg() {
        return this.aNF;
    }

    public void bu(float f2) {
        this.aNF = f2;
    }

    public float Bh() {
        return this.aNG;
    }

    public void bv(float f2) {
        this.aNG = f2;
    }

    public boolean Bi() {
        return this.aNH;
    }

    public void bq(boolean bl2) {
        this.aNH = bl2;
    }

    public float YH() {
        return this.dey;
    }

    public void dp(float f2) {
        this.dey = f2;
    }

    public boolean YI() {
        return this.dez;
    }

    public void dR(boolean bl2) {
        this.dez = bl2;
    }

    public boolean YJ() {
        return this.deA;
    }

    public void dS(boolean bl2) {
        this.deA = bl2;
    }

    public int YK() {
        return this.dew;
    }

    public void kd(int n2) {
        this.dew = n2;
    }

    public int YL() {
        return this.deB;
    }

    public void ke(int n2) {
        this.deB = n2;
    }

    public SFColorRGBA YM() {
        return this.dex;
    }

    public void t(SFColorRGBA sFColorRGBA) {
        this.dex = sFColorRGBA;
    }

    public boolean YN() {
        return this.deC;
    }

    public void dT(boolean bl2) {
        this.deC = bl2;
    }

    public SFGUID uG() {
        return this.anu;
    }

    public void ba(SFGUID sFGUID) {
        this.anu = sFGUID;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SFGlobalLinearFogRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("GlobalLinearFogRequestType=");
        stringBuilder.append(bxs.kg(this.dew));
        stringBuilder.append(",");
        stringBuilder.append("FogColor=");
        stringBuilder.append(this.dex);
        stringBuilder.append(",");
        stringBuilder.append("FogStart=");
        stringBuilder.append(this.aNF);
        stringBuilder.append(",");
        stringBuilder.append("FogEnd=");
        stringBuilder.append(this.aNG);
        stringBuilder.append(",");
        stringBuilder.append("FogOn=");
        stringBuilder.append(this.aNH);
        stringBuilder.append(",");
        stringBuilder.append("FogDensity=");
        stringBuilder.append(this.dey);
        stringBuilder.append(",");
        stringBuilder.append("RangeBased=");
        stringBuilder.append(this.dez);
        stringBuilder.append(",");
        stringBuilder.append("VertexFog=");
        stringBuilder.append(this.deA);
        stringBuilder.append(",");
        stringBuilder.append("GlobalLinearFogMethod=");
        stringBuilder.append(bxs.kf(this.deB));
        stringBuilder.append(",");
        stringBuilder.append("UseCameraForFogStartEnd=");
        stringBuilder.append(this.deC);
        stringBuilder.append(",");
        stringBuilder.append("CamGUID=");
        stringBuilder.append(this.anu);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String kf(int n2) {
        switch (n2) {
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
        return "unknown(" + n2 + ")";
    }

    private static String kg(int n2) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n2 = bxs.a(stringBuilder, n2, 1, "NewFog");
        n2 = bxs.a(stringBuilder, n2, 2, "DeleteFog");
        n2 = bxs.a(stringBuilder, n2, 4, "ModifyFogColor");
        n2 = bxs.a(stringBuilder, n2, 8, "ModifyFogStart");
        n2 = bxs.a(stringBuilder, n2, 16, "ModifyFogEnd");
        n2 = bxs.a(stringBuilder, n2, 32, "ModifyFogOn");
        n2 = bxs.a(stringBuilder, n2, 64, "ModifyFogDensity");
        n2 = bxs.a(stringBuilder, n2, 128, "ModifyRangeBased");
        n2 = bxs.a(stringBuilder, n2, 256, "ModifyTableOrVertexFog");
        if ((n2 = bxs.a(stringBuilder, n2, 512, "ModifyFogMethod")) != 0) {
            assert (false) : n2;
            stringBuilder.append("+" + n2);
        }
        return stringBuilder.toString();
    }
}

