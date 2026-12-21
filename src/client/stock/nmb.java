// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nmb
extends nlg {
    private final int bubk;

    protected nmb() {
        this.bubk = -1;
    }

    public nmb(int n) {
        this.bubk = n;
    }

    @Override
    public String fjh() {
        return "[Handle=" + Integer.toString(this.bubk) + "]";
    }

    public boolean aaa(nmb nmb2) {
        return this.bubk == nmb2.bubk;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nmb) {
            return this.aaa((nmb)object);
        }
        assert (false);
        return super.equals(object);
    }
}

