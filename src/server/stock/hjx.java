// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hjx
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ mas imU;

    hjx(mas mas2) {
        this.imU = mas2;
    }

    @Override
    public final void w() {
        if (!s && !mas.a(this.imU)) {
            throw new AssertionError();
        }
        abb abb2 = mas.b(this.imU).od();
        if (abb2.lb == 240) {
            mas.a(this.imU, 1, abb2.acR);
        } else if (abb2.lb == 242) {
            mas.a(this.imU, 2, abb2.acR);
        } else if (abb2.lb == 308 && abb2.acR) {
            mas.c(this.imU, 120);
            mas.e(this.imU);
        } else if (abb2.lb == 309 && abb2.acR) {
            mas.c(this.imU, -120);
            mas.e(this.imU);
        } else {
            int n2 = abb2.acR ? 1 : 4;
            int n3 = 0;
            if (abb2.acS) {
                n3 |= 4;
            }
            if (abb2.acT) {
                n3 |= 2;
            }
            if (abb2.acU) {
                n3 |= 1;
            }
            ffh ffh2 = new ffh(n2, abb2.lb, n3, 0);
            mas.a(this.imU, ffh2);
        }
    }

    static {
        s = !mas.class.desiredAssertionStatus();
    }
}

