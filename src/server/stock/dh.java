// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dh
extends amq
implements hbm {
    private int bu = -1;
    public SFGUID fo;
    public frf fp;

    dh() {
        super(25346);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final SFGUID bS() {
        return this.fo;
    }

    public final void k(SFGUID sFGUID) {
        this.fo = sFGUID;
    }

    public final frf bT() {
        return this.fp;
    }

    public final void a(frf frf2) {
        this.fp = frf2;
    }
}

