// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

final class ggr
implements Comparator {
    ggr() {
    }

    public int compare(String string, String string2) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        if (string.equals(string2)) {
            return 0;
        }
        char[] cArray = string.toCharArray();
        char[] cArray2 = string2.toCharArray();
        int n7 = Math.max(cArray.length, cArray2.length);
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        StringBuffer stringBuffer3 = new StringBuffer();
        StringBuffer stringBuffer4 = new StringBuffer();
        StringBuffer stringBuffer5 = new StringBuffer();
        StringBuffer stringBuffer6 = new StringBuffer();
        for (n6 = 0; n6 < n7; ++n6) {
            n5 = n6 >= cArray.length ? 65535 : cArray[n6];
            int n8 = n4 = n6 >= cArray2.length ? 65535 : cArray2[n6];
            if (Character.isDigit((char)n5)) {
                stringBuffer5.append((char)n5);
            }
            if (Character.isDigit((char)n4)) {
                stringBuffer6.append((char)n4);
            }
            if (n5 == n4) continue;
            if (stringBuffer5.length() == 0) {
                stringBuffer.append((char)n5);
            } else {
                stringBuffer3.append((char)n5);
            }
            if (stringBuffer6.length() == 0) {
                stringBuffer2.append((char)n4);
                continue;
            }
            stringBuffer4.append((char)n4);
        }
        if (stringBuffer5.length() == 0 && stringBuffer6.length() == 0) {
            return string.hashCode() - string2.hashCode();
        }
        n6 = stringBuffer.length();
        if (n6 != (n5 = stringBuffer2.length())) {
            return n6 - n5;
        }
        n4 = stringBuffer.toString().hashCode();
        if (n4 != (n3 = stringBuffer2.toString().hashCode())) {
            return n4 - n3;
        }
        int n9 = stringBuffer5.length() == 0 ? 0 : Integer.parseInt(stringBuffer5.toString());
        int n10 = n9 - (n2 = stringBuffer6.length() == 0 ? 0 : Integer.parseInt(stringBuffer6.toString()));
        if (n10 != 0) {
            return n10;
        }
        return stringBuffer3.toString().hashCode() - stringBuffer4.toString().hashCode();
    }
}

