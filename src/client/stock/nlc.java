// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nlc {
    public Object bszv = null;
    public Object bszw = null;
    public Object bszx = null;

    public nlc() {
    }

    public nlc(Object object, Object object2, Object object3) {
        this.bszv = object;
        this.bszw = object2;
        this.bszx = object3;
    }

    public nlc(nlc nlc2) {
        this.bszv = nlc2.bszv;
        this.bszw = nlc2.bszw;
        this.bszx = nlc2.bszx;
    }

    public boolean equals(Object object) {
        if (!(object instanceof nlc)) {
            return false;
        }
        nlc nlc2 = (nlc)object;
        if (this.bszv != null ? !this.bszv.equals(nlc2.bszv) : nlc2.bszv != null) {
            return false;
        }
        if (this.bszw != null ? !this.bszw.equals(nlc2.bszw) : nlc2.bszw != null) {
            return false;
        }
        return !(this.bszx != null ? !this.bszx.equals(nlc2.bszx) : nlc2.bszx != null);
    }

    public String toString() {
        return "First: " + this.bszv.toString() + " Second: " + this.bszw.toString() + " Third: " + this.bszx.toString();
    }

    public Object getFirst() {
        return this.bszv;
    }

    public void abu(Object object) {
        this.bszv = object;
    }

    public Object shb() {
        return this.bszw;
    }

    public void abv(Object object) {
        this.bszw = object;
    }

    public Object slw() {
        return this.bszx;
    }

    public void ack(Object object) {
        this.bszx = object;
    }
}

