// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihi
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    ihi(amh amh2) {
        this.fzL = amh2;
    }

    @Override
    public final void w() {
        if (!s && !amh.d(this.fzL)) {
            throw new AssertionError();
        }
        if (amh.e(this.fzL) == null) {
            return;
        }
        int n2 = cze.ams().getFileTime("xml-files/client/gui/gui_config.xml");
        if (n2 <= amh.f(this.fzL)) {
            return;
        }
        amh.a(this.fzL, true);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

