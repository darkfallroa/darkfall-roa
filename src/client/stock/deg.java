// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class deg {
    public ddz[] Ingredients = null;
    public String goldCost = "0";

    public final boolean addIngredient(ddz ddz2) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        if (ddz2 == null) {
            return false;
        }
        if (this.findIngredient(ddz2.ResourceType) >= 0) {
            return false;
        }
        ddz[] ddzArray = new ddz[this.Ingredients.length + 1];
        for (ddz ddzArray[var3_3] : this.Ingredients) {
        }
        ddzArray[ddzArray.length - 1] = ddz2;
        this.Ingredients = ddzArray;
        return true;
    }

    public final deg createCopy() {
        deg deg2 = null;
        try {
            Class<?> clazz = this.getClass();
            deg2 = (deg)clazz.newInstance();
            this.copyValues(deg2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return deg2;
    }

    public final boolean removeIngredient(ddz ddz2) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        if (ddz2 == null) {
            return false;
        }
        int n = this.findIngredient(ddz2.ResourceType);
        if (n < 0) {
            return false;
        }
        if (this.Ingredients.length == 1) {
            return false;
        }
        ddz[] ddzArray = new ddz[this.Ingredients.length - 1];
        int n2 = 0;
        int n3 = this.Ingredients.length;
        for (int i = 0; i < n3; ++i) {
            if (i == n) continue;
            ddzArray[n2] = this.Ingredients[i];
            ++n2;
        }
        this.Ingredients = ddzArray;
        return true;
    }

    public String toString() {
        assert (this.Ingredients != null);
        StringBuilder stringBuilder = new StringBuilder();
        int n = this.Ingredients.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(this.Ingredients[i].toString());
        }
        return stringBuilder.toString();
    }

    public void validate() {
        if (this.Ingredients == null) {
            throw new acf("Ingredients array is null.");
        }
        if (this.Ingredients.length != 3) {
            throw new acf("Ingredients array has invalid length.");
        }
        int n = this.Ingredients.length;
        for (int i = 0; i < n; ++i) {
            if (this.Ingredients[i] != null) continue;
            throw new acf("Ingredient " + i + " is null.");
        }
    }

    protected void copyValues(deg deg2) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        ddz[] ddzArray = new ddz[this.Ingredients.length];
        int n = ddzArray.length;
        for (int i = 0; i < n; ++i) {
            ddzArray[i] = this.Ingredients[i].ifv();
        }
        deg2.Ingredients = ddzArray;
    }

    private int findIngredient(int n) {
        assert (this.Ingredients != null);
        assert (this.Ingredients.length > 0);
        int n2 = this.Ingredients.length;
        for (int i = 0; i < n2; ++i) {
            if (this.Ingredients[i].ResourceType != n) continue;
            return i;
        }
        return -1;
    }
}

