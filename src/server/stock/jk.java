// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jk
extends cld {
    public static final int oR = 1;
    public static final int oS = 2;
    public static final int ModifyPosition = 4;
    public static final int oT = 8;
    public static final int oU = 16;
    public static final int oV = 32;
    public static final int oW = 64;
    public int Type;
    public int oX;
    public int oY;
    public int oZ;
    public int pa;
    public String TextureName;
    public boolean pb;

    jk() {
        this.cd(263);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{SF2DCursorRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("Type=");
        stringBuilder.append(jk.getTypeName(this.Type));
        stringBuilder.append(",");
        stringBuilder.append("TextureName=");
        stringBuilder.append(this.TextureName);
        stringBuilder.append(",");
        stringBuilder.append("GDIEnable=");
        stringBuilder.append(this.pb);
        stringBuilder.append(",");
        stringBuilder.append("XPos=");
        stringBuilder.append(this.oZ);
        stringBuilder.append(",");
        stringBuilder.append("YPos=");
        stringBuilder.append(this.pa);
        stringBuilder.append(",");
        stringBuilder.append("XHotSpot=");
        stringBuilder.append(this.oX);
        stringBuilder.append(",");
        stringBuilder.append("YHotSpot=");
        stringBuilder.append(this.oY);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String getTypeName(int n2) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n2 = jk.a(stringBuilder, n2, 1, "NewCursor");
        n2 = jk.a(stringBuilder, n2, 2, "ModifyHotSpot");
        n2 = jk.a(stringBuilder, n2, 4, "ModifyPosition");
        n2 = jk.a(stringBuilder, n2, 8, "ModifyTexture");
        n2 = jk.a(stringBuilder, n2, 16, "ModifyVisible");
        if ((n2 = jk.a(stringBuilder, n2, 32, "ModifyGDIEnable")) != 0) {
            assert (false) : n2;
            stringBuilder.append("+" + n2);
        }
        return stringBuilder.toString();
    }
}

