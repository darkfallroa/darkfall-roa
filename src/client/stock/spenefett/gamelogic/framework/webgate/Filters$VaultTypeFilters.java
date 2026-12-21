// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;

public final class Filters$VaultTypeFilters
extends Enum {
    public static final /* enum */ Filters$VaultTypeFilters Contributed = new Filters$VaultTypeFilters("Contributed", 0);
    public static final /* enum */ Filters$VaultTypeFilters WithDrawn = new Filters$VaultTypeFilters("WithDrawn", 1);
    private static final Filters$VaultTypeFilters[] abcz;
    private static final /* synthetic */ Filters$VaultTypeFilters[] abda;

    public static Filters$VaultTypeFilters[] values() {
        return (Filters$VaultTypeFilters[])abda.clone();
    }

    public static Filters$VaultTypeFilters valueOf(String string) {
        return Enum.valueOf(Filters$VaultTypeFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$VaultTypeFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcz.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$VaultTypeFilters.getValueCount();
    }

    public static final Filters$VaultTypeFilters getValueByOrdinal(int n) {
        if (Filters$VaultTypeFilters.isValidOrdinal(n)) {
            return abcz[n];
        }
        return Contributed;
    }

    public String getName(Filters$VaultSourceFilters filters$VaultSourceFilters) {
        switch (filters$VaultSourceFilters.ordinal()) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                return "";
            }
            case 0: {
                switch (this.ordinal()) {
                    case 0: {
                        return "Contributed";
                    }
                    case 1: {
                        return "Withdrawn";
                    }
                }
                break;
            }
            case 5: {
                switch (this.ordinal()) {
                    case 0: {
                        return "Wins";
                    }
                    case 1: {
                        return "Losses";
                    }
                }
            }
        }
        return "";
    }

    private static /* synthetic */ Filters$VaultTypeFilters[] kjx() {
        return new Filters$VaultTypeFilters[]{Contributed, WithDrawn};
    }

    static {
        abda = Filters$VaultTypeFilters.kjx();
        abcz = (Filters$VaultTypeFilters[])Filters$VaultTypeFilters.class.getEnumConstants();
    }
}

