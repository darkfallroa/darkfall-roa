// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class emy
extends jad {
    private SFGUID LightGUID = null;

    emy() {
        this.cd(1536);
    }

    public void a(emy emy2) {
        this.LightGUID = emy2.LightGUID;
        super.e(emy2);
    }

    public SFGUID aES() {
        return this.LightGUID;
    }

    public void gh(SFGUID sFGUID) {
        this.LightGUID = sFGUID;
    }
}

