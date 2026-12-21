// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class sb {
    public hou[] Ingredients = null;

    public final boolean addIngredient(hou hou2) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        if (hou2 == null) {
            return false;
        }
        if (this.findIngredient(hou2.ResourceType) >= 0) {
            return false;
        }
        hou[] houArray = new hou[this.Ingredients.length + 1];
        for (hou houArray[var3_3] : this.Ingredients) {
        }
        houArray[houArray.length - 1] = hou2;
        this.Ingredients = houArray;
        return true;
    }

    public final sb createCopy() {
        sb sb2 = null;
        try {
            Class<?> clazz = this.getClass();
            sb2 = (sb)clazz.newInstance();
            this.copyValues(sb2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return sb2;
    }

    public final boolean removeIngredient(hou hou2) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        if (hou2 == null) {
            return false;
        }
        int n2 = this.findIngredient(hou2.ResourceType);
        if (n2 < 0) {
            return false;
        }
        if (this.Ingredients.length == 1) {
            return false;
        }
        hou[] houArray = new hou[this.Ingredients.length - 1];
        int n3 = 0;
        int n4 = this.Ingredients.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            if (i2 == n2) continue;
            houArray[n3] = this.Ingredients[i2];
            ++n3;
        }
        this.Ingredients = houArray;
        return true;
    }

    public String toString() {
        assert (this.Ingredients != null);
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = this.Ingredients.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(this.Ingredients[i2].toString());
        }
        return stringBuilder.toString();
    }

    public void validate() {
        if (this.Ingredients == null) {
            throw new iyg("Ingredients array is null.");
        }
        if (this.Ingredients.length != 3) {
            throw new iyg("Ingredients array has invalid length.");
        }
        int n2 = this.Ingredients.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.Ingredients[i2] != null) continue;
            throw new iyg("Ingredient " + i2 + " is null.");
        }
    }

    protected void copyValues(sb sb2) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        hou[] houArray = new hou[this.Ingredients.length];
        int n2 = houArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            houArray[i2] = this.Ingredients[i2].btL();
        }
        sb2.Ingredients = houArray;
    }

    private int findIngredient(int n2) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        int n3 = this.Ingredients.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.Ingredients[i2].ResourceType != n2) continue;
            return i2;
        }
        return -1;
    }
}

