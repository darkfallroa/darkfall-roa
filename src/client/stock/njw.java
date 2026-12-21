// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class njw {
    static final njx[] btxf = new njx[]{new njx(1000, "M"), new njx(900, "CM"), new njx(500, "D"), new njx(400, "CD"), new njx(100, "C"), new njx(90, "XC"), new njx(50, "L"), new njx(40, "XL"), new njx(10, "X"), new njx(9, "IX"), new njx(5, "V"), new njx(4, "IV"), new njx(1, "I")};

    public static String dyg(int n) {
        Object object = Integer.toString(n);
        if (n > 10 && n < 14) {
            switch (n) {
                case 11: {
                    object = (String)object + "th";
                    break;
                }
                case 12: {
                    object = (String)object + "th";
                    break;
                }
                case 13: {
                    object = (String)object + "th";
                }
            }
        } else {
            int n2 = n % 10;
            switch (n2) {
                case 0: {
                    object = (String)object + "th";
                    break;
                }
                case 1: {
                    object = (String)object + "st";
                    break;
                }
                case 2: {
                    object = (String)object + "nd";
                    break;
                }
                case 3: {
                    object = (String)object + "rd";
                    break;
                }
                default: {
                    object = (String)object + "th";
                }
            }
        }
        return object;
    }

    public static String dyh(int n) {
        if (n >= 4000 || n < 0) {
            return null;
        }
        if (n == 0) {
            return "0";
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        for (njx njx2 : btxf) {
            while (n >= njx2.btxg) {
                n -= njx2.btxg;
                stringBuffer.append(njx2.btxh);
            }
        }
        return stringBuffer.toString();
    }
}

