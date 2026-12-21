// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class epe
extends epb {
    private boolean afsr = false;
    private SFGUID jmw = null;

    epe() {
        super(17414);
    }

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public boolean kqo() {
        return this.afsr;
    }

    public void avp(boolean bl) {
        this.afsr = bl;
    }
}

