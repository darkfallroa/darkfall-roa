// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class evf
extends eum {
    public static final int agdr = 0;
    public static final int agds = 1;
    public static final int agdt = 2;
    public static final int agdu = 3;
    public static final int agdv = 4;
    public static final int agdw = 5;
    public static final int agdx = 6;
    public int ago;
    public bil[] agbh;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(" From " + String.valueOf(this.aej()));
        stringBuilder.append(" To " + String.valueOf(this.ess()));
        stringBuilder.append(" RT " + this.ago);
        if (this.agbh == null) {
            stringBuilder.append(" Ignores null");
        } else {
            stringBuilder.append(" Ignores ");
            for (int i = 0; i < this.agbh.length; ++i) {
                if (i > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append("[");
                stringBuilder.append(this.agbh[i]);
                stringBuilder.append("]");
            }
        }
        return stringBuilder.toString();
    }

    evf() {
        super(2326);
    }
}

