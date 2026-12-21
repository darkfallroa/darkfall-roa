// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ieg
extends cld {
    public static final int iMy = 1;
    public static final int iMz = 2;
    public static final int iMA = 0;
    public static final int iMB = 100;
    public static final int iMC = 200;
    public static final int iMD = 300;
    public static final int iME = 400;
    public static final int iMF = 500;
    public static final int iMG = 600;
    public static final int iMH = 700;
    public static final int iMI = 800;
    public static final int iMJ = 900;
    public static final int iMK = 0;
    public static final int iML = 1;
    public static final int iMM = 2;
    public int iMN;
    public String iMO;
    public int dJz;
    public int dJy;
    public int dJA;
    public boolean erd;

    ieg() {
        this.cd(261);
    }

    public void a(ieg ieg2) {
        this.iMN = ieg2.iMN;
        this.iMO = ieg2.iMO;
        this.dJz = ieg2.dJz;
        this.dJy = ieg2.dJy;
        this.dJA = ieg2.dJA;
        this.erd = ieg2.erd;
        super.b(ieg2);
    }

    public int bCc() {
        return this.iMN;
    }

    public void BM(int n2) {
        this.iMN = n2;
    }

    public String getTheFont() {
        return this.iMO;
    }

    public void setTheFont(String string) {
        this.iMO = string;
    }

    public int getFontSize() {
        return this.dJz;
    }

    public void setFontSize(int n2) {
        this.dJz = n2;
    }

    public int getFontWeight() {
        return this.dJy;
    }

    public void setFontWeight(int n2) {
        this.dJy = n2;
    }

    public int getFontPitch() {
        return this.dJA;
    }

    public void setFontPitch(int n2) {
        this.dJA = n2;
    }

    public boolean isItalic() {
        return this.erd;
    }

    public void setItalic(boolean bl2) {
        this.erd = bl2;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SF2DFontRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("FontRequestType=");
        stringBuilder.append(ieg.BN(this.iMN));
        stringBuilder.append(",");
        stringBuilder.append("TheFont=");
        stringBuilder.append(this.iMO);
        stringBuilder.append(",");
        stringBuilder.append("FontSize=");
        stringBuilder.append(this.dJz);
        stringBuilder.append(",");
        stringBuilder.append("FontWeight=");
        stringBuilder.append(this.dJy);
        stringBuilder.append(",");
        stringBuilder.append("FontPitch=");
        stringBuilder.append(this.dJA);
        stringBuilder.append(",");
        stringBuilder.append("Italic=");
        stringBuilder.append(this.erd);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String BN(int n2) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        if ((n2 = ieg.a(stringBuilder, n2, 1, "FONT_NEW")) != 0) {
            assert (false) : n2;
            stringBuilder.append("+" + n2);
        }
        return stringBuilder.toString();
    }
}

