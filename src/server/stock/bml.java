// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bml
extends flv {
    private bml() {
    }

    public final void iw(int n2) {
        for (fyy fyy2 : this.aQP()) {
            if (hip.icW) {
                try {
                    fyy2.uU(n2);
                }
                catch (Throwable throwable) {
                    iya.Out.a(throwable);
                }
                continue;
            }
            fyy2.uU(n2);
        }
    }

    /* synthetic */ bml(kfb kfb2) {
        this();
    }
}

