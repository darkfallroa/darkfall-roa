// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class knn {
    private int lh = 0;
    private sd[] jAR = null;

    public final int wc() {
        return this.lh;
    }

    public final void dK(int n2) {
        this.lh = n2;
    }

    public final sd[] bQl() {
        return this.jAR;
    }

    public final void a(sd[] sdArray) {
        this.jAR = sdArray;
    }

    public boolean equals(Object object) {
        assert (this.jAR != null);
        if (object instanceof knn) {
            knn knn2 = (knn)object;
            if (this.lh != knn2.wc()) {
                return false;
            }
            if (this.jAR.length != knn2.bQl().length) {
                return false;
            }
            SFGUID sFGUID = this.jAR[0].nc().GUID;
            SFGUID sFGUID2 = knn2.bQl()[0].nc().GUID;
            assert (sFGUID != null);
            assert (sFGUID2 != null);
            return sFGUID.equals(sFGUID2);
        }
        assert (false);
        return false;
    }

    public void reset() {
        this.lh = 0;
        this.jAR = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": SubsetID=");
        stringBuilder.append(this.lh);
        stringBuilder.append(" MaterialShaderCount=");
        if (this.jAR == null) {
            stringBuilder.append("0");
        } else {
            stringBuilder.append(this.jAR.length);
        }
        return stringBuilder.toString();
    }

    public final boolean f(sd sd2) {
        if (this.jAR == null) {
            return false;
        }
        if (sd2 == null) {
            return false;
        }
        int n2 = this.jAR.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.jAR[i2].aQ() != sd2.aQ()) continue;
            sd sd3 = this.jAR[i2];
            this.jAR[i2] = sd2;
            return true;
        }
        return false;
    }

    public final jno nc() {
        assert (this.jAR != null);
        assert (this.jAR.length > 0);
        jno jno2 = this.jAR[0].nc();
        assert (jno2 != null);
        return jno2;
    }

    public final sd Fh(int n2) {
        assert (this.jAR != null);
        if (n2 < 0) {
            return null;
        }
        int n3 = this.jAR.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.jAR[i2].aQ() != n2) continue;
            return this.jAR[i2];
        }
        return null;
    }

    public final String HE(int n2) {
        assert (this.jAR != null);
        assert (n2 >= 0);
        if (this.jAR[0].na().Vj()) {
            return this.jAR[0].na().kG();
        }
        int n3 = this.jAR.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.jAR[i2].aQ() != n2) continue;
            return this.jAR[i2].na().kG();
        }
        return null;
    }
}

