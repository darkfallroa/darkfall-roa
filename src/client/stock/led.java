// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class led
implements ndk {
    final /* synthetic */ lec bbpq;

    led(lec lec2) {
        this.bbpq = lec2;
    }

    @Override
    public final void observeEvent() {
        this.bbpq.imx();
    }
}

