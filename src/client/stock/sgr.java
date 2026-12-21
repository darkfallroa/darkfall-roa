// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sgr
implements ndf {
    final /* synthetic */ sgq cvmb;

    sgr(sgq sgq2) {
        this.cvmb = sgq2;
    }

    public void aaa(rsj rsj2) {
        String string;
        String string2 = string = rsj2.cqqw == null ? "" : rsj2.cqqw;
        if (string.equals(this.cvmb.cqqw) && rsj2.cqqv == this.cvmb.cqqv) {
            return;
        }
        this.cvmb.cqqw = string;
        this.cvmb.cqqv = rsj2.cqqv;
        this.cvmb.cvlz.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((rsj)object);
    }
}

