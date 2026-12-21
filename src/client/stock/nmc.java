// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nmc
extends nlg {
    private final String bubm;

    public final String ysb() {
        return this.bubm;
    }

    protected nmc() {
        this.bubm = null;
    }

    public nmc(String string) {
        assert (string != null);
        string.replace("\n", System.getProperty("line.separator"));
        this.bubm = string;
    }

    @Override
    public String fjh() {
        return hhp.akxx.ayf(this.bubm);
    }

    public boolean aaa(nmc nmc2) {
        return this.bubm.equals(nmc2.bubm);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nmc) {
            return this.aaa((nmc)object);
        }
        return super.equals(object);
    }
}

