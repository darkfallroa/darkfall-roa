// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class vg
extends ewr {
    public static final int TJ = 0;
    public static final int TK = 1;
    public static final int TL = 2;
    public static final int TM = 3;
    public static final int TN = 4;
    public static final int TO = 5;
    public static final int TP = 6;
    public int TQ;
    public hph[] KL;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(" From " + this.cC());
        stringBuilder.append(" To " + this.alC());
        stringBuilder.append(" RT " + this.TQ);
        if (this.KL == null) {
            stringBuilder.append(" Ignores null");
        } else {
            stringBuilder.append(" Ignores ");
            for (int i2 = 0; i2 < this.KL.length; ++i2) {
                if (i2 > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append("[");
                stringBuilder.append(this.KL[i2]);
                stringBuilder.append("]");
            }
        }
        return stringBuilder.toString();
    }

    vg() {
        super(2326);
    }
}

