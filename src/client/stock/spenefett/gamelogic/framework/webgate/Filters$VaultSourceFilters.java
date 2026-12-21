// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$VaultSourceFilters
extends Enum {
    public static final /* enum */ Filters$VaultSourceFilters Players = new Filters$VaultSourceFilters("Players", 0);
    public static final /* enum */ Filters$VaultSourceFilters Stations = new Filters$VaultSourceFilters("Stations", 1);
    public static final /* enum */ Filters$VaultSourceFilters Villages = new Filters$VaultSourceFilters("Villages", 2);
    public static final /* enum */ Filters$VaultSourceFilters Fortresses = new Filters$VaultSourceFilters("Fortresses", 3);
    public static final /* enum */ Filters$VaultSourceFilters Wars = new Filters$VaultSourceFilters("Wars", 4);
    public static final /* enum */ Filters$VaultSourceFilters Challenges = new Filters$VaultSourceFilters("Challenges", 5);
    private static final Filters$VaultSourceFilters[] abcx;
    private static final /* synthetic */ Filters$VaultSourceFilters[] abcy;

    public static Filters$VaultSourceFilters[] values() {
        return (Filters$VaultSourceFilters[])abcy.clone();
    }

    public static Filters$VaultSourceFilters valueOf(String string) {
        return Enum.valueOf(Filters$VaultSourceFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$VaultSourceFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcx.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$VaultSourceFilters.getValueCount();
    }

    public static final Filters$VaultSourceFilters getValueByOrdinal(int n) {
        if (Filters$VaultSourceFilters.isValidOrdinal(n)) {
            return abcx[n];
        }
        return Players;
    }

    public final String getName() {
        switch (this.ordinal()) {
            case 5: {
                return "ChallengeName";
            }
            case 3: {
                return "FortressName";
            }
            case 0: {
                return "FullName";
            }
            case 1: {
                return "StationName";
            }
            case 2: {
                return "VillageName";
            }
            case 4: {
                return "WarName";
            }
        }
        return "";
    }

    private static /* synthetic */ Filters$VaultSourceFilters[] kjw() {
        return new Filters$VaultSourceFilters[]{Players, Stations, Villages, Fortresses, Wars, Challenges};
    }

    static {
        abcy = Filters$VaultSourceFilters.kjw();
        abcx = (Filters$VaultSourceFilters[])Filters$VaultSourceFilters.class.getEnumConstants();
    }
}

