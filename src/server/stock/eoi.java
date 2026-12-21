// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class eoi
implements hcz {
    private final eis fhC;

    public eoi(eis eis2) {
        this.fhC = eis2;
        this.aD(true);
    }

    @Override
    public final void w() {
        this.aD(false);
        this.fhC.dispose();
        this.fhC.foc = null;
    }

    public final void aD(boolean bl2) {
        this.fhC.aDq().a(bl2, this);
    }
}

