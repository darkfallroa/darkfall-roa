// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sim
implements ndk {
    final /* synthetic */ jti cvyl;

    sim(jti jti2) {
        this.cvyl = jti2;
    }

    @Override
    public final void observeEvent() {
        this.cvyl.tick();
    }
}

