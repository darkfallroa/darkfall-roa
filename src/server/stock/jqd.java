// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
abstract class jqd {
    public bka jNV = null;
    public boolean Active = true;
    public int ipt = 0;
    static final /* synthetic */ boolean s;
    final /* synthetic */ cat iNU;

    public jqd(cat cat2) {
        this.iNU = cat2;
    }

    public final boolean abm() {
        if (!s && this.jNV == null) {
            throw new AssertionError();
        }
        if (!s && this.jNV.abj() == null) {
            throw new AssertionError();
        }
        return this.jNV.OX() == this.jNV.abn();
    }

    public final boolean bTx() {
        return this.jNV.getType() == 352;
    }

    public void nl(boolean bl2) {
        this.ipt = bl2 ? ++this.ipt : --this.ipt;
        this.Active = this.ipt >= 0;
    }

    static {
        s = !cat.class.desiredAssertionStatus();
    }
}

