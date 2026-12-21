// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kjz
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gto cDo;

    kjz(gto gto2) {
        this.cDo = gto2;
    }

    @Override
    public final void w() {
        if (!s && !gto.b(this.cDo)) {
            throw new AssertionError();
        }
        aur aur2 = (aur)this.cDo.getSelectedItem();
        if (aur2 == null) {
            return;
        }
        if (this.cDo.aJI.J(aur2)) {
            this.cDo.r(aur2);
        }
    }

    static {
        s = !gto.class.desiredAssertionStatus();
    }
}

