// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogViewFilter$FilterTypes;

class mwa {
    static final /* synthetic */ int[] bnui;
    static final /* synthetic */ int[] bnuj;

    static {
        bnuj = new int[SFLogViewFilter$CheckTypes.values().length];
        try {
            mwa.bnuj[SFLogViewFilter$CheckTypes.CONTAINS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mwa.bnuj[SFLogViewFilter$CheckTypes.STARTS_WITH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bnui = new int[SFLogViewFilter$FilterTypes.values().length];
        try {
            mwa.bnui[SFLogViewFilter$FilterTypes.FILTER_FACILITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mwa.bnui[SFLogViewFilter$FilterTypes.FILTER_OUTSTRING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mwa.bnui[SFLogViewFilter$FilterTypes.FILTER_TIME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

