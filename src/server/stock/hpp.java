// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

class hpp
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hsr iuD;

    hpp(hsr hsr2) {
        this.iuD = hsr2;
    }

    @Override
    public final void w() {
        if (!s && !hsr.b(this.iuD)) {
            throw new AssertionError();
        }
        if (hsr.e(this.iuD).isEmpty()) {
            Collection collection = this.iuD.cN().aHM.axh().arS();
            hsr.e(this.iuD).clear();
            for (lqj lqj2 : collection) {
                if (!(lqj2 instanceof clk)) continue;
                hsr.e(this.iuD).add(lqj2);
                hsr.f(this.iuD).add(lqj2.hWb);
            }
            hsr.g(this.iuD);
            hsr.h(this.iuD);
        }
    }

    static {
        s = !hsr.class.desiredAssertionStatus();
    }
}

