// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jmw
implements ndf {
    static final /* synthetic */ boolean auyd;
    final /* synthetic */ jmv auye;

    jmw(jmv jmv2) {
        this.auye = jmv2;
    }

    public void aaa(fqh fqh2) {
        if (!auyd && this.auye.ahyg != null) {
            throw new AssertionError();
        }
        this.auye.ahyg = fqh2.ahyg;
        this.auye.auxz.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fqh)object);
    }

    static {
        auyd = !jmv.class.desiredAssertionStatus();
    }
}

