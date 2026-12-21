// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rzf
implements ndk {
    final /* synthetic */ rzd ctlr;

    rzf(rzd rzd2) {
        this.ctlr = rzd2;
    }

    @Override
    public void observeEvent() {
        this.ctlr.tick();
    }
}

