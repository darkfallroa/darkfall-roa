// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class khk
extends lyx {
    public static final int dTs = 1;
    public static final int dTt = 2;
    public static final int dTu = 4;
    public static final int dTv = 8;
    public static final int dTw = 16;
    public static final int dTx = 32;
    private int dTz;
    private float aNT;
    private SFColorRGBA aNV;
    private float aNU;
    private SFColorRGBA dTA;

    khk() {
        this.cd(1798);
        this.aNV = SFColorRGBA.BRIGHT_WHITE;
        this.dTA = SFColorRGBA.BRIGHT_WHITE;
    }

    public int aiN() {
        return this.dTz;
    }

    public void mf(int n2) {
        this.dTz = n2;
    }

    public float Bj() {
        return this.aNT;
    }

    public void bx(float f2) {
        this.aNT = f2;
    }

    public float Bk() {
        return this.aNU;
    }

    public void by(float f2) {
        this.aNU = f2;
    }

    public SFColorRGBA Bl() {
        return this.aNV;
    }

    public void f(SFColorRGBA sFColorRGBA) {
        this.aNV = sFColorRGBA;
    }

    public SFColorRGBA aiO() {
        return this.dTA;
    }

    public void E(SFColorRGBA sFColorRGBA) {
        this.dTA = sFColorRGBA;
    }

    @Override
    public String toString() {
        return null;
    }

    private static String Hj(int n2) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n2 = khk.a(stringBuilder, n2, 1, "NewAtmosphere");
        n2 = khk.a(stringBuilder, n2, 2, "DeleteAtmosphere");
        n2 = khk.a(stringBuilder, n2, 4, "ModifyCloudCover");
        n2 = khk.a(stringBuilder, n2, 8, "ModifyCloudColor");
        n2 = khk.a(stringBuilder, n2, 16, "ModifyCloudThickness");
        if ((n2 = khk.a(stringBuilder, n2, 32, "ModifyAtmosphericLight")) != 0) {
            assert (false) : n2;
            stringBuilder.append("+" + n2);
        }
        return stringBuilder.toString();
    }
}

