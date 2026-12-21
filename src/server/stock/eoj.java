// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eoj
extends jad {
    private SFGUID bT = null;
    private int lh = 0;

    eoj() {
        this.cd(3072);
    }

    public final SFGUID aj() {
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

