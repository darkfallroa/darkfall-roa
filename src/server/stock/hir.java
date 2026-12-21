// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hir {
    public Object fGI = null;
    public Object fGJ = null;
    public Object fGK = null;

    public hir() {
    }

    public hir(Object object, Object object2, Object object3) {
        this.fGI = object;
        this.fGJ = object2;
        this.fGK = object3;
    }

    public hir(hir hir2) {
        this.fGI = hir2.fGI;
        this.fGJ = hir2.fGJ;
        this.fGK = hir2.fGK;
    }

    public boolean equals(Object object) {
        if (!(object instanceof hir)) {
            return false;
        }
        hir hir2 = (hir)object;
        if (this.fGI != null ? !this.fGI.equals(hir2.fGI) : hir2.fGI != null) {
            return false;
        }
        if (this.fGJ != null ? !this.fGJ.equals(hir2.fGJ) : hir2.fGJ != null) {
            return false;
        }
        return !(this.fGK != null ? !this.fGK.equals(hir2.fGK) : hir2.fGK != null);
    }

    public String toString() {
        return "First: " + this.fGI.toString() + " Second: " + this.fGJ.toString() + " Third: " + this.fGK.toString();
    }

    public Object getFirst() {
        return this.fGI;
    }

    public void af(Object object) {
        this.fGI = object;
    }

    public Object bfS() {
        return this.fGJ;
    }

    public void ag(Object object) {
        this.fGJ = object;
    }

    public Object bqK() {
        return this.fGK;
    }

    public void aj(Object object) {
        this.fGK = object;
    }
}

