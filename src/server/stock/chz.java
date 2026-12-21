// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class chz {
    public static final chz dFy = new chz();
    public final chz dFz;

    private chz() {
        this.dFz = null;
    }

    public chz(chz chz2) {
        this.dFz = chz2;
    }

    public final iya aeg() {
        iya iya2 = this.Ro();
        assert (iya2.bLE() == this);
        return iya2;
    }

    public final chz aeh() {
        assert (this.dFz != null || this == dFy);
        return this.dFz;
    }

    public final boolean a(chz chz2) {
        do {
            if (!chz2.b(this)) continue;
            return true;
        } while ((chz2 = chz2.aeh()) != null);
        return false;
    }

    public final String getName() {
        return this.BT();
    }

    public final chz aei() {
        return this.aA();
    }

    public boolean equals(Object object) {
        if (object instanceof chz) {
            return this.b((chz)object);
        }
        assert (false);
        return false;
    }

    public final boolean b(chz chz2) {
        if (this == chz2) {
            return true;
        }
        return this.aei() == chz2.aei();
    }

    public final boolean e(iya iya2) {
        if (!this.b(iya2.bLE())) {
            return false;
        }
        iya iya3 = this.Ro();
        iya3.i(iya2);
        return iya3.j(iya2);
    }

    protected iya Ro() {
        assert (false);
        return null;
    }

    protected String BT() {
        return "Document";
    }

    protected chz aA() {
        return this;
    }
}

