// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;

public abstract class eha
extends ebu {
    private final String accm;
    private final ehb accn;
    private final ehc acco;

    public eha(ehb ehb2) {
        super(ehb2);
        this.accn = ehb2;
        this.accm = "External Request Handler: " + SFWebGateExternalRequest.getRequestByType(this.fin()).toString();
        this.acco = new ehc(ehb2.ablf);
    }

    protected String kno() {
        return this.accm;
    }

    protected ehb knp() {
        return this.accn;
    }

    protected ehc knq() {
        return this.acco;
    }
}

