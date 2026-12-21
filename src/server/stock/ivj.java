// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class ivj
extends SFMessageBase {
    protected SFGUID LightGUID = null;

    ivj() {
        super(1536);
    }

    ivj(int n2) {
        super(n2);
    }

    public SFGUID aES() {
        return this.LightGUID;
    }

    public void gh(SFGUID sFGUID) {
        this.LightGUID = sFGUID;
    }
}

