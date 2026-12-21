// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iut
implements ndk {
    final /* synthetic */ ius asem;

    iut(ius ius2) {
        this.asem = ius2;
    }

    @Override
    public final void observeEvent() {
        double d = this.asem.asei.skn();
        double d2 = d * (double)this.asem.aseh.aser;
        d2 = Math.sin(d2);
        d2 = Math.abs(d2);
        float f = (float)d2;
        this.asem.atd(f);
    }
}

