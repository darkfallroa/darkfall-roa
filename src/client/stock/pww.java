// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class pww
implements ndk {
    static final /* synthetic */ boolean cbrs;
    final /* synthetic */ pwu cbrt;

    pww(pwu pwu2) {
        this.cbrt = pwu2;
    }

    @Override
    public final void observeEvent() {
        if (!cbrs && !this.cbrt.Initialized) {
            throw new AssertionError();
        }
        aaq aaq2 = this.cbrt.aen.aaj();
        if (aaq2.add == 240) {
            this.cbrt.ace(1, aaq2.adc);
        } else if (aaq2.add == 242) {
            this.cbrt.ace(2, aaq2.adc);
        } else if (aaq2.add == 308 && aaq2.adc) {
            this.cbrt.cbrk = 120;
            this.cbrt.ufv();
        } else if (aaq2.add == 309 && aaq2.adc) {
            this.cbrt.cbrk = -120;
            this.cbrt.ufv();
        } else {
            int n = aaq2.adc ? 1 : 4;
            int n2 = 0;
            if (aaq2.ade) {
                n2 |= 4;
            }
            if (aaq2.adf) {
                n2 |= 2;
            }
            if (aaq2.adg) {
                n2 |= 1;
            }
            pwy pwy2 = new pwy(n, aaq2.add, n2, 0);
            this.cbrt.aab(pwy2);
        }
    }

    static {
        cbrs = !pwu.class.desiredAssertionStatus();
    }
}

