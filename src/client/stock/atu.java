// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class atu
extends atj {
    public int SkillType = 0;
    public int[] gpl = null;

    public atu() {
        super(31);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        atu atu2 = (atu)asq2;
        atu2.SkillType = this.SkillType;
        if (this.gpl != null) {
            int[] nArray = new int[this.gpl.length];
            System.arraycopy(this.gpl, 0, nArray, 0, this.gpl.length);
            atu2.gpl = nArray;
        }
    }
}

