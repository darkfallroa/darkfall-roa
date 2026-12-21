// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public abstract class ipq
extends ast {
    private final String jbx;
    private final iwb jby;
    private final hdj jbz;

    public ipq(iwb iwb2) {
        super(iwb2);
        this.jby = iwb2;
        this.jbx = "Journal Request Handler: " + SFWebGateJournalRequest.getRequestByType(this.Du()).toString();
        this.jbz = new hdj(iwb2.dzA);
    }

    protected String bIc() {
        return this.jbx;
    }

    protected iwb bId() {
        return this.jby;
    }

    protected hdj bIe() {
        return this.jbz;
    }
}

