// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class lzr
extends SFMiddlewareMessage {
    private SFGUID aom;

    public lzr() {
        super(264);
    }

    public SFGUID aek() {
        return this.aom;
    }

    public void aam(SFGUID sFGUID) {
        this.aom = sFGUID;
    }
}

