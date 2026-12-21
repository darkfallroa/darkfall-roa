// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kbo
implements ndk {
    final /* synthetic */ kbn axjw;

    kbo(kbn kbn2) {
        this.axjw = kbn2;
    }

    @Override
    public final void observeEvent() {
        if (!this.axjw.amkw) {
            return;
        }
        double d = this.axjw.axjo.ryk();
        float f = this.axjw.axjt > this.axjw.axju ? this.axjw.axjq : this.axjw.axjr;
        float f2 = (float)((double)f * d);
        this.axjw.ato(f2);
    }
}

