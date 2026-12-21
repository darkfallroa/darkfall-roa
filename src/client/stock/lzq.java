// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class lzq
extends SFMiddlewareMessage {
    private SFGUID aom;
    private SFGUID dbz;

    public lzq() {
        super(263);
    }

    public SFGUID aek() {
        return this.aom;
    }

    public void aam(SFGUID sFGUID) {
        this.aom = sFGUID;
    }

    public SFGUID boo() {
        return this.dbz;
    }

    public void avt(SFGUID sFGUID) {
        this.dbz = sFGUID;
    }
}

