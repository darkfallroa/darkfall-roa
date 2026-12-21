// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nhz
implements Comparable {
    public Object bszv = null;
    public Object bszw = null;

    public nhz() {
    }

    public nhz(Object object, Object object2) {
        this.bszv = object;
        this.bszw = object2;
    }

    public nhz(nhz nhz2) {
        this.bszv = nhz2.bszv;
        this.bszw = nhz2.bszw;
    }

    public int aac(nhz nhz2) {
        if (this.equals(nhz2)) {
            return 0;
        }
        return this.hashCode() - nhz2.hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        nhz nhz2 = (nhz)object;
        if (this.bszv == null ? nhz2.bszv != null : !this.bszv.equals(nhz2.bszv)) {
            return false;
        }
        return !(this.bszw == null ? nhz2.bszw != null : !this.bszw.equals(nhz2.bszw));
    }

    public Object getFirst() {
        return this.bszv;
    }

    public Object shb() {
        return this.bszw;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.bszv == null ? 0 : this.bszv.hashCode());
        n2 = 31 * n2 + (this.bszw == null ? 0 : this.bszw.hashCode());
        return n2;
    }

    public void abu(Object object) {
        this.bszv = object;
    }

    public void abv(Object object) {
        this.bszw = object;
    }

    public String toString() {
        return "First: " + this.bszv.toString() + " Second: " + this.bszw.toString();
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aac((nhz)object);
    }
}

