// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$ChallengeFilters
extends Enum {
    public static final /* enum */ Filters$ChallengeFilters Received = new Filters$ChallengeFilters("Received", 0);
    public static final /* enum */ Filters$ChallengeFilters Issued = new Filters$ChallengeFilters("Issued", 1);
    private static final Filters$ChallengeFilters[] abbu;
    private static final /* synthetic */ Filters$ChallengeFilters[] abbv;

    public static Filters$ChallengeFilters[] values() {
        return (Filters$ChallengeFilters[])abbv.clone();
    }

    public static Filters$ChallengeFilters valueOf(String string) {
        return Enum.valueOf(Filters$ChallengeFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$ChallengeFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abbu.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$ChallengeFilters.getValueCount();
    }

    public static final Filters$ChallengeFilters getValueByOrdinal(int n) {
        if (Filters$ChallengeFilters.isValidOrdinal(n)) {
            return abbu[n];
        }
        return Received;
    }

    private static /* synthetic */ Filters$ChallengeFilters[] kjh() {
        return new Filters$ChallengeFilters[]{Received, Issued};
    }

    static {
        abbv = Filters$ChallengeFilters.kjh();
        abbu = (Filters$ChallengeFilters[])Filters$ChallengeFilters.class.getEnumConstants();
    }
}

