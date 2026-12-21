// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qps
implements ndk {
    final /* synthetic */ qpr cgzu;

    qps(qpr qpr2) {
        this.cgzu = qpr2;
    }

    @Override
    public void observeEvent() {
        this.cgzu.tick();
    }
}

