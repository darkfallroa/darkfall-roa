// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentQuestView$OutcomeEnum
extends Enum {
    public static final /* enum */ SFComponentQuestView$OutcomeEnum Accepted = new SFComponentQuestView$OutcomeEnum("Accepted", 0);
    public static final /* enum */ SFComponentQuestView$OutcomeEnum Declined = new SFComponentQuestView$OutcomeEnum("Declined", 1);
    private static final /* synthetic */ SFComponentQuestView$OutcomeEnum[] asid;

    public static SFComponentQuestView$OutcomeEnum[] values() {
        return (SFComponentQuestView$OutcomeEnum[])asid.clone();
    }

    public static SFComponentQuestView$OutcomeEnum valueOf(String string) {
        return Enum.valueOf(SFComponentQuestView$OutcomeEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentQuestView$OutcomeEnum() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentQuestView$OutcomeEnum[] nnw() {
        return new SFComponentQuestView$OutcomeEnum[]{Accepted, Declined};
    }

    static {
        asid = SFComponentQuestView$OutcomeEnum.nnw();
    }
}

