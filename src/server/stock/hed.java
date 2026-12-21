// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hed
implements jwz {
    final /* synthetic */ gus hVx;

    hed(gus gus2) {
        this.hVx = gus2;
    }

    @Override
    public final gve bpc() {
        return gus.a((gus)this.hVx).fxt.aLZ();
    }

    @Override
    public final double bpd() {
        return gus.b(this.hVx);
    }

    @Override
    public final double bpe() {
        return gus.c(this.hVx);
    }

    @Override
    public final double bpf() {
        return gus.d(this.hVx);
    }

    @Override
    public final boolean aO(double d2) {
        if (d2 < gus.c(this.hVx)) {
            d2 = gus.c(this.hVx);
        }
        if (d2 > gus.d(this.hVx)) {
            d2 = gus.d(this.hVx);
        }
        if (d2 == gus.b(this.hVx)) {
            return false;
        }
        gus.a(this.hVx, d2);
        gus.e(this.hVx);
        return true;
    }

    @Override
    public boolean aMd() {
        return gus.a((gus)this.hVx).fxt.aMd();
    }
}

