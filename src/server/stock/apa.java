// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class apa
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hts aMm;

    apa(hts hts2) {
        this.aMm = hts2;
    }

    public void a(jyl jyl2) {
        switch (jyl2.bta) {
            case 0: {
                hts.a((hts)this.aMm).jre = (float)jyl2.jVH;
                break;
            }
            default: {
                if (!s) {
                    throw new AssertionError(jyl2.bta);
                }
                return;
            }
        }
        hts.b(this.aMm).aKM();
    }

    static {
        s = !hts.class.desiredAssertionStatus();
    }
}

