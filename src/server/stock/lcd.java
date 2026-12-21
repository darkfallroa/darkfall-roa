// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lcd
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ece kUz;

    lcd(ece ece2) {
        this.kUz = ece2;
    }

    @Override
    public final void w() {
        if (!s && !ece.a(this.kUz)) {
            throw new AssertionError();
        }
        boolean bl2 = ece.b(this.kUz).eD();
        bl2 = !bl2;
        this.kUz.cN().aHH.y(bl2);
    }

    static {
        s = !ece.class.desiredAssertionStatus();
    }
}

