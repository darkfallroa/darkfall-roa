// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;

public abstract class kjc
extends ast {
    private final String kxd;
    private final jci kxe;
    private final cyy kxf;

    public kjc(jci jci2) {
        super(jci2);
        this.kxe = jci2;
        this.kxd = "External Request Handler: " + SFWebGateExternalRequest.getRequestByType(this.Du()).toString();
        this.kxf = new cyy(jci2.dzA);
    }

    protected String cbR() {
        return this.kxd;
    }

    protected jci cbS() {
        return this.kxe;
    }

    protected cyy cbT() {
        return this.kxf;
    }
}

