// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class eif {
    static final /* synthetic */ int[] acgv;
    static final /* synthetic */ int[] acgw;
    static final /* synthetic */ int[] acgx;

    static {
        acgx = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            eif.acgx[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        acgw = new int[SFWebGateJournalRequest.values().length];
        try {
            eif.acgw[SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eif.acgw[SFWebGateJournalRequest.HighScoreFactionOrkHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eif.acgw[SFWebGateJournalRequest.HighScoreFactionAlfarHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        acgv = new int[Filters$TimeFilters.values().length];
        try {
            eif.acgv[Filters$TimeFilters.Day.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eif.acgv[Filters$TimeFilters.Week.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eif.acgv[Filters$TimeFilters.Month.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eif.acgv[Filters$TimeFilters.AllTime.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

