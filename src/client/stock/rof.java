// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFListItemTree;

public class rof {
    public int jrv;
    public int cpam;
    public String cpap;
    public int cpaq;
    public int cpar;
    public int cpas;
    public String aclw;
    public String cpat;
    public String DisplayName;
    public int cpau;
    public float cpav = 1.0f;
    public String[] cpaw = new String[0];
    public int cpax = 0;

    public String[] xis() {
        String[] stringArray = new String[1 + this.cpaw.length];
        stringArray[0] = this.cpap;
        System.arraycopy(this.cpaw, 0, stringArray, 1, this.cpaw.length);
        return stringArray;
    }

    public boolean aaa(int n, SFListItemTree sFListItemTree) {
        if (sFListItemTree == null || n <= 0) {
            return false;
        }
        for (String string : this.xis()) {
            int n2;
            int n3 = n2 = string == null ? -1 : sFListItemTree.arm(string);
            if (n2 <= 0 || !sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public static rof cmo(String string) {
        if (string == null) {
            return null;
        }
        String[] stringArray = string.trim().split("\\|");
        if (stringArray.length < 8) {
            return null;
        }
        try {
            rof rof2 = new rof();
            rof2.jrv = Integer.parseInt(stringArray[0].trim());
            rof2.cpam = Integer.parseInt(stringArray[1].trim());
            rof2.cpap = stringArray[2].trim();
            rof2.cpaq = Integer.parseInt(stringArray[3].trim());
            rof2.cpar = Integer.parseInt(stringArray[4].trim());
            rof2.cpas = Integer.parseInt(stringArray[5].trim());
            rof2.aclw = stringArray[6].trim();
            rof2.cpat = stringArray[7].trim();
            int n = rof2.cpau = stringArray.length >= 9 ? Integer.parseInt(stringArray[8].trim()) : Math.min(5, (rof2.cpam + 1) / 2);
            if (stringArray.length >= 11 && stringArray[10].trim().length() > 0) {
                try {
                    rof2.cpav = Float.parseFloat(stringArray[10].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    rof2.cpav = 1.0f;
                }
                if (rof2.cpav <= 0.0f) {
                    rof2.cpav = 1.0f;
                }
            }
            if (stringArray.length >= 12 && stringArray[11].trim().length() > 0) {
                ArrayList<String> arrayList = new ArrayList<String>();
                for (String string2 : stringArray[11].split(",")) {
                    if (string2.trim().length() <= 0) continue;
                    arrayList.add(string2.trim());
                }
                rof2.cpaw = arrayList.toArray(new String[arrayList.size()]);
            }
            if (stringArray.length >= 13 && stringArray[12].trim().length() > 0) {
                try {
                    rof2.cpax = Math.max(0, Integer.parseInt(stringArray[12].trim()));
                }
                catch (NumberFormatException numberFormatException) {
                    rof2.cpax = 0;
                }
            }
            rof2.DisplayName = stringArray.length >= 10 && stringArray[9].trim().length() > 0 ? stringArray[9].trim() : (rof2.cpap.startsWith("r_") ? rof2.cpap.substring(2) : rof2.cpap);
            return rof2.jrv > 0 && rnv.ffc(rof2.cpam) && rof2.cpaq > 0 && rof2.cpar >= rof2.cpaq ? rof2 : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }
}

