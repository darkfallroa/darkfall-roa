// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.logviewer;

public final class SFLogViewFilter$CheckTypes
extends Enum {
    public static final /* enum */ SFLogViewFilter$CheckTypes CONTAINS = new SFLogViewFilter$CheckTypes("CONTAINS", 0);
    public static final /* enum */ SFLogViewFilter$CheckTypes STARTS_WITH = new SFLogViewFilter$CheckTypes("STARTS_WITH", 1);
    private static final /* synthetic */ SFLogViewFilter$CheckTypes[] bnom;

    public static SFLogViewFilter$CheckTypes[] values() {
        return (SFLogViewFilter$CheckTypes[])bnom.clone();
    }

    public static SFLogViewFilter$CheckTypes valueOf(String string) {
        return Enum.valueOf(SFLogViewFilter$CheckTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLogViewFilter$CheckTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFLogViewFilter$CheckTypes[] rrm() {
        return new SFLogViewFilter$CheckTypes[]{CONTAINS, STARTS_WITH};
    }

    static {
        bnom = SFLogViewFilter$CheckTypes.rrm();
    }
}

