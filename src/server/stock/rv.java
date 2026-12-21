// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rv
extends irl {
    private int Nn = 0;

    public rv(int n2, int n3) {
        super(n2);
        this.Nn = n3;
        assert (this.Nn > 0);
    }

    public int mM() {
        return this.Nn;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof rv) {
            rv rv2 = (rv)object;
            if (super.equals(object) && this.Nn == rv2.mM()) {
                return true;
            }
        }
        return false;
    }

    public String mN() {
        return gsr.xq(this.Nn);
    }

    @Override
    public int hashCode() {
        return this.br() | this.Nn;
    }

    @Override
    public String toString() {
        return "SFPaperDollItemKey: Resource='" + this.getResourceName() + "' NPC='" + this.mN() + "'";
    }
}

