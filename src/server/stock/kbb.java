// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class kbb {
    SFVector3 jYi = null;
    SFVector3 jYj = null;
    static final /* synthetic */ boolean s;
    final /* synthetic */ bhs d;

    public kbb(bhs bhs2, SFVector3 sFVector3, SFVector3 sFVector32) {
        this.d = bhs2;
        this.jYi = sFVector3;
        this.jYj = sFVector32;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (!s && !(object instanceof kbb)) {
            throw new AssertionError((Object)("incorrect type ->" + object.getClass()));
        }
        kbb kbb2 = (kbb)object;
        return this.jYi.equalsEpsilon(kbb2.jYi, bhs.a(this.d)) && this.jYj.equalsEpsilon(kbb2.jYj, bhs.a(this.d)) || this.jYi.equalsEpsilon(kbb2.jYj, bhs.a(this.d)) && this.jYj.equalsEpsilon(kbb2.jYi, bhs.a(this.d));
    }

    public int hashCode() {
        return (int)(this.jYi.x + this.jYj.x);
    }

    static {
        s = !bhs.class.desiredAssertionStatus();
    }
}

