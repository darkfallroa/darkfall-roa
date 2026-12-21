// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class cbj {
    static final /* synthetic */ int[] cQa;
    static final /* synthetic */ int[] qs;
    static final /* synthetic */ int[] cQb;

    static {
        cQb = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            cbj.cQb[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        qs = new int[SFWebGateJournalRequest.values().length];
        try {
            cbj.qs[SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbj.qs[SFWebGateJournalRequest.HighScoreFactionOrkHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbj.qs[SFWebGateJournalRequest.HighScoreFactionAlfarHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQa = new int[Filters$TimeFilters.values().length];
        try {
            cbj.cQa[Filters$TimeFilters.Day.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbj.cQa[Filters$TimeFilters.Week.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbj.cQa[Filters$TimeFilters.Month.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbj.cQa[Filters$TimeFilters.AllTime.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

