// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ati
extends asz {
    public int EnchantmentType = 0;
    public float cxh = 0.0f;
    public int[] IngredientResourceTypes = null;
    public int SkillType = 0;
    public int cxk = 0;
    public float Probability = 0.0f;

    public ati() {
        super(15);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        ati ati2 = (ati)asq2;
        ati2.EnchantmentType = this.EnchantmentType;
        ati2.cxh = this.cxh;
        ati2.SkillType = this.SkillType;
        ati2.cxk = this.cxk;
        ati2.Probability = this.Probability;
        if (this.IngredientResourceTypes != null) {
            int[] nArray = new int[this.IngredientResourceTypes.length];
            System.arraycopy(this.IngredientResourceTypes, 0, nArray, 0, this.IngredientResourceTypes.length);
            ati2.IngredientResourceTypes = nArray;
        }
    }
}

