// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class ddz
implements Comparable {
    public static final float uan = 10.0f;
    public int ResourceType = 0;
    public int gjm = 0;
    public float uao = 0.0f;
    public int[] cona = null;

    public final String ifu() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public int compareTo(Object object) {
        if (object instanceof ddz) {
            ddz ddz2 = (ddz)object;
            if (this.ResourceType < ddz2.ResourceType) {
                return -1;
            }
            if (this.ResourceType == ddz2.ResourceType) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    public int xfi() {
        return 1 + (this.cona == null ? 0 : this.cona.length);
    }

    public int fdd(int n) {
        if (n == 0) {
            return this.ResourceType;
        }
        if (this.cona == null || n < 0 || n > this.cona.length) {
            return 0;
        }
        return this.cona[n - 1];
    }

    public ddz ifv() {
        ddz ddz2 = new ddz();
        ddz2.ResourceType = this.ResourceType;
        ddz2.gjm = this.gjm;
        ddz2.uao = this.uao;
        if (this.cona != null) {
            ddz2.cona = new int[this.cona.length];
            System.arraycopy(this.cona, 0, ddz2.cona, 0, this.cona.length);
        }
        return ddz2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFIngredient: ResourceName='");
        stringBuilder.append(this.ifu());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        stringBuilder.append(" FractionLoss=");
        stringBuilder.append(this.uao);
        return stringBuilder.toString();
    }
}

