// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nlz
extends nlg {
    private final Enum bubi;

    protected nlz() {
        this.bubi = null;
    }

    public nlz(Enum enum_) {
        assert (enum_ != null);
        this.bubi = enum_;
    }

    @Override
    public String fjh() {
        return this.bubi.name();
    }

    public boolean aaa(nlz nlz2) {
        return this.bubi.equals(nlz2.bubi);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nlz) {
            return this.aaa((nlz)object);
        }
        return super.equals(object);
    }

    public final int aab(nlz nlz2) {
        return this.bubi.compareTo(nlz2.bubi);
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nlz) {
            nlz nlz2 = this.aan(nlg2);
            if (this.bubi.getClass() == nlz2.bubi.getClass()) {
                return this.aab(nlz2);
            }
        }
        return this.fjh().compareTo(nlg2.fjh());
    }

    private nlz aan(nlg nlg2) {
        return (nlz)nlg2;
    }
}

