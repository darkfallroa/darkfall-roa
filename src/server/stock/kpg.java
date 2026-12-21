// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kpg
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ asp knH;

    kpg(asp asp2) {
        this.knH = asp2;
    }

    public final void a(gbv gbv2) {
        if (gbv2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        int n2 = gbv2.baB();
        if ((n2 & 0x40) != 0) {
            asp.a(this.knH, gbv2.baE());
        }
        if ((n2 & 1) != 0) {
            asp.b(this.knH, gbv2.bax());
        }
        if ((n2 & 2) != 0) {
            asp.c(this.knH, gbv2.bay());
        }
        if ((n2 & 8) != 0) {
            asp.d(this.knH, gbv2.baz());
        }
        if ((n2 & 0x20) != 0) {
            asp.e(this.knH, gbv2.baD());
        }
        if ((n2 & 0x10) != 0) {
            asp.f(this.knH, gbv2.baA());
        }
        if ((n2 & 4) != 0) {
            asp.g(this.knH, gbv2.baC());
        }
    }

    static {
        s = !asp.class.desiredAssertionStatus();
    }
}

