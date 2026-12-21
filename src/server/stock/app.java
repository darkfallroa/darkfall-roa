// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class app
implements hcz {
    public final eqi dW;
    public final hcz aNW;

    public app(eqi eqi2, hcz hcz2) {
        this.dW = eqi2;
        this.aNW = hcz2;
        this.br(true);
    }

    @Override
    public void w() {
        this.br(false);
        this.aNW.w();
    }

    private void br(boolean bl2) {
        this.dW.aFO().a(bl2, this);
    }
}

