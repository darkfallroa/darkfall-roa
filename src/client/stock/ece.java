// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public abstract class ece
extends ebu {
    private final String abnu;
    private final ecf abnv;
    private final ecg abnw;

    public ece(ecf ecf2) {
        super(ecf2);
        this.abnv = ecf2;
        this.abnu = "Request Handler Name: " + SFWebGateClanRequest.getRequestByType(this.fin()).toString();
        this.abnw = new ecg(ecf2.ablf);
    }

    protected String klw() {
        return this.abnu;
    }

    protected ecf klx() {
        return this.abnv;
    }

    protected ecg kly() {
        return this.abnw;
    }
}

