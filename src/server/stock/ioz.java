// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ioz
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kla jaV;

    ioz(kla kla2) {
        this.jaV = kla2;
    }

    public void a(byr byr2) {
        switch (byr2.ZB()) {
            case NotBound: {
                this.jaV.m(eab.eYp);
                break;
            }
            case Ok: {
                break;
            }
            case UnparsableBinding: {
                this.jaV.m(eab.eYr);
                break;
            }
            case ExpectedLinearBinding: {
                this.jaV.m(eab.eYr);
                break;
            }
            case ExpectedSwitchBinding: {
                this.jaV.m(eab.eYr);
                break;
            }
            default: {
                if (!s) {
                    throw new AssertionError((Object)byr2.ZB());
                }
                break;
            }
        }
    }

    static {
        s = !kla.class.desiredAssertionStatus();
    }
}

