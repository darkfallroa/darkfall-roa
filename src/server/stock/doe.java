// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class doe
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ aut duX;

    doe(aut aut2) {
        this.duX = aut2;
    }

    @Override
    public final void w() {
        aur aur2 = (aur)aut.b(this.duX).getSelectedItem();
        if (aur2 != null) {
            int n2 = (int)aut.e(this.duX).lT().bpd();
            if (n2 < 1) {
                if (!s) {
                    throw new AssertionError((Object)("Invalid value: " + n2));
                }
                n2 = 1;
            }
            this.duX.cN().aHJ.a(aut.d(this.duX), aur2, --n2);
        }
    }

    static {
        s = !aut.class.desiredAssertionStatus();
    }
}

