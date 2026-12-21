// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class lmi
implements Comparable {
    public final lmm bdjw;
    public final String bdjx;
    public final String bdjy;
    public final nlg bdjz;

    public lmi(lmm lmm2, String string, String string2, nlg nlg2) {
        assert (lmm2 != null);
        assert (string != null);
        assert (nlg2 != null);
        this.bdjw = lmm2;
        this.bdjx = string;
        this.bdjy = string2;
        this.bdjz = nlg2;
    }

    public final nlg qgv() {
        String string = this.bdjx;
        if (this.bdjx.startsWith("a_")) {
            string = this.bdjx.substring(2);
        }
        string = string.replace('_', ' ');
        return new nly(string);
    }

    public final nlg qgw() {
        return this.bdjz;
    }

    public final int aai(lmi lmi2) {
        return this.bdjx.compareTo(lmi2.bdjx);
    }

    public String toString() {
        return null;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aai((lmi)object);
    }
}

