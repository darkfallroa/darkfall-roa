// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jmr
implements ndf {
    static final /* synthetic */ boolean auxe;
    final /* synthetic */ jmq auxf;

    jmr(jmq jmq2) {
        this.auxf = jmq2;
    }

    public void aaa(fez fez2) {
        if (!auxe && !this.auxf.Initialized) {
            throw new AssertionError();
        }
        this.auxf.auxc = fez2.ahcq;
        this.auxf.auxa.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fez)object);
    }

    static {
        auxe = !jmq.class.desiredAssertionStatus();
    }
}

