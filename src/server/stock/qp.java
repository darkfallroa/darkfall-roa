// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qp {
    public float Lz;
    public imr LA;
    public int LB;

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + Float.floatToIntBits(this.Lz);
        n3 = 31 * n3 + (this.LA == null ? 0 : this.LA.hashCode());
        return n3;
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
        qp qp2 = (qp)object;
        if (Float.floatToIntBits(this.Lz) != Float.floatToIntBits(qp2.Lz)) {
            return false;
        }
        return !(this.LA == null ? qp2.LA != null : !this.LA.equals(qp2.LA));
    }
}

