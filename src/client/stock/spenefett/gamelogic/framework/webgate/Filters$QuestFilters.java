// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$QuestFilters
extends Enum {
    public static final /* enum */ Filters$QuestFilters Active = new Filters$QuestFilters("Active", 0);
    public static final /* enum */ Filters$QuestFilters Solved = new Filters$QuestFilters("Solved", 1);
    private static final Filters$QuestFilters[] abcp;
    private static final /* synthetic */ Filters$QuestFilters[] abcq;

    public static Filters$QuestFilters[] values() {
        return (Filters$QuestFilters[])abcq.clone();
    }

    public static Filters$QuestFilters valueOf(String string) {
        return Enum.valueOf(Filters$QuestFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$QuestFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcp.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$QuestFilters.getValueCount();
    }

    public static final Filters$QuestFilters getValueByOrdinal(int n) {
        if (Filters$QuestFilters.isValidOrdinal(n)) {
            return abcp[n];
        }
        return Active;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 0: {
                return "Active";
            }
            case 1: {
                return "Solved";
            }
        }
        return "";
    }

    private static /* synthetic */ Filters$QuestFilters[] kjs() {
        return new Filters$QuestFilters[]{Active, Solved};
    }

    static {
        abcq = Filters$QuestFilters.kjs();
        abcp = (Filters$QuestFilters[])Filters$QuestFilters.class.getEnumConstants();
    }
}

