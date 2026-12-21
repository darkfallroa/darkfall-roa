// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class DfSlayerROF {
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

    public boolean aaa(int n, dux dux2) {
        if (dux2 == null || n <= 0) {
            return false;
        }
        for (String string : this.xis()) {
            int n2 = string == null ? -1 : dux2.getType(string);
            int n3 = n2;
            if (n2 <= 0 || !dux2.isDescendant(n, n2)) continue;
            return true;
        }
        return false;
    }

    public static DfSlayerROF cmo(String string) {
        if (string == null) {
            return null;
        }
        String[] stringArray = string.trim().split("\\|");
        if (stringArray.length < 8) {
            return null;
        }
        try {
            DfSlayerROF dfSlayerROF = new DfSlayerROF();
            dfSlayerROF.jrv = Integer.parseInt(stringArray[0].trim());
            dfSlayerROF.cpam = Integer.parseInt(stringArray[1].trim());
            dfSlayerROF.cpap = stringArray[2].trim();
            dfSlayerROF.cpaq = Integer.parseInt(stringArray[3].trim());
            dfSlayerROF.cpar = Integer.parseInt(stringArray[4].trim());
            dfSlayerROF.cpas = Integer.parseInt(stringArray[5].trim());
            dfSlayerROF.aclw = stringArray[6].trim();
            dfSlayerROF.cpat = stringArray[7].trim();
            dfSlayerROF.cpau = stringArray.length >= 9 ? Integer.parseInt(stringArray[8].trim()) : Math.min(5, (dfSlayerROF.cpam + 1) / 2);
            int n = dfSlayerROF.cpau;
            if (stringArray.length >= 11 && stringArray[10].trim().length() > 0) {
                try {
                    dfSlayerROF.cpav = Float.parseFloat(stringArray[10].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    dfSlayerROF.cpav = 1.0f;
                }
                if (dfSlayerROF.cpav <= 0.0f) {
                    dfSlayerROF.cpav = 1.0f;
                }
            }
            if (stringArray.length >= 12 && stringArray[11].trim().length() > 0) {
                ArrayList<String> arrayList = new ArrayList<String>();
                for (String string2 : stringArray[11].split(",")) {
                    if (string2.trim().length() <= 0) continue;
                    arrayList.add(string2.trim());
                }
                dfSlayerROF.cpaw = arrayList.toArray(new String[arrayList.size()]);
            }
            if (stringArray.length >= 13 && stringArray[12].trim().length() > 0) {
                try {
                    dfSlayerROF.cpax = Math.max(0, Integer.parseInt(stringArray[12].trim()));
                }
                catch (NumberFormatException numberFormatException) {
                    dfSlayerROF.cpax = 0;
                }
            }
            dfSlayerROF.DisplayName = stringArray.length >= 10 && stringArray[9].trim().length() > 0 ? stringArray[9].trim() : (dfSlayerROF.cpap.startsWith("r_") ? dfSlayerROF.cpap.substring(2) : dfSlayerROF.cpap);
            return dfSlayerROF.jrv > 0 && DfSlayerRNV.ffc(dfSlayerROF.cpam) && dfSlayerROF.cpaq > 0 && dfSlayerROF.cpar >= dfSlayerROF.cpaq ? dfSlayerROF : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }
}

