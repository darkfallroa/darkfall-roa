// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$QuestFilters {
    Active,
    Solved;

    private static final Filters$QuestFilters[] jpm;

    public static final int getValueCount() {
        return jpm.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$QuestFilters.getValueCount();
    }

    public static final Filters$QuestFilters getValueByOrdinal(int n2) {
        if (Filters$QuestFilters.isValidOrdinal(n2)) {
            return jpm[n2];
        }
        return Active;
    }

    public String getName() {
        switch (this) {
            case Active: {
                return "Active";
            }
            case Solved: {
                return "Solved";
            }
        }
        return "";
    }

    static {
        jpm = (Filters$QuestFilters[])Filters$QuestFilters.class.getEnumConstants();
    }
}

