// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kor
implements ndk {
    static final /* synthetic */ boolean azls;
    final /* synthetic */ koq azlt;

    kor(koq koq2) {
        this.azlt = koq2;
    }

    @Override
    public final void observeEvent() {
        if (!azls && !this.azlt.Initialized) {
            throw new AssertionError();
        }
        if (this.azlt.azlb != null) {
            this.azlt.azli = new kuw(this.azlt.azkz.azmp);
            this.azlt.azlj = new kuw(this.azlt.azkz.azmq);
            this.azlt.azlh = this.azlt.axfv.aaa(this.azlt.azlb, null, new kuw[]{this.azlt.azli, this.azlt.azlj}, null, this.azlt.azli, this.azlt.azlj, this.azlt.azlq);
        } else {
            this.azlt.pku();
        }
    }

    static {
        azls = !koq.class.desiredAssertionStatus();
    }
}

