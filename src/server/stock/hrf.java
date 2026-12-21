// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hrf
extends ewr {
    public static final int ivs = 0;
    public static final int ivt = 1;
    public static final int ivu = 2;
    public int ia;
    public hph ivv;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(" From " + this.cC());
        stringBuilder.append(" To " + this.alC());
        stringBuilder.append(" RT " + this.ia);
        if (this.ivv == null) {
            stringBuilder.append(" Ignore null");
        } else {
            stringBuilder.append(" Ignore " + this.ivv);
        }
        return stringBuilder.toString();
    }

    hrf() {
        super(2325);
    }
}

