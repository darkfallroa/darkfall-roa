// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nlh
extends nlg {
    public final boolean buai;

    protected nlh() {
        this.buai = false;
    }

    public nlh(boolean bl) {
        this.buai = bl;
    }

    public boolean aaa(nlh nlh2) {
        if (nlh2 == null) {
            return false;
        }
        return this.buai == nlh2.buai;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nlh) {
            return this.aaa((nlh)object);
        }
        return super.equals(object);
    }

    @Override
    public String fjh() {
        return String.valueOf(this.buai);
    }
}

