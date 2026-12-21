// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ete {
    static final lby[] fAO = new lby[]{new lby(1000, "M"), new lby(900, "CM"), new lby(500, "D"), new lby(400, "CD"), new lby(100, "C"), new lby(90, "XC"), new lby(50, "L"), new lby(40, "XL"), new lby(10, "X"), new lby(9, "IX"), new lby(5, "V"), new lby(4, "IV"), new lby(1, "I")};

    public static String ru(int n2) {
        String string = Integer.toString(n2);
        if (n2 > 10 && n2 < 14) {
            switch (n2) {
                case 11: {
                    string = string + "th";
                    break;
                }
                case 12: {
                    string = string + "th";
                    break;
                }
                case 13: {
                    string = string + "th";
                }
            }
        } else {
            int n3 = n2 % 10;
            switch (n3) {
                case 0: {
                    string = string + "th";
                    break;
                }
                case 1: {
                    string = string + "st";
                    break;
                }
                case 2: {
                    string = string + "nd";
                    break;
                }
                case 3: {
                    string = string + "rd";
                    break;
                }
                default: {
                    string = string + "th";
                }
            }
        }
        return string;
    }

    public static String rv(int n2) {
        if (n2 >= 4000 || n2 < 0) {
            return null;
        }
        if (n2 == 0) {
            return "0";
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        for (lby lby2 : fAO) {
            while (n2 >= lby2.kUx) {
                n2 -= lby2.kUx;
                stringBuffer.append(lby2.kUy);
            }
        }
        return stringBuffer.toString();
    }
}

