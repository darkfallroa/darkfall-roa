// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iey
implements sdw {
    final /* synthetic */ iem apym;

    iey(iem iem2) {
        this.apym = iem2;
    }

    @Override
    public final void aqu(int n, int n2) {
        if (n < 0 || n >= this.apym.ctdo.length || this.apym.ctdo[n] == n2) {
            return;
        }
        this.apym.ctdo[n] = n2;
        this.apym.myc();
    }
}

