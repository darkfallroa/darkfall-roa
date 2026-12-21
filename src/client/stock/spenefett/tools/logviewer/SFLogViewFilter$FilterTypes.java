// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.logviewer;

public final class SFLogViewFilter$FilterTypes
extends Enum {
    public static final /* enum */ SFLogViewFilter$FilterTypes FILTER_FACILITY = new SFLogViewFilter$FilterTypes("FILTER_FACILITY", 0);
    public static final /* enum */ SFLogViewFilter$FilterTypes FILTER_OUTSTRING = new SFLogViewFilter$FilterTypes("FILTER_OUTSTRING", 1);
    public static final /* enum */ SFLogViewFilter$FilterTypes FILTER_TIME = new SFLogViewFilter$FilterTypes("FILTER_TIME", 2);
    private static final /* synthetic */ SFLogViewFilter$FilterTypes[] bnon;

    public static SFLogViewFilter$FilterTypes[] values() {
        return (SFLogViewFilter$FilterTypes[])bnon.clone();
    }

    public static SFLogViewFilter$FilterTypes valueOf(String string) {
        return Enum.valueOf(SFLogViewFilter$FilterTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLogViewFilter$FilterTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFLogViewFilter$FilterTypes[] rrn() {
        return new SFLogViewFilter$FilterTypes[]{FILTER_FACILITY, FILTER_OUTSTRING, FILTER_TIME};
    }

    static {
        bnon = SFLogViewFilter$FilterTypes.rrn();
    }
}

