// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gms
implements Comparable {
    public Object fGI = null;
    public Object fGJ = null;

    public gms() {
    }

    public gms(Object object, Object object2) {
        this.fGI = object;
        this.fGJ = object2;
    }

    public gms(gms gms2) {
        this.fGI = gms2.fGI;
        this.fGJ = gms2.fGJ;
    }

    public int c(gms gms2) {
        if (this.equals(gms2)) {
            return 0;
        }
        return this.hashCode() - gms2.hashCode();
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
        gms gms2 = (gms)object;
        if (this.fGI == null ? gms2.fGI != null : !this.fGI.equals(gms2.fGI)) {
            return false;
        }
        return !(this.fGJ == null ? gms2.fGJ != null : !this.fGJ.equals(gms2.fGJ));
    }

    public Object getFirst() {
        return this.fGI;
    }

    public Object bfS() {
        return this.fGJ;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.fGI == null ? 0 : this.fGI.hashCode());
        n3 = 31 * n3 + (this.fGJ == null ? 0 : this.fGJ.hashCode());
        return n3;
    }

    public void af(Object object) {
        this.fGI = object;
    }

    public void ag(Object object) {
        this.fGJ = object;
    }

    public String toString() {
        return "First: " + this.fGI.toString() + " Second: " + this.fGJ.toString();
    }
}

