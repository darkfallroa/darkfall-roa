// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kpa
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ asp knH;

    kpa(asp asp2) {
        this.knH = asp2;
    }

    public final void a(cct cct2) {
        dri dri2 = (dri)asp.a(this.knH).get(cct2.Td());
        if (cct2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && dri2 == null) {
            throw new AssertionError(cct2.Td());
        }
        if (!s && !(dri2 instanceof fsu)) {
            throw new AssertionError();
        }
        int n2 = cct2.Te();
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
                ((fsu)dri2).g(cct2.abN(), cct2.getValue(), cct2.Tf(), cct2.abO());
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

