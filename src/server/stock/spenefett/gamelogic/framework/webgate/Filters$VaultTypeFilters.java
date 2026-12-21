// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;

public enum Filters$VaultTypeFilters {
    Contributed,
    WithDrawn;

    private static final Filters$VaultTypeFilters[] dCG;

    public static final int getValueCount() {
        return dCG.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$VaultTypeFilters.getValueCount();
    }

    public static final Filters$VaultTypeFilters getValueByOrdinal(int n2) {
        if (Filters$VaultTypeFilters.isValidOrdinal(n2)) {
            return dCG[n2];
        }
        return Contributed;
    }

    public String getName(Filters$VaultSourceFilters filters$VaultSourceFilters) {
        switch (filters$VaultSourceFilters) {
            case Fortresses: 
            case Stations: 
            case Villages: 
            case Wars: {
                return "";
            }
            case Players: {
                switch (this) {
                    case Contributed: {
                        return "Contributed";
                    }
                    case WithDrawn: {
                        return "Withdrawn";
                    }
                }
                break;
            }
            case Challenges: {
                switch (this) {
                    case Contributed: {
                        return "Wins";
                    }
                    case WithDrawn: {
                        return "Losses";
                    }
                }
            }
        }
        return "";
    }

    static {
        dCG = (Filters$VaultTypeFilters[])Filters$VaultTypeFilters.class.getEnumConstants();
    }
}

