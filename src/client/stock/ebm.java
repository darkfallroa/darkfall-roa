// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;

class ebm {
    static final /* synthetic */ int[] abba;
    static final /* synthetic */ int[] abbb;

    static {
        abbb = new int[Filters$VaultSourceFilters.values().length];
        try {
            ebm.abbb[Filters$VaultSourceFilters.Fortresses.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abbb[Filters$VaultSourceFilters.Stations.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abbb[Filters$VaultSourceFilters.Villages.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abbb[Filters$VaultSourceFilters.Challenges.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abbb[Filters$VaultSourceFilters.Wars.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abbb[Filters$VaultSourceFilters.Players.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        abba = new int[Filters$TimeFilters.values().length];
        try {
            ebm.abba[Filters$TimeFilters.AllTime.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abba[Filters$TimeFilters.Month.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abba[Filters$TimeFilters.Week.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebm.abba[Filters$TimeFilters.Day.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

