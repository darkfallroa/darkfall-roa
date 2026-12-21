// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$StructureStateFilters
extends Enum {
    public static final /* enum */ Filters$StructureStateFilters Destroyed = new Filters$StructureStateFilters("Destroyed", 0);
    public static final /* enum */ Filters$StructureStateFilters Disabled = new Filters$StructureStateFilters("Disabled", 1);
    public static final /* enum */ Filters$StructureStateFilters All = new Filters$StructureStateFilters("All", 2);
    private static final Filters$StructureStateFilters[] abct;
    private static final /* synthetic */ Filters$StructureStateFilters[] abcu;

    public static Filters$StructureStateFilters[] values() {
        return (Filters$StructureStateFilters[])abcu.clone();
    }

    public static Filters$StructureStateFilters valueOf(String string) {
        return Enum.valueOf(Filters$StructureStateFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$StructureStateFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abct.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$StructureStateFilters.getValueCount();
    }

    public static final Filters$StructureStateFilters getValueByOrdinal(int n) {
        if (Filters$StructureStateFilters.isValidOrdinal(n)) {
            return abct[n];
        }
        return All;
    }

    private static /* synthetic */ Filters$StructureStateFilters[] kju() {
        return new Filters$StructureStateFilters[]{Destroyed, Disabled, All};
    }

    static {
        abcu = Filters$StructureStateFilters.kju();
        abct = (Filters$StructureStateFilters[])Filters$StructureStateFilters.class.getEnumConstants();
    }
}

