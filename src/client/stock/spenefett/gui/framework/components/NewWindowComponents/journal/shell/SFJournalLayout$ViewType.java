// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents.journal.shell;

public final class SFJournalLayout$ViewType
extends Enum {
    public static final /* enum */ SFJournalLayout$ViewType LIST = new SFJournalLayout$ViewType("LIST", 0);
    public static final /* enum */ SFJournalLayout$ViewType TABLE = new SFJournalLayout$ViewType("TABLE", 1);
    public static final /* enum */ SFJournalLayout$ViewType MASTER_DETAIL = new SFJournalLayout$ViewType("MASTER_DETAIL", 2);
    public static final /* enum */ SFJournalLayout$ViewType CUSTOM = new SFJournalLayout$ViewType("CUSTOM", 3);
    private static final /* synthetic */ SFJournalLayout$ViewType[] cwps;

    public static SFJournalLayout$ViewType[] values() {
        return (SFJournalLayout$ViewType[])cwps.clone();
    }

    public static SFJournalLayout$ViewType valueOf(String string) {
        return Enum.valueOf(SFJournalLayout$ViewType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFJournalLayout$ViewType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFJournalLayout$ViewType[] ypq() {
        return new SFJournalLayout$ViewType[]{LIST, TABLE, MASTER_DETAIL, CUSTOM};
    }

    static {
        cwps = SFJournalLayout$ViewType.ypq();
    }
}

