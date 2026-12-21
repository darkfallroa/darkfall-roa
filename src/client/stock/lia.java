// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lia
implements ndk {
    static final /* synthetic */ boolean bcck;
    final /* synthetic */ lhy bccl;

    lia(lhy lhy2) {
        this.bccl = lhy2;
    }

    @Override
    public final void observeEvent() {
        if (!bcck && !this.bccl.amkw) {
            throw new AssertionError();
        }
        this.bccl.pyd();
    }

    static {
        bcck = !lhy.class.desiredAssertionStatus();
    }
}

