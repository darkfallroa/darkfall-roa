// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class qbj
implements ndk {
    private final int cdap;
    final /* synthetic */ qbf cdaq;

    qbj(qbf qbf2, int n) {
        this.cdaq = qbf2;
        this.cdap = n;
    }

    @Override
    public void observeEvent() {
        this.cdaq.efz(this.cdap);
    }
}

