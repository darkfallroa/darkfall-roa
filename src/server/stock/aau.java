// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class aau
implements apl {
    static final /* synthetic */ boolean s;
    final /* synthetic */ clb acz;

    aau(clb clb2) {
        this.acz = clb2;
    }

    @Override
    public void a(boolean bl2, Class clazz, aps aps2) {
        this.c(bl2, clazz, aps2);
    }

    @Override
    public void b(boolean bl2, Class clazz, aps aps2) {
        this.c(bl2, clazz, aps2);
    }

    @Override
    public int rl() {
        return this.acz.dIG.size();
    }

    private void c(boolean bl2, Class clazz, aps aps2) {
        if (!s && !(!bl2 ? this.acz.dIG.get(clazz) == aps2 : !clb.a(this.acz, clazz))) {
            throw new AssertionError();
        }
        if (bl2) {
            this.acz.dIG.put(clazz, aps2);
        } else {
            this.acz.dIG.remove(clazz);
        }
    }

    static {
        s = !clb.class.desiredAssertionStatus();
    }
}

