// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eve
extends eum {
    public static final int agdl = 0;
    public static final int agdm = 1;
    public static final int agdn = 2;
    public static final int agdo = 3;
    public static final int agdp = 4;
    public int aft;
    public bil agdq;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(" From " + String.valueOf(this.aej()));
        stringBuilder.append(" To " + String.valueOf(this.ess()));
        stringBuilder.append(" RT " + this.aft);
        if (this.agdq == null) {
            stringBuilder.append(" Ignore null");
        } else {
            stringBuilder.append(" Ignore " + String.valueOf(this.agdq));
        }
        return stringBuilder.toString();
    }

    eve() {
        super(2325);
    }
}

