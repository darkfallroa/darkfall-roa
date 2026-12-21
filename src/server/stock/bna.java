// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bna
extends SFMiddlewareMessage {
    private SFGUID gQ;

    public bna() {
        super(264);
    }

    public SFGUID cD() {
        return this.gQ;
    }

    public void m(SFGUID sFGUID) {
        this.gQ = sFGUID;
    }
}

