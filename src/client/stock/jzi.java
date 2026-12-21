// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jzi
implements ndk {
    static final /* synthetic */ boolean axdh;
    final /* synthetic */ jzh axdi;

    jzi(jzh jzh2) {
        this.axdi = jzh2;
    }

    @Override
    public final void observeEvent() {
        if (!axdh && !this.axdi.Initialized) {
            throw new AssertionError();
        }
        this.axdi.otf();
    }

    static {
        axdh = !jzh.class.desiredAssertionStatus();
    }
}

