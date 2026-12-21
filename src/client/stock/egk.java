// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;

class egk {
    static final /* synthetic */ int[] acbm;
    static final /* synthetic */ int[] acbn;

    static {
        acbn = new int[Filters$VaultSourceFilters.values().length];
        try {
            egk.acbn[Filters$VaultSourceFilters.Fortresses.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egk.acbn[Filters$VaultSourceFilters.Stations.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egk.acbn[Filters$VaultSourceFilters.Villages.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egk.acbn[Filters$VaultSourceFilters.Challenges.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egk.acbn[Filters$VaultSourceFilters.Wars.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egk.acbn[Filters$VaultSourceFilters.Players.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        acbm = new int[Filters$TimeFilters.values().length];
        try {
            egk.acbm[Filters$TimeFilters.Month.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egk.acbm[Filters$TimeFilters.Week.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egk.acbm[Filters$TimeFilters.Day.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

