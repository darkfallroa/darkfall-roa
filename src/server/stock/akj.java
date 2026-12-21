// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class akj
extends SFMiddlewareMessage {
    private SFGUID gQ;
    private SFGUID kT;

    public akj() {
        super(263);
    }

    public SFGUID cD() {
        return this.gQ;
    }

    public void m(SFGUID sFGUID) {
        this.gQ = sFGUID;
    }

    public SFGUID yc() {
        return this.kT;
    }

    public void bq(SFGUID sFGUID) {
        this.kT = sFGUID;
    }
}

