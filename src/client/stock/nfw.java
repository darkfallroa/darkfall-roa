// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nfw {
    public Object bszv = null;
    public Object bszw = null;
    public Object bszx = null;
    public Object bszy = null;

    public nfw() {
    }

    public nfw(Object object, Object object2, Object object3, Object object4) {
        this.bszv = object;
        this.bszw = object2;
        this.bszx = object3;
        this.bszy = object4;
    }

    public nfw(nfw nfw2) {
        this.bszv = nfw2.bszv;
        this.bszw = nfw2.bszw;
        this.bszx = nfw2.bszx;
        this.bszy = nfw2.bszy;
    }

    public boolean equals(Object object) {
        if (!(object instanceof nfw)) {
            return false;
        }
        nfw nfw2 = (nfw)object;
        if (this.bszv != null ? !this.bszv.equals(nfw2.bszv) : nfw2.bszv != null) {
            return false;
        }
        if (this.bszw != null ? !this.bszw.equals(nfw2.bszw) : nfw2.bszw != null) {
            return false;
        }
        if (this.bszx != null ? !this.bszx.equals(nfw2.bszx) : nfw2.bszx != null) {
            return false;
        }
        return !(this.bszy != null ? !this.bszy.equals(nfw2.bszy) : nfw2.bszy != null);
    }

    public String toString() {
        return "First: " + this.bszv.toString() + " Second: " + this.bszw.toString() + " Third: " + this.bszx.toString() + " Fourth: " + this.bszy.toString();
    }
}

