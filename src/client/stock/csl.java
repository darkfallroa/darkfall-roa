// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
abstract class csl {
    public aga rbw = null;
    public boolean Active = true;
    public int dcd = 0;
    static final /* synthetic */ boolean rbx;

    public csl(csk csk2) {
    }

    public final boolean gzr() {
        if (!rbx && this.rbw == null) {
            throw new AssertionError();
        }
        if (!rbx && this.rbw.aor() == null) {
            throw new AssertionError();
        }
        return this.rbw.aom() == this.rbw.aov();
    }

    public final boolean gzs() {
        return this.rbw.getType() == 352;
    }

    public void aaa(boolean bl, String string) {
        this.dcd = bl ? ++this.dcd : --this.dcd;
        boolean bl2 = this.Active = this.dcd >= 0;
        if (this.dcd > 0 && !rbx) {
            throw new AssertionError();
        }
    }

    static {
        rbx = !csk.class.desiredAssertionStatus();
    }
}

