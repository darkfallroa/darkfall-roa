// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ijs
implements ndf {
    static final /* synthetic */ boolean aqoc;
    final /* synthetic */ ijo aqod;

    ijs(ijo ijo2) {
        this.aqod = ijo2;
    }

    public void aaa(gpt gpt2) {
        switch (gpt2.ago) {
            case 1: {
                this.aqod.aqnu = gpt2.qmt;
                this.aqod.lws();
                this.aqod.nbc();
                break;
            }
            case 2: {
                this.aqod.cyw(4);
                return;
            }
            default: {
                if (!aqoc) {
                    throw new AssertionError();
                }
                return;
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((gpt)object);
    }

    static {
        aqoc = !ijo.class.desiredAssertionStatus();
    }
}

