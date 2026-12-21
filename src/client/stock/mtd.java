// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mtd
extends mtm {
    private boolean jcl;
    private SFGUID eer;
    private int ObjectType;

    public mtd() {
        this.bmzb = 521;
    }

    public final boolean rpf() {
        return this.jcl;
    }

    public final void bnz(boolean bl) {
        this.jcl = bl;
    }

    public final SFGUID rpg() {
        return this.eer;
    }

    public final void bmo(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public final int rph() {
        return this.ObjectType;
    }

    public final void dur(int n) {
        this.ObjectType = n;
    }
}

