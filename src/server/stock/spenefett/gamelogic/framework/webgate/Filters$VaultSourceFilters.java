// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$VaultSourceFilters {
    Players,
    Stations,
    Villages,
    Fortresses,
    Wars,
    Challenges;

    private static final Filters$VaultSourceFilters[] dHp;

    public static final int getValueCount() {
        return dHp.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$VaultSourceFilters.getValueCount();
    }

    public static final Filters$VaultSourceFilters getValueByOrdinal(int n2) {
        if (Filters$VaultSourceFilters.isValidOrdinal(n2)) {
            return dHp[n2];
        }
        return Players;
    }

    public final String getName() {
        switch (this) {
            case Challenges: {
                return "ChallengeName";
            }
            case Fortresses: {
                return "FortressName";
            }
            case Players: {
                return "FullName";
            }
            case Stations: {
                return "StationName";
            }
            case Villages: {
                return "VillageName";
            }
            case Wars: {
                return "WarName";
            }
        }
        return "";
    }

    static {
        dHp = (Filters$VaultSourceFilters[])Filters$VaultSourceFilters.class.getEnumConstants();
    }
}

