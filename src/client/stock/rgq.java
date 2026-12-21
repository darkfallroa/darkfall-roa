// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFColorRGBA;

public final class rgq {
    private static final char cmqe = '^';
    private static final char cmqf = 'C';
    private static final char cmqg = 'W';
    private static final char cmqh = 'I';
    private static final char cmqi = 'N';
    private static final char cmqj = 'L';
    private static final char cmqk = 'S';
    private static final char cmql = 'O';
    private static final char cmqm = 'P';
    private static final char cmqn = 'T';
    private static final char cmqo = 'E';

    private rgq() {
    }

    public static List cjj(String string) {
        ArrayList<rgr> arrayList = new ArrayList<rgr>();
        if (string == null || string.length() == 0) {
            return arrayList;
        }
        if (string.indexOf(94) < 0) {
            arrayList.add(new rgr(string, null, -1, false));
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        SFColorRGBA sFColorRGBA = null;
        int n = -1;
        boolean bl = false;
        int n2 = 0;
        while (n2 < string.length()) {
            char c = string.charAt(n2);
            if (c != '^') {
                stringBuilder.append(c);
                ++n2;
                continue;
            }
            int n3 = string.indexOf(94, n2 + 1);
            if (n3 < 0) {
                stringBuilder.append(string.substring(n2));
                break;
            }
            String string2 = string.substring(n2 + 1, n3);
            n2 = n3 + 1;
            if (string2.length() == 0) continue;
            if (stringBuilder.length() > 0) {
                arrayList.add(new rgr(stringBuilder.toString(), sFColorRGBA, n, bl));
                stringBuilder.setLength(0);
            }
            char c2 = string2.charAt(0);
            String string3 = string2.substring(1);
            switch (c2) {
                case 'C': {
                    sFColorRGBA = rgq.aab(string3, sFColorRGBA);
                    break;
                }
                case 'W': {
                    n = rgq.acp(string3, n);
                    break;
                }
                case 'I': {
                    bl = string3.length() > 0 && !string3.equals("0");
                    break;
                }
                case 'N': {
                    sFColorRGBA = null;
                    n = -1;
                    bl = false;
                    break;
                }
                case 'L': {
                    stringBuilder.append(string3);
                    break;
                }
                case 'E': 
                case 'O': 
                case 'P': 
                case 'S': 
                case 'T': {
                    int n4 = string3.indexOf(58);
                    stringBuilder.append(n4 >= 0 ? string3.substring(0, n4) : string3);
                    break;
                }
            }
        }
        if (stringBuilder.length() > 0) {
            arrayList.add(new rgr(stringBuilder.toString(), sFColorRGBA, n, bl));
        }
        return arrayList;
    }

    public static String cjk(String string) {
        if (string == null || string.indexOf(94) < 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        for (rgr rgr2 : rgq.cjj(string)) {
            stringBuilder.append(rgr2.cmqp);
        }
        return stringBuilder.toString();
    }

    private static SFColorRGBA aab(String string, SFColorRGBA sFColorRGBA) {
        if (string == null || string.length() != 6 && string.length() != 8) {
            return sFColorRGBA;
        }
        try {
            int n = Integer.parseInt(string.substring(0, 2), 16);
            int n2 = Integer.parseInt(string.substring(2, 4), 16);
            int n3 = Integer.parseInt(string.substring(4, 6), 16);
            int n4 = string.length() == 8 ? Integer.parseInt(string.substring(6, 8), 16) : 255;
            return new SFColorRGBA((float)n / 255.0f, (float)n2 / 255.0f, (float)n3 / 255.0f, (float)n4 / 255.0f);
        }
        catch (NumberFormatException numberFormatException) {
            return sFColorRGBA;
        }
    }

    private static int acp(String string, int n) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }
}

