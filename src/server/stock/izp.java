// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public abstract class izp
extends ast {
    private final String jqO;
    private final dzx jqP;
    private final itu jqQ;

    public izp(dzx dzx2) {
        super(dzx2);
        this.jqP = dzx2;
        this.jqO = "Request Handler Name: " + SFWebGateClanRequest.getRequestByType(this.Du()).toString();
        this.jqQ = new itu(dzx2.dzA);
    }

    protected String bMM() {
        return this.jqO;
    }

    protected dzx bMN() {
        return this.jqP;
    }

    protected itu bMO() {
        return this.jqQ;
    }
}

