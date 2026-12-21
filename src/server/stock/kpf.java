// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kpf
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ asp knH;

    kpf(asp asp2) {
        this.knH = asp2;
    }

    public final void a(kqy kqy2) {
        dri dri2 = (dri)asp.a(this.knH).get(kqy2.Td());
        if (kqy2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        dri2.a(kqy2.Go(), kqy2.l(), kqy2.Gn());
    }

    static {
        s = !asp.class.desiredAssertionStatus();
    }
}

