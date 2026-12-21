// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kox
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ asp knH;

    kox(asp asp2) {
        this.knH = asp2;
    }

    public final void a(ima ima2) {
        dri dri2 = (dri)asp.a(this.knH).get(ima2.Td());
        if (ima2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && dri2 == null) {
            throw new AssertionError(ima2.Td());
        }
        if (!s && !(dri2 instanceof jmb)) {
            throw new AssertionError();
        }
        int n2 = ima2.Te();
        switch (n2) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                if (!s) {
                    throw new AssertionError();
                }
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
                ((jmb)dri2).a(ima2.bFZ(), ima2.bGa(), ima2.bFY(), ima2.getX(), ima2.getY(), ima2.Tf());
                break;
            }
        }
    }

    static {
        s = !asp.class.desiredAssertionStatus();
    }
}

