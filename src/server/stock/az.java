// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class az {
    public final ca bC;
    public final String bD;
    public int bE;

    public az(ca ca2, String string) {
        this.bC = ca2;
        this.bD = string;
    }

    public static az a(String string, bcs bcs2) {
        if (string.isEmpty()) {
            return null;
        }
        char c2 = string.charAt(0);
        if ((string = string.substring(1)).isEmpty()) {
            return null;
        }
        int n2 = string.indexOf(124);
        if (n2 < 0) {
            return null;
        }
        String string2 = string.substring(0, n2);
        string = string.length() > n2 + 1 ? string.substring(n2 + 1) : "";
        ca ca2 = null;
        switch (c2) {
            case '1': {
                ca2 = bcs2.kEF;
                break;
            }
            case '2': {
                ca2 = bcs2.dEE;
                break;
            }
            case '3': {
                ca2 = bcs2.kEC;
                break;
            }
            case '4': {
                ca2 = bcs2.kED;
                break;
            }
            case '5': {
                ca2 = bcs2.dED;
                break;
            }
            case '6': {
                ca2 = bcs2.kEB;
                break;
            }
            default: {
                return null;
            }
        }
        int n3 = 0;
        try {
            n3 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (n3 < 0 || n3 > 100) {
            return null;
        }
        az az2 = new az(ca2, string);
        az2.bE = n3;
        return az2;
    }

    public String a(bcs bcs2) {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.bC.equals(bcs2.kEF)) {
            return null;
        }
        if (this.bC.equals(bcs2.dEE)) {
            stringBuilder.append("2");
        } else if (this.bC.equals(bcs2.kEC)) {
            stringBuilder.append("3");
        } else if (this.bC.equals(bcs2.kED)) {
            stringBuilder.append("4");
        } else if (this.bC.equals(bcs2.dED)) {
            stringBuilder.append("5");
        } else if (this.bC.equals(bcs2.kEB)) {
            stringBuilder.append("6");
        } else {
            stringBuilder.append("5");
        }
        stringBuilder.append(this.bE);
        stringBuilder.append("|");
        stringBuilder.append(this.bD);
        return stringBuilder.toString();
    }
}

