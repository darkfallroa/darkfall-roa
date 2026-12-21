// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;

class bhj
implements hcz {
    final /* synthetic */ gze csp;

    bhj(gze gze2) {
        this.csp = gze2;
    }

    @Override
    public final void w() {
        Iterator iterator = gze.c(this.csp).a((gq)null).iterator();
        while (iterator.hasNext()) {
            bet bet2 = (bet)iterator.next();
            if (!(bet2 instanceof fbs) || gze.c(this.csp).e(bet2) != null) continue;
            iterator.remove();
        }
        gze.a(this.csp, gze.c(this.csp));
        gze.d(this.csp);
    }
}

