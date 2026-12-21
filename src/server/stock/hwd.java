// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hwd
extends gnm
implements hbm {
    private int bu = -1;
    public SFGUID bT;
    public jft iCK;

    hwd() {
        super(27138);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final SFGUID aj() {
        return this.bT;
    }

    public final void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public final jft byp() {
        return this.iCK;
    }

    public final void d(jft jft2) {
        this.iCK = jft2;
    }
}

