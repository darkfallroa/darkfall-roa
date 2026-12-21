// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentClanRoster$SortMode
extends Enum {
    public static final /* enum */ SFComponentClanRoster$SortMode NAME = new SFComponentClanRoster$SortMode("NAME", 0);
    public static final /* enum */ SFComponentClanRoster$SortMode RANK = new SFComponentClanRoster$SortMode("RANK", 1);
    public static final /* enum */ SFComponentClanRoster$SortMode ROLES = new SFComponentClanRoster$SortMode("ROLES", 2);
    public static final /* enum */ SFComponentClanRoster$SortMode STATUS = new SFComponentClanRoster$SortMode("STATUS", 3);
    public static final /* enum */ SFComponentClanRoster$SortMode LAST_ONLINE = new SFComponentClanRoster$SortMode("LAST_ONLINE", 4);
    private static final /* synthetic */ SFComponentClanRoster$SortMode[] cghl;

    public static SFComponentClanRoster$SortMode[] values() {
        return (SFComponentClanRoster$SortMode[])cghl.clone();
    }

    public static SFComponentClanRoster$SortMode valueOf(String string) {
        return Enum.valueOf(SFComponentClanRoster$SortMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentClanRoster$SortMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentClanRoster$SortMode[] vdk() {
        return new SFComponentClanRoster$SortMode[]{NAME, RANK, ROLES, STATUS, LAST_ONLINE};
    }

    static {
        cghl = SFComponentClanRoster$SortMode.vdk();
    }
}

