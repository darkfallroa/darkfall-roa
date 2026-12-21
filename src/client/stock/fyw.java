// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class fyw
extends SFMessageBase {
    protected SFGUID LightGUID = null;

    fyw() {
        super(1536);
    }

    fyw(int n) {
        super(n);
    }

    public SFGUID lga() {
        return this.LightGUID;
    }

    public void bhx(SFGUID sFGUID) {
        this.LightGUID = sFGUID;
    }
}

