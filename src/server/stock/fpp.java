// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fpp
extends jac {
    private boolean gmf = false;
    private SFGUID aNd = null;

    fpp() {
        super(17414);
    }

    public SFGUID AY() {
        return this.aNd;
    }

    public void bB(SFGUID sFGUID) {
        this.aNd = sFGUID;
    }

    public boolean aSI() {
        return this.gmf;
    }

    public void iU(boolean bl2) {
        this.gmf = bl2;
    }
}

