// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nly
extends nlg {
    public static final nly bube = new nly("");
    public static final nly bubf = new nly(" ");
    private final String bubg;

    protected nly() {
        this.bubg = "";
    }

    public nly(String string) {
        assert (string != null);
        this.bubg = string;
    }

    @Override
    public String fjh() {
        return this.bubg;
    }

    public boolean aaa(nly nly2) {
        return nle.aaj(this.bubg, nly2.bubg);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nly) {
            return this.aaa((nly)object);
        }
        return super.equals(object);
    }

    public final int aab(nly nly2) {
        return this.bubg.compareTo(nly2.bubg);
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nly) {
            return this.aab((nly)nlg2);
        }
        return this.fjh().compareTo(nlg2.fjh());
    }
}

