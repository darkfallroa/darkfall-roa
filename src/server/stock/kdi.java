// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class kdi {
    private final eys pw = new eys();
    public final fxg kkJ;
    private final hcz kkK = new kmu(this);

    public kdi(fxg fxg2) {
        this.kkJ = fxg2;
        this.k(true);
    }

    public final void dispose() {
        this.ah();
    }

    public final void refresh() {
        this.nh();
    }

    public int aEI() {
        return this.kkJ.getSize();
    }

    public final gve bXk() {
        return this.pw;
    }

    public abstract int aEJ();

    public abstract int qL(int var1);

    public abstract int qM(int var1);

    public abstract int qN(int var1);

    protected void ah() {
        this.k(false);
    }

    protected void nh() {
        this.pw.aKM();
    }

    private void k(boolean bl2) {
        this.kkJ.mo().a(bl2, this.kkK);
    }
}

