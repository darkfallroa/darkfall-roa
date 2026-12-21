// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ryq
implements ndk {
    final /* synthetic */ ifm cthk;

    ryq(ifm ifm2) {
        this.cthk = ifm2;
    }

    @Override
    public final void observeEvent() {
        if (this.cthk.myp().mgd()) {
            this.cthk.apzm.aag(new nkh(4, 100, "gui/main_menu/window_top_bar.dds"));
            this.cthk.apzn.aag(new nkh(4, 100, "gui/main_menu/window_bottom_bar.dds"));
        } else {
            this.cthk.apzm.aag(nkh.btxu);
            this.cthk.apzn.aag(nkh.btxu);
        }
    }
}

