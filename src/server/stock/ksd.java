// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;

class ksd {
    static final /* synthetic */ int[] cQa;
    static final /* synthetic */ int[] gRs;

    static {
        gRs = new int[Filters$VaultSourceFilters.values().length];
        try {
            ksd.gRs[Filters$VaultSourceFilters.Fortresses.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ksd.gRs[Filters$VaultSourceFilters.Stations.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ksd.gRs[Filters$VaultSourceFilters.Villages.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ksd.gRs[Filters$VaultSourceFilters.Challenges.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ksd.gRs[Filters$VaultSourceFilters.Wars.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ksd.gRs[Filters$VaultSourceFilters.Players.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQa = new int[Filters$TimeFilters.values().length];
        try {
            ksd.cQa[Filters$TimeFilters.Month.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ksd.cQa[Filters$TimeFilters.Week.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ksd.cQa[Filters$TimeFilters.Day.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

