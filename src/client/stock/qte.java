// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class qte {
    public static final String cifn = "__echo__";
    private final String cifo;
    private final int cifp;
    private final int cifq;
    private final float cifr;
    private final float cifs;
    private final float cift;
    private final float cifu;
    private int chvl = 0;

    private qte(String string, int n, int n2, float f, float f2, float f3, float f4) {
        this.cifo = string;
        this.cifp = n;
        this.cifq = n2;
        this.cifr = f;
        this.cifs = f2;
        this.cift = f3;
        this.cifu = f4;
    }

    public static qte cei(String string) {
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        String[] stringArray = string.split("\\|");
        if (stringArray.length != 7) {
            nhv.aav(5, "SFPveMasteryProcInfo", "parse() Expected 7 fields, found " + stringArray.length + " in '" + string + "'");
            return null;
        }
        try {
            return new qte(stringArray[0].trim(), Integer.parseInt(stringArray[1].trim()), Integer.parseInt(stringArray[2].trim()), Float.parseFloat(stringArray[3].trim()), Float.parseFloat(stringArray[4].trim()), Float.parseFloat(stringArray[5].trim()), Float.parseFloat(stringArray[6].trim()));
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPveMasteryProcInfo", "parse() Invalid number in '" + string + "'");
            return null;
        }
    }

    public boolean viy() {
        return cifn.equals(this.cifo);
    }

    public int eko(int n) {
        if (this.viy()) {
            return n;
        }
        if (this.chvl == 0) {
            this.chvl = SFGamelogicInfo.sbz().arm(this.cifo);
            if (this.chvl <= 0) {
                nhv.aav(5, "SFPveMasteryProcInfo", "getSkillTypeToFire() Unknown proc skill '" + this.cifo + "'");
                this.chvl = -1;
            }
        }
        return this.chvl;
    }

    public String getSkillName() {
        return this.cifo;
    }

    public int aoe() {
        return this.cifp;
    }

    public int vky() {
        return this.cifq;
    }

    public float aof() {
        return this.cifr;
    }

    public float vkz() {
        return this.cifs;
    }

    public int emr(int n) {
        return Math.round(this.cift + this.cifu * (float)n);
    }
}

