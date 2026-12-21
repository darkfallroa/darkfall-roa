// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ska
implements ndk {
    final /* synthetic */ String cwkx;
    final /* synthetic */ sjs cwky;

    ska(sjs sjs2, String string) {
        this.cwky = sjs2;
        this.cwkx = string;
    }

    @Override
    public void observeEvent() {
        if (!sjs.cwjc.remove(this.cwkx)) {
            sjs.cwjc.add(this.cwkx);
        }
        this.cwky.pjb();
    }
}

