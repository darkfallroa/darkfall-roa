// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dbb {
    public final boolean elZ;
    public final int SkillType;
    public final float SkillLevel;
    public final double aLe;
    public final int[] ema;

    private dbb() {
        this.elZ = false;
        this.SkillType = 0;
        this.SkillLevel = 0.0f;
        this.aLe = 0.0;
        this.ema = null;
    }

    public dbb(boolean bl2, loa loa2, jgj[] jgjArray, double d2) {
        if (jgjArray == null) {
            this.ema = null;
        } else {
            this.ema = new int[jgjArray.length];
            for (int i2 = 0; i2 < jgjArray.length; ++i2) {
                this.ema[i2] = jgjArray[i2].fmD.ordinal();
            }
        }
        this.elZ = bl2;
        this.SkillType = loa2.gQ();
        this.SkillLevel = loa2.NM();
        this.aLe = d2;
    }
}

