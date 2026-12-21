// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class epn
extends jnc
implements hbm {
    int bu = -1;
    private boolean fvd = false;

    epn() {
        super(13827);
    }

    public boolean aFL() {
        return this.fvd;
    }

    public void hs(boolean bl2) {
        this.fvd = bl2;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }
}

