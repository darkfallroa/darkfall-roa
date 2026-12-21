// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cfs
extends bxz {
    private boolean dCq = false;

    public boolean adh() {
        return this.dCq;
    }

    public void es(boolean bl2) {
        this.dCq = bl2;
    }

    @Override
    protected void a(igd igd2) {
        super.a(igd2);
        cfs cfs2 = (cfs)igd2;
        cfs2.es(this.dCq);
    }
}

