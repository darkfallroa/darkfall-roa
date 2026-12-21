// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class abd
implements esj {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kmy acV;

    abd(kmy kmy2) {
        this.acV = kmy2;
    }

    @Override
    public final void a(boolean bl2, cef cef2, fak fak2) {
        if (!s && cef2 == null) {
            throw new AssertionError();
        }
        if (!s && fak2 == null) {
            throw new AssertionError();
        }
        kmy.a((kmy)this.acV).gN.a(bl2, cef2, fak2);
        kmy.b((kmy)this.acV).kyU.l(ata.a(kmy.b((kmy)this.acV).kyT, kmy.c(this.acV), bl2, cef2));
    }

    @Override
    public final void a(boolean bl2, kdn kdn2, aum aum2) {
        if (!s && kdn2 == null) {
            throw new AssertionError();
        }
        if (!s && aum2 == null) {
            throw new AssertionError();
        }
        kmy.a((kmy)this.acV).gN.a(bl2, kdn2, aum2);
        kmy.b((kmy)this.acV).kyU.l(ata.a(kmy.b((kmy)this.acV).kyT, kmy.c(this.acV), bl2, kdn2));
    }

    static {
        s = !kmy.class.desiredAssertionStatus();
    }
}

