// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.logviewer;

import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogViewFilter$FilterTypes;

public class SFLogViewFilter {
    private SFLogViewFilter$FilterTypes bnoi = null;
    private SFLogViewFilter$CheckTypes bnoj = null;
    private int bnok = 0;
    private String bnol = null;
    private boolean Enabled = true;

    public SFLogViewFilter$FilterTypes rre() {
        return this.bnoi;
    }

    public void aaa(SFLogViewFilter$FilterTypes sFLogViewFilter$FilterTypes) {
        this.bnoi = sFLogViewFilter$FilterTypes;
    }

    public SFLogViewFilter$CheckTypes rrf() {
        return this.bnoj;
    }

    public void aaa(SFLogViewFilter$CheckTypes sFLogViewFilter$CheckTypes) {
        this.bnoj = sFLogViewFilter$CheckTypes;
    }

    public int rrg() {
        return this.bnok;
    }

    public void dvf(int n) {
        this.bnok = n;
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

    public SFLogViewFilter rri() {
        SFLogViewFilter sFLogViewFilter = new SFLogViewFilter();
        sFLogViewFilter.aaa(this.bnoi);
        sFLogViewFilter.aaa(this.bnoj);
        sFLogViewFilter.dvf(this.bnok);
        sFLogViewFilter.bnp(this.bnol);
        sFLogViewFilter.setEnabled(this.Enabled);
        return sFLogViewFilter;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(this.bnoi.name());
        stringBuilder.append("'   '");
        stringBuilder.append(this.bnoj.name());
        stringBuilder.append("'   '");
        stringBuilder.append(nhv.btjb[this.bnok]);
        stringBuilder.append("'   '");
        stringBuilder.append(this.bnol);
        stringBuilder.append("'   ");
        if (this.Enabled) {
            stringBuilder.append("Enabled");
        } else {
            stringBuilder.append("Disabled");
        }
        return stringBuilder.toString();
    }

    public boolean dwj() {
        if (this.bnoi == null) {
            return false;
        }
        if (this.bnoj == null) {
            return false;
        }
        if (this.bnok < 0 || this.bnok > 6) {
            return false;
        }
        return this.bnol != null && !this.bnol.trim().equals("");
    }

    public static String[] rrj() {
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        String[] stringArray = new String[sFLogViewFilter$CheckTypesArray.length];
        for (int i = 0; i < sFLogViewFilter$CheckTypesArray.length; ++i) {
            stringArray[i] = sFLogViewFilter$CheckTypesArray[i].name();
        }
        return stringArray;
    }

    public static String[] rrk() {
        SFLogViewFilter$FilterTypes[] sFLogViewFilter$FilterTypesArray = SFLogViewFilter$FilterTypes.values();
        String[] stringArray = new String[sFLogViewFilter$FilterTypesArray.length];
        for (int i = 0; i < sFLogViewFilter$FilterTypesArray.length; ++i) {
            stringArray[i] = sFLogViewFilter$FilterTypesArray[i].name();
        }
        return stringArray;
    }

    public static String[] rrl() {
        return nhv.btjb;
    }

    public static SFLogViewFilter$CheckTypes bnq(String string) {
        if (string == null) {
            nhv.aav(5, "SFLogViewFilter", "getCheckType() CheckTypeName is null.");
            return null;
        }
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        for (int i = 0; i < sFLogViewFilter$CheckTypesArray.length; ++i) {
            if (!sFLogViewFilter$CheckTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFLogViewFilter$CheckTypesArray[i];
        }
        nhv.aav(5, "SFLogViewFilter", "getCheckType() CheckTypeName '" + string + "' is invalid.");
        return null;
    }

    public static SFLogViewFilter$FilterTypes bnr(String string) {
        if (string == null) {
            nhv.aav(5, "SFLogViewFilter", "getFilterType() FilterName is null.");
            return null;
        }
        SFLogViewFilter$FilterTypes[] sFLogViewFilter$FilterTypesArray = SFLogViewFilter$FilterTypes.values();
        for (int i = 0; i < sFLogViewFilter$FilterTypesArray.length; ++i) {
            if (!sFLogViewFilter$FilterTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFLogViewFilter$FilterTypesArray[i];
        }
        nhv.aav(5, "SFLogViewFilter", "getFilterType() FilterName '" + string + "' is invalid.");
        return null;
    }

    public static int bns(String string) {
        if (string == null) {
            nhv.aav(5, "SFLogViewFilter", "getLogLevel() LogLevelName is null.");
            return -1;
        }
        for (int i = 0; i < nhv.btjb.length; ++i) {
            if (!nhv.btjb[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFLogViewFilter", "getLogLevel() LogLevelName '" + string + "' is invalid.");
        return -1;
    }
}

