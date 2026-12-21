// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogViewFilter$FilterTypes;

class dfx {
    static final /* synthetic */ int[] eqi;
    static final /* synthetic */ int[] eqj;

    static {
        eqj = new int[SFLogViewFilter$CheckTypes.values().length];
        try {
            dfx.eqj[SFLogViewFilter$CheckTypes.CONTAINS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dfx.eqj[SFLogViewFilter$CheckTypes.STARTS_WITH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eqi = new int[SFLogViewFilter$FilterTypes.values().length];
        try {
            dfx.eqi[SFLogViewFilter$FilterTypes.FILTER_FACILITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dfx.eqi[SFLogViewFilter$FilterTypes.FILTER_OUTSTRING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dfx.eqi[SFLogViewFilter$FilterTypes.FILTER_TIME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

