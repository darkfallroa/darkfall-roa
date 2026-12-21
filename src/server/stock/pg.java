// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class pg
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ dxc Kw;

    pg(dxc dxc2) {
        this.Kw = dxc2;
    }

    public void a(kfg kfg2) {
        if (!s && !kax.bz(kfg2)) {
            throw new AssertionError();
        }
        this.Kw.deactivate();
    }

    static {
        s = !dxc.class.desiredAssertionStatus();
    }
}

