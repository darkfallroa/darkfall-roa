// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.crafting.SFFilterRule$AttributeConfigTypes;

public abstract class lqh {
    public int[] lqY = null;
    public SFFilterRule$AttributeConfigTypes lqZ = null;
    public fua[] lra = null;

    public final boolean kP(int n2) {
        assert (n2 != 0);
        assert (this.lra != null);
        int n3 = this.lra.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!this.lra[i2].kP(n2)) continue;
            return true;
        }
        return false;
    }

    public final boolean LE(int n2) {
        assert (n2 != 0);
        if (this.lqY != null) {
            int n3 = this.lqY.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (this.lqY[i2] != n2) continue;
                return true;
            }
        }
        return false;
    }

    public final boolean cpg() {
        assert (this.lra != null);
        int n2 = 0;
        int n3 = this.lra.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!this.lra[i2].gUk) continue;
            ++n2;
        }
        return n2 > 0;
    }

    public final boolean cph() {
        assert (this.lra != null);
        int n2 = this.lra.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.lra[i2] instanceof cky)) continue;
            return true;
        }
        return false;
    }

    public final String io(int n2) {
        return hsj.bvJ().getName(n2);
    }

    public final int cpi() {
        assert (this.lra != null);
        int n2 = 0;
        int n3 = this.lra.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!(this.lra[i2] instanceof cbu)) continue;
            ++n2;
        }
        return n2;
    }

    public String toString() {
        int n2;
        int n3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExceptionResources=[");
        if (this.lqY != null) {
            n3 = this.lqY.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (n2 > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append("'");
                stringBuilder.append(hsj.bvJ().getName(this.lqY[n2]));
                stringBuilder.append("'");
            }
        }
        stringBuilder.append("] Properties=[");
        if (this.lra != null) {
            n3 = this.lra.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (n2 > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append("'");
                stringBuilder.append(this.lra[n2].getPropertyName());
                stringBuilder.append("'");
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

