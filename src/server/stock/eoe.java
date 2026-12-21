// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogViewFilter$FilterTypes;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class eoe {
    private SFLogViewFilter$FilterTypes fug = null;
    private SFLogViewFilter$CheckTypes fuh = null;
    private int fui = 0;
    private String fuj = null;
    private boolean Enabled = true;

    public SFLogViewFilter$FilterTypes aFg() {
        return this.fug;
    }

    public void a(SFLogViewFilter$FilterTypes sFLogViewFilter$FilterTypes) {
        this.fug = sFLogViewFilter$FilterTypes;
    }

    public SFLogViewFilter$CheckTypes aFh() {
        return this.fuh;
    }

    public void a(SFLogViewFilter$CheckTypes sFLogViewFilter$CheckTypes) {
        this.fuh = sFLogViewFilter$CheckTypes;
    }

    public int aFi() {
        return this.fui;
    }

    public void qX(int n2) {
        this.fui = n2;
    }

    public String getExpression() {
        return this.fuj;
    }

    public void setExpression(String string) {
        this.fuj = string;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl2) {
        this.Enabled = bl2;
    }

    public eoe aFj() {
        eoe eoe2 = new eoe();
        eoe2.a(this.fug);
        eoe2.a(this.fuh);
        eoe2.qX(this.fui);
        eoe2.setExpression(this.fuj);
        eoe2.setEnabled(this.Enabled);
        return eoe2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(this.fug.name());
        stringBuilder.append("'   '");
        stringBuilder.append(this.fuh.name());
        stringBuilder.append("'   '");
        stringBuilder.append(dkh.etx[this.fui]);
        stringBuilder.append("'   '");
        stringBuilder.append(this.fuj);
        stringBuilder.append("'   ");
        if (this.Enabled) {
            stringBuilder.append("Enabled");
        } else {
            stringBuilder.append("Disabled");
        }
        return stringBuilder.toString();
    }

    public boolean validate() {
        if (this.fug == null) {
            return false;
        }
        if (this.fuh == null) {
            return false;
        }
        if (this.fui < 0 || this.fui > 6) {
            return false;
        }
        return this.fuj != null && !this.fuj.trim().equals("");
    }

    public static String[] aFk() {
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        String[] stringArray = new String[sFLogViewFilter$CheckTypesArray.length];
        for (int i2 = 0; i2 < sFLogViewFilter$CheckTypesArray.length; ++i2) {
            stringArray[i2] = sFLogViewFilter$CheckTypesArray[i2].name();
        }
        return stringArray;
    }

    public static String[] aFl() {
        SFLogViewFilter$FilterTypes[] sFLogViewFilter$FilterTypesArray = SFLogViewFilter$FilterTypes.values();
        String[] stringArray = new String[sFLogViewFilter$FilterTypesArray.length];
        for (int i2 = 0; i2 < sFLogViewFilter$FilterTypesArray.length; ++i2) {
            stringArray[i2] = sFLogViewFilter$FilterTypesArray[i2].name();
        }
        return stringArray;
    }

    public static String[] aFm() {
        return dkh.etx;
    }

    public static SFLogViewFilter$CheckTypes if(String string) {
        if (string == null) {
            dkh.c(5, "SFLogViewFilter", "getCheckType() CheckTypeName is null.");
            return null;
        }
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        for (int i2 = 0; i2 < sFLogViewFilter$CheckTypesArray.length; ++i2) {
            if (!sFLogViewFilter$CheckTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFLogViewFilter$CheckTypesArray[i2];
        }
        dkh.c(5, "SFLogViewFilter", "getCheckType() CheckTypeName '" + string + "' is invalid.");
        return null;
    }

    public static SFLogViewFilter$FilterTypes ig(String string) {
        if (string == null) {
            dkh.c(5, "SFLogViewFilter", "getFilterType() FilterName is null.");
            return null;
        }
        SFLogViewFilter$FilterTypes[] sFLogViewFilter$FilterTypesArray = SFLogViewFilter$FilterTypes.values();
        for (int i2 = 0; i2 < sFLogViewFilter$FilterTypesArray.length; ++i2) {
            if (!sFLogViewFilter$FilterTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFLogViewFilter$FilterTypesArray[i2];
        }
        dkh.c(5, "SFLogViewFilter", "getFilterType() FilterName '" + string + "' is invalid.");
        return null;
    }

    public static int ih(String string) {
        if (string == null) {
            dkh.c(5, "SFLogViewFilter", "getLogLevel() LogLevelName is null.");
            return -1;
        }
        for (int i2 = 0; i2 < dkh.etx.length; ++i2) {
            if (!dkh.etx[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFLogViewFilter", "getLogLevel() LogLevelName '" + string + "' is invalid.");
        return -1;
    }
}

