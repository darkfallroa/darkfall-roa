// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fdu
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ip eqA;

    fdu(ip ip2) {
        this.eqA = ip2;
    }

    public void a(gfw gfw2) {
        switch (gfw2.TQ) {
            case 1: {
                ip.a(this.eqA, gfw2.ei);
                ip.c(this.eqA);
                ip.b(this.eqA);
                break;
            }
            case 2: {
                ip.a(this.eqA, 4);
                return;
            }
            default: {
                if (!s) {
                    throw new AssertionError();
                }
                return;
            }
        }
    }

    static {
        s = !ip.class.desiredAssertionStatus();
    }
}

