// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class rpn {
    public static final int cpmi = 3;
    public static final int cpmj = 330000;
    private static final int cpmk = 340000;
    private static final int cpml = 5;
    private static final String[] cpmm = new String[]{"x", "y", "z", "yaw", "emitterY"};
    private final float[] cpmn = new float[3];
    private final float[] cpmo = new float[3];
    private final float[] cpmp = new float[3];
    private final float[] cpmq = new float[3];
    private final float[] cpmr = new float[3];
    private final boolean[] cpms = new boolean[3];
    private final float cpmt;

    public static boolean bwz(SFGUID sFGUID) {
        return sFGUID != null && sFGUID.getNodeID() == 0 && sFGUID.getObjectSpaceGUID() == 0 && sFGUID.getObjectGUID() >= 330000 && sFGUID.getObjectGUID() < 340000;
    }

    private rpn(float[][] fArray, float f) {
        for (int i = 0; i < 3; ++i) {
            this.cpmn[i] = fArray[i][0];
            this.cpmo[i] = fArray[i][1];
            this.cpmp[i] = fArray[i][2];
            this.cpmq[i] = fArray[i][3];
            this.cpmr[i] = fArray[i][4];
        }
        this.cpmt = f;
    }

    public static rpn aaa(String string, String string2, float f, StringBuilder stringBuilder) {
        if (!rpn.cne(string)) {
            return null;
        }
        if (Float.isNaN(f) || Float.isInfinite(f) || f < 0.0f) {
            return rpn.aae(stringBuilder, "ReceiverY " + f + " is not a finite height of at least 0");
        }
        if (string2 == null || string2.trim().length() == 0) {
            return rpn.aae(stringBuilder, "it has no Altars attribute");
        }
        String[] stringArray = string2.split(";", -1);
        if (stringArray.length != 3) {
            return rpn.aae(stringBuilder, "Altars has " + stringArray.length + " entries, expected 3");
        }
        float[][] fArray = new float[3][5];
        for (int i = 0; i < 3; ++i) {
            String[] stringArray2 = stringArray[i].split(",", -1);
            if (stringArray2.length != 5) {
                return rpn.aae(stringBuilder, "altar " + rpn.fia(i) + " has " + stringArray2.length + " numbers, expected 5 (x,y,z,yaw,emitterY)");
            }
            for (int j = 0; j < 5; ++j) {
                float f2;
                try {
                    f2 = Float.parseFloat(stringArray2[j].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    return rpn.aae(stringBuilder, "altar " + rpn.fia(i) + " " + cpmm[j] + " '" + stringArray2[j].trim() + "' is not a number");
                }
                if (Float.isNaN(f2) || Float.isInfinite(f2)) {
                    return rpn.aae(stringBuilder, "altar " + rpn.fia(i) + " " + cpmm[j] + " " + f2 + " is not finite");
                }
                fArray[i][j] = f2;
            }
            if (!(fArray[i][4] < 0.0f)) continue;
            return rpn.aae(stringBuilder, "altar " + rpn.fia(i) + " emitterY " + fArray[i][4] + " is below 0");
        }
        return new rpn(fArray, f);
    }

    public static rpn aaa(String string, String string2, String string3, StringBuilder stringBuilder) {
        if (!rpn.cne(string)) {
            return null;
        }
        float f = 0.0f;
        if (string3 != null && string3.trim().length() > 0) {
            try {
                f = Float.parseFloat(string3.trim());
            }
            catch (NumberFormatException numberFormatException) {
                return rpn.aae(stringBuilder, "ReceiverY '" + string3.trim() + "' is not a number");
            }
        }
        return rpn.aaa(string, string2, f, stringBuilder);
    }

    public static rpn aaa(String string, String string2, String string3, String string4, StringBuilder stringBuilder, StringBuilder stringBuilder2) {
        rpn rpn2 = rpn.aaa(string, string2, string3, stringBuilder);
        if (rpn2 == null) {
            return null;
        }
        boolean[] blArray = rpn.aaa(string4, stringBuilder2);
        for (int i = 0; i < 3; ++i) {
            rpn2.cpms[i] = blArray[i];
        }
        return rpn2;
    }

    public static boolean[] aaa(String string, StringBuilder stringBuilder) {
        boolean[] blArray = new boolean[3];
        if (string == null) {
            return blArray;
        }
        String[] stringArray = string.split(",", -1);
        if (stringArray.length != 3) {
            return rpn.aad(stringBuilder, "AltarPlatforms '" + string + "' has " + stringArray.length + " flags, expected 3 (0 or 1 per altar)");
        }
        for (int i = 0; i < 3; ++i) {
            String string2 = stringArray[i].trim();
            if ("1".equals(string2)) {
                blArray[i] = true;
                continue;
            }
            if ("0".equals(string2)) continue;
            return rpn.aad(stringBuilder, "AltarPlatforms '" + string + "' altar " + rpn.fia(i) + " flag '" + string2 + "' is not 0 or 1");
        }
        return blArray;
    }

    private static boolean[] aad(StringBuilder stringBuilder, String string) {
        if (stringBuilder != null) {
            stringBuilder.append(string);
        }
        return new boolean[3];
    }

    public static boolean cne(String string) {
        return string != null && "rune".equalsIgnoreCase(string.trim());
    }

    private static rpn aae(StringBuilder stringBuilder, String string) {
        if (stringBuilder != null) {
            stringBuilder.append(string);
        }
        return null;
    }

    public static char fia(int n) {
        return n >= 0 && n < 3 ? (char)(65 + n) : (char)'?';
    }

    public float fib(int n) {
        return this.cpmn[n];
    }

    public float fic(int n) {
        return this.cpmo[n];
    }

    public float fid(int n) {
        return this.cpmp[n];
    }

    public float fie(int n) {
        return this.cpmq[n];
    }

    public float fif(int n) {
        return this.cpmr[n];
    }

    public float xjy() {
        return this.cpmt;
    }

    public boolean fig(int n) {
        return n >= 0 && n < 3 && this.cpms[n];
    }

    public boolean xjz() {
        for (int i = 0; i < 3; ++i) {
            if (!this.cpms[i]) continue;
            return true;
        }
        return false;
    }

    public String xka() {
        if (!this.xjz()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 3; ++i) {
            if (i > 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(this.cpms[i] ? (char)'1' : '0');
        }
        return stringBuilder.toString();
    }

    public String xkb() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 3; ++i) {
            if (i > 0) {
                stringBuilder.append(';');
            }
            stringBuilder.append(this.cpmn[i]).append(',').append(this.cpmo[i]).append(',').append(this.cpmp[i]).append(',').append(this.cpmq[i]).append(',').append(this.cpmr[i]);
        }
        return stringBuilder.toString();
    }

    public String toString() {
        return "SFTerritoryRuneSite[ReceiverY=" + this.cpmt + " Altars=" + this.xkb() + (String)(this.xjz() ? " AltarPlatforms=" + this.xka() : "") + "]";
    }
}

