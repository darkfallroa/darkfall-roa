// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kop
extends sb {
    public int Type = 0;
    public String Name = null;
    public hou RareIngredient = null;
    public String ResourceGroupName = null;
    public int[] IngredientResourceTypes = null;
    public String[] IngredientResourceNames = null;
    public String RareIngredientResourceName = null;

    public int[] getIngredientResourceTypeCopies() {
        if (this.IngredientResourceTypes == null) {
            return null;
        }
        int[] nArray = new int[this.IngredientResourceTypes.length];
        System.arraycopy(this.IngredientResourceTypes, 0, nArray, 0, this.IngredientResourceTypes.length);
        return nArray;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Name='");
        stringBuilder.append(this.Name);
        stringBuilder.append("' RareIngredient='");
        stringBuilder.append(this.RareIngredient.getResourceName());
        stringBuilder.append("' Ingredients=[");
        int n2 = this.Ingredients.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(this.Ingredients[i2].getResourceName());
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override
    public void validate() {
        super.validate();
        if (this.Type <= 0) {
            throw new iyg("Type is invalid.");
        }
        if (this.Name == null || this.Name.trim().equals("")) {
            throw new iyg("Name is invalid.");
        }
        if (this.RareIngredient == null) {
            throw new iyg("RareIngredient is invalid.");
        }
        if (this.ResourceGroupName == null || this.ResourceGroupName.trim().equals("")) {
            throw new iyg("ResourceGroupName is invalid.");
        }
    }
}

