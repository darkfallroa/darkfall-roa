// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fje
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eaf geH;

    fje(eaf eaf2) {
        this.geH = eaf2;
    }

    public void a(bqw bqw2) {
        if (!s && !eaf.a(this.geH)) {
            throw new AssertionError();
        }
        if (bqw2.bmf == null) {
            return;
        }
        switch (bqw2.bmf.lid) {
            default: {
                break;
            }
            case 3: {
                eaf.b(this.geH, false);
                eaf.a(this.geH, bqw2.bmf);
                eaf.b(this.geH, true);
                break;
            }
            case 1: {
                eaf.a(this.geH, bqw2.bmf);
                eaf.b(this.geH, true);
                break;
            }
            case 2: 
            case 4: {
                eaf.b(this.geH, false);
            }
        }
    }

    static {
        s = !eaf.class.desiredAssertionStatus();
    }
}

