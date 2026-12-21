// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iix
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kns iSZ;

    iix(kns kns2) {
        this.iSZ = kns2;
    }

    @Override
    public final void w() {
        if (!s && kns.d(this.iSZ) == null) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)kns.d(this.iSZ).bTL();
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == kns.cdl()) {
            this.iSZ.Jf();
        }
        kns.a(this.iSZ, null);
    }

    static {
        s = !kns.class.desiredAssertionStatus();
    }
}

