// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$ChallengeFilters {
    Received,
    Issued;

    private static final Filters$ChallengeFilters[] ljC;

    public static final int getValueCount() {
        return ljC.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$ChallengeFilters.getValueCount();
    }

    public static final Filters$ChallengeFilters getValueByOrdinal(int n2) {
        if (Filters$ChallengeFilters.isValidOrdinal(n2)) {
            return ljC[n2];
        }
        return Received;
    }

    static {
        ljC = (Filters$ChallengeFilters[])Filters$ChallengeFilters.class.getEnumConstants();
    }
}

