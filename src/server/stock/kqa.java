// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class kqa {
    static final /* synthetic */ int[] qs;
    static final /* synthetic */ int[] cQa;
    static final /* synthetic */ int[] cQb;

    static {
        cQb = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            kqa.cQb[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQa = new int[Filters$TimeFilters.values().length];
        try {
            kqa.cQa[Filters$TimeFilters.Day.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.cQa[Filters$TimeFilters.Week.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.cQa[Filters$TimeFilters.Month.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.cQa[Filters$TimeFilters.AllTime.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        qs = new int[SFWebGateJournalRequest.values().length];
        try {
            kqa.qs[SFWebGateJournalRequest.HighScoreMonsterHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.qs[SFWebGateJournalRequest.HighScoreCraftingHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.qs[SFWebGateJournalRequest.HighScoreEnchantedHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.qs[SFWebGateJournalRequest.HighScoreShipsHarvester.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.qs[SFWebGateJournalRequest.HighScoreWarhulksHarvester.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.qs[SFWebGateJournalRequest.HighScoreCannonsHarvester.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kqa.qs[SFWebGateJournalRequest.HighScoreCityElementsHarvester.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

