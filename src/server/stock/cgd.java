// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class cgd
extends jad {
    protected SFGUID bT = null;
    protected int lh = -1;

    cgd() {
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public int wc() {
        return this.lh;
    }

    public void dK(int n2) {
        this.lh = n2;
    }
}

