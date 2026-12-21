// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kpb
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ asp knH;

    kpb(asp asp2) {
        this.knH = asp2;
    }

    public final void a(bnj bnj2) {
        dri dri2 = (dri)asp.a(this.knH).get(bnj2.Td());
        if (bnj2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && dri2 == null) {
            throw new AssertionError(bnj2.Td());
        }
        int n2 = bnj2.Te();
        switch (n2) {
            case 2: {
                asp.a(this.knH, true);
                dri2.n(bnj2.l(), n2);
                break;
            }
            case 0: {
                if (!s) {
                    throw new AssertionError();
                }
                break;
            }
            case 1: 
            case 3: {
                dri2.n(bnj2.l(), n2);
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                if (!s) {
                    throw new AssertionError();
                }
                break;
            }
            case 7: {
                if (!s) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    static {
        s = !asp.class.desiredAssertionStatus();
    }
}

