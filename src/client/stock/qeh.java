// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class qeh
extends gmg {
    private SFGUID vtm = null;
    private boolean Available = false;

    qeh() {
        super(10275);
    }

    public SFGUID lrg() {
        return this.vtm;
    }

    public void bjl(SFGUID sFGUID) {
        this.vtm = sFGUID;
    }

    public boolean isAvailable() {
        return this.Available;
    }

    public void bth(boolean bl) {
        this.Available = bl;
    }
}

