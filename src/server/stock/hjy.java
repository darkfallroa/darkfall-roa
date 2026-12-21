// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

class hjy
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ mas imU;

    hjy(mas mas2) {
        this.imU = mas2;
    }

    @Override
    public final void w() {
        if (!s && !mas.a(this.imU)) {
            throw new AssertionError();
        }
        SFPoint sFPoint = mas.b(this.imU).oc();
        int n2 = sFPoint.X - mas.c(this.imU);
        int n3 = sFPoint.Y - mas.d(this.imU);
        mas.a(this.imU, sFPoint.X);
        mas.b(this.imU, sFPoint.Y);
        mas.a(this.imU, n2, n3);
    }

    static {
        s = !mas.class.desiredAssertionStatus();
    }
}

