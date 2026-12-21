// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class nlg
implements Comparable {
    protected nlg() {
    }

    public final int aak(nlg nlg2) {
        return this.aam(nlg2);
    }

    public abstract String fjh();

    public final String toString() {
        return super.toString() + ": '" + this.fjh() + "'";
    }

    public boolean aal(nlg nlg2) {
        return this.fjh().equals(nlg2.fjh());
    }

    public boolean equals(Object object) {
        if (object instanceof nlg) {
            return this.aal((nlg)object);
        }
        assert (false);
        return super.equals(object);
    }

    protected int aam(nlg nlg2) {
        return this.fjh().compareTo(nlg2.fjh());
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aak((nlg)object);
    }
}

