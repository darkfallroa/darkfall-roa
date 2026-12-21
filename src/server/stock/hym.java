// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hym
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ig iFX;

    hym(ig ig2) {
        this.iFX = ig2;
    }

    public void a(ipa ipa2) {
        if (!s && ig.a(this.iFX) == null) {
            throw new AssertionError();
        }
        ig.a(this.iFX, ipa2.iZa);
        ig.b(this.iFX, ipa2.iYX);
        ig.c(this.iFX, ipa2.iYZ);
        ig.a(this.iFX, ipa2.jaX);
        ig.b(this.iFX, ipa2.jaW);
        ig.b(this.iFX).aKM();
    }

    static {
        s = !ig.class.desiredAssertionStatus();
    }
}

