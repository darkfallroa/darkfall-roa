// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class gav
implements Comparable {
    private int hcc = 0;
    private SFLogViewFilter$CheckTypes fuh = null;
    private String aGX = null;
    private String fuj = null;
    private boolean Enabled = true;

    public int bag() {
        return this.hcc;
    }

    public void va(int n2) {
        this.hcc = n2;
    }

    public SFLogViewFilter$CheckTypes aFh() {
        return this.fuh;
    }

    public void a(SFLogViewFilter$CheckTypes sFLogViewFilter$CheckTypes) {
        this.fuh = sFLogViewFilter$CheckTypes;
    }

    public String getNodeName() {
        return this.aGX;
    }

    public void co(String string) {
        this.aGX = string;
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

    public int compareTo(Object object) {
        int n2 = ((gav)object).bag();
        if (this.hcc > n2) {
            return 1;
        }
        if (this.hcc < n2) {
            return -1;
        }
        return 0;
    }

    public gav bah() {
        gav gav2 = new gav();
        gav2.va(this.hcc);
        gav2.a(this.fuh);
        gav2.co(this.aGX);
        gav2.setExpression(this.fuj);
        gav2.setEnabled(this.Enabled);
        return gav2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.hcc);
        stringBuilder.append(" '");
        stringBuilder.append(this.aGX);
        stringBuilder.append("' '");
        stringBuilder.append(this.fuh.name());
        stringBuilder.append("' '");
        stringBuilder.append(this.fuj);
        stringBuilder.append("' ");
        if (this.Enabled) {
            stringBuilder.append("Enabled");
        } else {
            stringBuilder.append("Disabled");
        }
        return stringBuilder.toString();
    }

    public static String[] aFk() {
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        String[] stringArray = new String[sFLogViewFilter$CheckTypesArray.length];
        for (int i2 = 0; i2 < sFLogViewFilter$CheckTypesArray.length; ++i2) {
            stringArray[i2] = sFLogViewFilter$CheckTypesArray[i2].name();
        }
        return stringArray;
    }

    public static SFLogViewFilter$CheckTypes if(String string) {
        if (string == null) {
            dkh.c(5, "SFSpecialEffectViewFilter", "getCheckType() CheckTypeName is null.");
            return null;
        }
        SFLogViewFilter$CheckTypes[] sFLogViewFilter$CheckTypesArray = SFLogViewFilter$CheckTypes.values();
        for (int i2 = 0; i2 < sFLogViewFilter$CheckTypesArray.length; ++i2) {
            if (!sFLogViewFilter$CheckTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFLogViewFilter$CheckTypesArray[i2];
        }
        dkh.c(5, "SFSpecialEffectViewFilter", "getCheckType() CheckTypeName '" + string + "' is invalid.");
        return null;
    }
}

