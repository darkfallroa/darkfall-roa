// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ajo {
    private final int ID;

    private ajo() {
        this.ID = 0;
    }

    public ajo(int n2) {
        this.ID = n2;
    }

    public int intValue() {
        return this.ID;
    }

    public boolean equals(Object object) {
        if (object instanceof ajo) {
            ajo ajo2 = (ajo)object;
            return this.ID == ajo2.intValue();
        }
        assert (false);
        return false;
    }

    public String toString() {
        return "[" + this.ID + "]";
    }
}

