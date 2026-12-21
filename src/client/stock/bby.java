// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

public class bby
implements Comparator {
    public int aam(String string, String string2) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        if (string.equals(string2)) {
            return 0;
        }
        char[] cArray = string.toCharArray();
        char[] cArray2 = string2.toCharArray();
        int n6 = Math.max(cArray.length, cArray2.length);
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        StringBuffer stringBuffer3 = new StringBuffer();
        StringBuffer stringBuffer4 = new StringBuffer();
        StringBuffer stringBuffer5 = new StringBuffer();
        StringBuffer stringBuffer6 = new StringBuffer();
        for (n5 = 0; n5 < n6; ++n5) {
            n4 = n5 >= cArray.length ? 65535 : cArray[n5];
            int n7 = n3 = n5 >= cArray2.length ? 65535 : cArray2[n5];
            if (Character.isDigit((char)n4)) {
                stringBuffer5.append((char)n4);
            }
            if (Character.isDigit((char)n3)) {
                stringBuffer6.append((char)n3);
            }
            if (n4 == n3) continue;
            if (stringBuffer5.length() == 0) {
                stringBuffer.append((char)n4);
            } else {
                stringBuffer3.append((char)n4);
            }
            if (stringBuffer6.length() == 0) {
                stringBuffer2.append((char)n3);
                continue;
            }
            stringBuffer4.append((char)n3);
        }
        if (stringBuffer5.length() == 0 && stringBuffer6.length() == 0) {
            return string.hashCode() - string2.hashCode();
        }
        n5 = stringBuffer.length();
        if (n5 != (n4 = stringBuffer2.length())) {
            return n5 - n4;
        }
        n3 = stringBuffer.toString().hashCode();
        if (n3 != (n2 = stringBuffer2.toString().hashCode())) {
            return n3 - n2;
        }
        int n8 = stringBuffer5.length() == 0 ? 0 : Integer.parseInt(stringBuffer5.toString());
        int n9 = n8 - (n = stringBuffer6.length() == 0 ? 0 : Integer.parseInt(stringBuffer6.toString()));
        if (n9 != 0) {
            return n9;
        }
        return stringBuffer3.toString().hashCode() - stringBuffer4.toString().hashCode();
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aam((String)object, (String)object2);
    }
}

