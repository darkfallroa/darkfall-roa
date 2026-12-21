// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;

class rc
implements aps {
    final /* synthetic */ jls LI;

    rc(jls jls2) {
        this.LI = jls2;
    }

    public void a(kqz kqz2) {
        if (kqz2 instanceof fef) {
            this.LI.b((fef)kqz2);
        } else if (kqz2 instanceof hbx) {
            jls.a(this.LI, (hbx)kqz2, Collections.unmodifiableSet(jls.a(this.LI)));
        }
    }
}

