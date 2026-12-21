// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class eje {
    static final /* synthetic */ int[] ackc;
    static final /* synthetic */ int[] ackd;
    static final /* synthetic */ int[] acke;

    static {
        acke = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            eje.acke[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ackd = new int[Filters$TimeFilters.values().length];
        try {
            eje.ackd[Filters$TimeFilters.Day.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackd[Filters$TimeFilters.Week.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackd[Filters$TimeFilters.Month.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackd[Filters$TimeFilters.AllTime.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ackc = new int[SFWebGateJournalRequest.values().length];
        try {
            eje.ackc[SFWebGateJournalRequest.HighScoreMonsterHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackc[SFWebGateJournalRequest.HighScoreCraftingHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackc[SFWebGateJournalRequest.HighScoreEnchantedHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackc[SFWebGateJournalRequest.HighScoreShipsHarvester.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackc[SFWebGateJournalRequest.HighScoreWarhulksHarvester.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackc[SFWebGateJournalRequest.HighScoreCannonsHarvester.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eje.ackc[SFWebGateJournalRequest.HighScoreCityElementsHarvester.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

