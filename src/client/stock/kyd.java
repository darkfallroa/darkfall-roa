// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kyd
implements ndk {
    final /* synthetic */ kxb bate;

    kyd(kxb kxb2) {
        this.bate = kxb2;
    }

    @Override
    public final void observeEvent() {
        if (!this.bate.Initialized) {
            return;
        }
        this.bate.pqw();
    }
}

