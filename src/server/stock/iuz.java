// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iuz
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ fzj jin;

    iuz(fzj fzj2) {
        this.jin = fzj2;
    }

    @Override
    public final void w() {
        if (!s && fzj.b(this.jin) == null) {
            throw new AssertionError();
        }
        fzj.b(this.jin, false);
        fzj.a(this.jin, null);
    }

    static {
        s = !fzj.class.desiredAssertionStatus();
    }
}

