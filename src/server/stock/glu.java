// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class glu {
    private aer[] OC = null;

    public glu() {
        this.OC = new aer[0];
    }

    public glu(aer[] aerArray) {
        assert (aerArray != null);
        this.OC = aerArray;
    }

    public final aer[] bfD() {
        return this.OC;
    }

    public final void d(aer aer2) {
        if (aer2 == null) {
            return;
        }
        if (this.c(aer2)) {
            return;
        }
        aer[] aerArray = new aer[this.OC.length + 1];
        System.arraycopy(this.OC, 0, aerArray, 0, this.OC.length);
        aerArray[aerArray.length - 1] = aer2;
        this.OC = aerArray;
    }

    public final boolean c(aer aer2) {
        assert (this.OC != null);
        int n2 = this.OC.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.OC[i2].equals(aer2)) continue;
            return true;
        }
        return false;
    }

    public final boolean a(glu glu2) {
        assert (this.OC != null);
        assert (glu2 != null);
        assert (glu2.bfD() != null);
        if (this.OC.length == 0) {
            return true;
        }
        int n2 = glu2.bfD().length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.c(glu2.bfD()[i2])) continue;
            return true;
        }
        return false;
    }

    public final String toString() {
        assert (this.OC != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        int n2 = this.OC.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.OC[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

