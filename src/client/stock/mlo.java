// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mlo
extends mlr {
    public static final int bmbj = 1;
    public static final int bmbk = 2;
    public static final int bmbl = 0;
    public static final int bmbm = 100;
    public static final int bmbn = 200;
    public static final int bmbo = 300;
    public static final int bmbp = 400;
    public static final int bmbq = 500;
    public static final int bmbr = 600;
    public static final int bmbs = 700;
    public static final int bmbt = 800;
    public static final int bmbu = 900;
    public static final int bmbv = 0;
    public static final int bmbw = 1;
    public static final int bmbx = 2;
    public int bmby;
    public String bmbz;
    public int pgs;
    public int pgr;
    public int pgt;
    public boolean axkd;

    mlo() {
        this.clt(261);
    }

    public void aaa(mlo mlo2) {
        this.bmby = mlo2.bmby;
        this.bmbz = mlo2.bmbz;
        this.pgs = mlo2.pgs;
        this.pgr = mlo2.pgr;
        this.pgt = mlo2.pgt;
        this.axkd = mlo2.axkd;
        super.aac(mlo2);
    }

    public int rid() {
        return this.bmby;
    }

    public void drx(int n) {
        this.bmby = n;
    }

    public String getTheFont() {
        return this.bmbz;
    }

    public void setTheFont(String string) {
        this.bmbz = string;
    }

    public int getFontSize() {
        return this.pgs;
    }

    public void setFontSize(int n) {
        this.pgs = n;
    }

    public int getFontWeight() {
        return this.pgr;
    }

    public void setFontWeight(int n) {
        this.pgr = n;
    }

    public int getFontPitch() {
        return this.pgt;
    }

    public void setFontPitch(int n) {
        this.pgt = n;
    }

    public boolean isItalic() {
        return this.axkd;
    }

    public void setItalic(boolean bl) {
        this.axkd = bl;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SF2DFontRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("FontRequestType=");
        stringBuilder.append(mlo.dry(this.bmby));
        stringBuilder.append(",");
        stringBuilder.append("TheFont=");
        stringBuilder.append(this.bmbz);
        stringBuilder.append(",");
        stringBuilder.append("FontSize=");
        stringBuilder.append(this.pgs);
        stringBuilder.append(",");
        stringBuilder.append("FontWeight=");
        stringBuilder.append(this.pgr);
        stringBuilder.append(",");
        stringBuilder.append("FontPitch=");
        stringBuilder.append(this.pgt);
        stringBuilder.append(",");
        stringBuilder.append("Italic=");
        stringBuilder.append(this.axkd);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String dry(int n) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        if ((n = mlo.aaa(stringBuilder, n, 1, "FONT_NEW")) != 0) {
            assert (false) : n;
            stringBuilder.append("+" + n);
        }
        return stringBuilder.toString();
    }
}

