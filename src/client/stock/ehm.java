// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public abstract class ehm
extends ebu {
    private final String acdt;
    private final ehn acdu;
    private final eho acdv;

    public ehm(ehn ehn2) {
        super(ehn2);
        this.acdu = ehn2;
        this.acdt = "Journal Request Handler: " + SFWebGateJournalRequest.getRequestByType(this.fin()).toString();
        this.acdv = new eho(ehn2.ablf);
    }

    protected String knt() {
        return this.acdt;
    }

    protected ehn knu() {
        return this.acdu;
    }

    protected eho knv() {
        return this.acdv;
    }
}

