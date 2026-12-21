// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rlp {
    public static final String cnub = "petdance|";
    public static final String[] cnuc = new String[]{"r_Pet The White Rabbit"};
    public static final float cnud = 10.4f;
    public static final float cnue = 6.0f;
    public static final float cnuf = 0.4f;
    public static final float cnug = 8.0f;

    private rlp() {
    }

    public static int ezr(int n) {
        int n2 = n & 0xFFFF;
        if (n2 == 472) {
            return 83886563;
        }
        if (n2 == 473) {
            return 83886564;
        }
        return 0;
    }

    public static float ezs(int n) {
        if (n == 83886563) {
            return 10.4f;
        }
        if (n == 83886564) {
            return 6.0f;
        }
        return 0.0f;
    }

    public static boolean clb(String string) {
        if (string == null) {
            return false;
        }
        for (int i = 0; i < cnuc.length; ++i) {
            if (!cnuc[i].equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public static String ezt(int n) {
        return cnub + n;
    }

    public static boolean clc(String string) {
        return string != null && string.startsWith(cnub);
    }

    public static int cld(String string) {
        if (!rlp.clc(string)) {
            return -1;
        }
        try {
            int n = Integer.parseInt(string.substring(cnub.length()).trim());
            return n == 0 || rlp.ezs(n) > 0.0f ? n : -1;
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    public static boolean aai(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return f5 * f5 + f6 * f6 > 0.16000001f;
    }

    public static boolean aaj(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return f5 * f5 + f6 * f6 <= 64.0f;
    }
}

