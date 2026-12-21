// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;

public class mwy
implements Comparable {
    private int bnxb = 0;
    private SFLogViewFilter$CheckTypes bnoj = null;
    private String ahk = null;
    private String bnol = null;
    private boolean Enabled = true;

    public int ruj() {
        return this.bnxb;
    }

    public void dvn(int n) {
        this.bnxb = n;
    }

    public SFLogViewFilter$CheckTypes rrf() {
        return this.bnoj;
    }

    public void aaa(SFLogViewFilter$CheckTypes sFLogViewFilter$CheckTypes) {
        this.bnoj = sFLogViewFilter$CheckTypes;
    }

    public String acb() {
        return this.ahk;
    }

    public void aam(String string) {
        this.ahk = string;
    }

    public String rrh() {
        return this.bnol;
    }

    public void bnp(String string) {
        this.bnol = string;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl) {
        this.Enabled = bl;
    }

    public int compareTo(Object object) {
        int n = ((mwy)object).ruj();
        if (this.bnxb > n) {
            return 1;
        }
        if (this.bnxb < n) {
            return -1;
        }
        return 0;
    }

    public mwy ruk() {
        mwy mwy2 = new mwy();
        mwy2.dvn(this.bnxb);
        mwy2.aaa(this.bnoj);
        mwy2.aam(this.ahk);
        mwy2.bnp(this.bnol);
        mwy2.setEnabled(this.Enabled);
        return mwy2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.bnxb);
        stringBuilder.append(" '");
        stringBuilder.append(this.ahk);
        stringBuilder.append("' '");
        stringBuilder.append(this.bnoj.name());
        stringBuilder.append("' '");
        stringBuilder.append(this.bnol);
        stringBuilder.append("' ");
        if (this.Enabled) {
            stringBuilder.append("Enabled");
        } else {
            stringBuilder.append("Disabled");
        }
        return stringBuilder.toString();
    }

    public static String[] rrj() {
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        String[] stringArray = new String[sFLogViewFilter$CheckTypesArray.length];
        for (int i = 0; i < sFLogViewFilter$CheckTypesArray.length; ++i) {
            stringArray[i] = sFLogViewFilter$CheckTypesArray[i].name();
        }
        return stringArray;
    }

    public static SFLogViewFilter$CheckTypes bnq(String string) {
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectViewFilter", "getCheckType() CheckTypeName is null.");
            return null;
        }
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        for (int i = 0; i < sFLogViewFilter$CheckTypesArray.length; ++i) {
            if (!sFLogViewFilter$CheckTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFLogViewFilter$CheckTypesArray[i];
        }
        nhv.aav(5, "SFSpecialEffectViewFilter", "getCheckType() CheckTypeName '" + string + "' is invalid.");
        return null;
    }
}

