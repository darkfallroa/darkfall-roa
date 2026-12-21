// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fyr
extends fpy {
    public int EnchantmentType = 0;
    public float Q = 0.0f;
    public int[] IngredientResourceTypes = null;

    public fyr() {
        super(15);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        fyr fyr2 = (fyr)enm2;
        fyr2.EnchantmentType = this.EnchantmentType;
        fyr2.Q = this.Q;
        if (this.IngredientResourceTypes != null) {
            int[] nArray = new int[this.IngredientResourceTypes.length];
            System.arraycopy(this.IngredientResourceTypes, 0, nArray, 0, this.IngredientResourceTypes.length);
            fyr2.IngredientResourceTypes = nArray;
        }
    }
}

