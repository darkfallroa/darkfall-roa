// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFGamelogicInfo;

public class qsx {
    public static final String chuu = "__echo__";
    private static final int chuv = 13;
    private final String chuw;
    private final int chux;
    private final int chuy;
    private final int chuz;
    private final String chva;
    private final int chvb;
    private final float chvc;
    private final float chvd;
    private final float chvh;
    private final String chvi;
    private final String chvj;
    private final String chvk;
    private int chvl = 0;

    private qsx(String string, int n, int n2, int n3, String string2, int n4, float f, float f2, float f3, String string3, String string4, String string5) {
        this.chuw = string;
        this.chux = n;
        this.chuy = n2;
        this.chuz = n3;
        this.chva = string2;
        this.chvb = n4;
        this.chvc = f;
        this.chvd = f2;
        this.chvh = f3;
        this.chvi = string3;
        this.chvj = string4;
        this.chvk = string5;
    }

    public static qsx aal(int n, int n2, String string) {
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        String[] stringArray = string.split("\\|", -1);
        if (stringArray.length != 13) {
            nhv.aav(5, "SFPveMasteryAlteration", "parse() Expected 13 fields, found " + stringArray.length + " in '" + string + "'");
            return null;
        }
        try {
            int n3 = qsz.ali(n, n2);
            int n4 = Integer.parseInt(stringArray[1].trim());
            if (n4 != n3) {
                nhv.aav(5, "SFPveMasteryAlteration", "parse() '" + stringArray[0].trim() + "' is authored at gate " + n4 + " but slot " + n2 + " of mastery " + n + " unlocks at " + n3 + " - re-run the text generator; using the ladder.");
            }
            for (int i = 6; i <= 8; ++i) {
                Float.parseFloat(stringArray[i].trim());
            }
            return new qsx(stringArray[0].trim(), n, n2, n3, stringArray[2].trim(), Integer.parseInt(stringArray[3].trim()), Float.parseFloat(stringArray[4].trim()), Float.parseFloat(stringArray[5].trim()), Float.parseFloat(stringArray[9].trim()), stringArray[10].trim(), stringArray[11].trim(), stringArray[12].trim());
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPveMasteryAlteration", "parse() Invalid number in '" + string + "'");
            return null;
        }
    }

    public static qsx[] acj(int n, String string) {
        if (string == null || string.trim().length() == 0) {
            return new qsx[0];
        }
        String[] stringArray = string.split(";");
        ArrayList<qsx> arrayList = new ArrayList<qsx>();
        for (int i = 0; i < stringArray.length; ++i) {
            qsx qsx2;
            if (stringArray[i].trim().length() == 0 || (qsx2 = qsx.aal(n, i, stringArray[i])) == null) continue;
            arrayList.add(qsx2);
        }
        return arrayList.toArray(new qsx[arrayList.size()]);
    }

    public boolean viy() {
        return chuu.equals(this.chva);
    }

    public boolean viz() {
        return this.chva != null && this.chva.length() > 0;
    }

    public boolean ekn(int n) {
        return n >= this.chuz;
    }

    public int eko(int n) {
        if (this.viy()) {
            return n;
        }
        if (this.chvl == 0) {
            this.chvl = SFGamelogicInfo.sbz().arm(this.chva);
            if (this.chvl <= 0) {
                nhv.aav(5, "SFPveMasteryAlteration", "getSkillTypeToFire() Unknown skill '" + this.chva + "'");
                this.chvl = -1;
            }
        }
        return this.chvl;
    }

    public String getName() {
        return this.chuw;
    }

    public int vja() {
        return this.chuz;
    }

    public String getSkillName() {
        return this.chva;
    }

    public int aoe() {
        return this.chvb;
    }

    public String getDescription() {
        return this.chvi;
    }

    public String vjb() {
        return this.chvj;
    }

    public String ekp(int n) {
        if (this.chvk.length() == 0) {
            return this.chvi;
        }
        String[] stringArray = this.chvk.split("@");
        if (stringArray.length <= 1) {
            return this.chvk;
        }
        int n2 = n - 1;
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= stringArray.length) {
            n2 = stringArray.length - 1;
        }
        return stringArray[n2].trim();
    }

    private String vkg() {
        int n;
        String string = this.chvj;
        int n2 = string.lastIndexOf(47);
        if (n2 >= 0) {
            string = string.substring(n2 + 1);
        }
        if ((n = string.lastIndexOf(46)) >= 0) {
            string = string.substring(0, n);
        }
        return string.length() == 0 ? null : string;
    }

    public String vvb() {
        String string = this.vkg();
        return string == null ? this.chuw : string + "_name";
    }

    public String vvc() {
        String string = this.vkg();
        return string == null ? this.chvi : string + "_desc";
    }

    public String enf(int n) {
        String string = this.vkg();
        if (string == null) {
            return this.ekp(n);
        }
        int n2 = n < 1 ? 1 : n;
        return string + "_rank" + n2;
    }

    public float vjc() {
        return this.chvh;
    }

    public int ekq(int n) {
        return qsz.abl(this.chux, this.chuy, n);
    }

    public int vjd() {
        return this.chuy;
    }

    public float ekr(int n) {
        float f = this.chvc + this.chvh * (float)this.ekq(n);
        if (f < 0.0f) {
            return 0.0f;
        }
        return f > 1.0f ? 1.0f : f;
    }

    public float eks(int n) {
        float f = 1.0f - this.chvh * (float)this.ekq(n);
        if (f < 0.3f) {
            f = 0.3f;
        }
        return this.chvd * f;
    }

    public int ekt(int n) {
        return this.chvb + n / 10 + this.ekq(n);
    }
}

