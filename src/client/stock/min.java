// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class min
extends mfr {
    private SFGUID LightGUID = null;

    min() {
        this.clt(1536);
    }

    public void aaa(min min2) {
        this.LightGUID = min2.LightGUID;
        super.aae(min2);
    }

    public SFGUID lga() {
        return this.LightGUID;
    }

    public void bhx(SFGUID sFGUID) {
        this.LightGUID = sFGUID;
    }
}

