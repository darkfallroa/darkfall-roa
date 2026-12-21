// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mln
extends mlr {
    public static final int bmax = 1;
    public static final int bmay = 2;
    public static final int bmaz = 4;
    public static final int bmba = 8;
    public static final int bmbb = 16;
    public static final int bmbc = 32;
    public static final int bmbd = 64;
    public int Type;
    public int bmbe;
    public int bmbf;
    public int bmbg;
    public int bmbh;
    public String TextureName;
    public boolean bbzi;

    mln() {
        this.clt(263);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{SF2DCursorRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("Type=");
        stringBuilder.append(mln.drw(this.Type));
        stringBuilder.append(",");
        stringBuilder.append("TextureName=");
        stringBuilder.append(this.TextureName);
        stringBuilder.append(",");
        stringBuilder.append("GDIEnable=");
        stringBuilder.append(this.bbzi);
        stringBuilder.append(",");
        stringBuilder.append("XPos=");
        stringBuilder.append(this.bmbg);
        stringBuilder.append(",");
        stringBuilder.append("YPos=");
        stringBuilder.append(this.bmbh);
        stringBuilder.append(",");
        stringBuilder.append("XHotSpot=");
        stringBuilder.append(this.bmbe);
        stringBuilder.append(",");
        stringBuilder.append("YHotSpot=");
        stringBuilder.append(this.bmbf);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String drw(int n) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n = mln.aaa(stringBuilder, n, 1, "NewCursor");
        n = mln.aaa(stringBuilder, n, 2, "ModifyHotSpot");
        n = mln.aaa(stringBuilder, n, 4, "ModifyPosition");
        n = mln.aaa(stringBuilder, n, 8, "ModifyTexture");
        n = mln.aaa(stringBuilder, n, 16, "ModifyVisible");
        if ((n = mln.aaa(stringBuilder, n, 32, "ModifyGDIEnable")) != 0) {
            assert (false) : n;
            stringBuilder.append("+" + n);
        }
        return stringBuilder.toString();
    }
}

