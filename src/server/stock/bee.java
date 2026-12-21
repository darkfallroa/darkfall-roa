// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.util.SFGUID;

public class bee
extends dsy {
    private static final int[] cme = new int[0];
    private int EnchantmentType;
    private float Q;
    private int[] IngredientResourceTypes = cme;
    private SFGUID WM;
    private hek cmf;

    public bee() {
        super(1);
    }

    public int Ke() {
        return this.EnchantmentType;
    }

    public void hg(int n2) {
        this.EnchantmentType = n2;
    }

    public float Kf() {
        return this.Q;
    }

    public void cc(float f2) {
        this.Q = f2;
        if (this.eDg != null) {
            this.eDg.e(this);
        }
    }

    public int[] Kg() {
        return this.IngredientResourceTypes;
    }

    public void j(int[] nArray) {
        this.IngredientResourceTypes = nArray;
    }

    public SFGUID Kh() {
        return this.WM;
    }

    public void cJ(SFGUID sFGUID) {
        this.WM = sFGUID;
    }

    public hek getEnchantmentInfo() {
        if (this.cmf == null && this.EnchantmentType > 0) {
            this.cmf = (hek)hsj.bvR().get(this.EnchantmentType);
        }
        return this.cmf;
    }

    @Override
    public dsy FE() {
        bee bee2 = new bee();
        this.b(bee2);
        return bee2;
    }

    @Override
    public dsy FF() {
        return this.FE();
    }

    public gg[] Ki() {
        if (this.IngredientResourceTypes == null) {
            dkh.c(5, "SFEnchantmentAttribute", "getEnchantmentIngredients() IngredientResourceTypes array is null.");
            return null;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = null;
        switch (this.Type) {
            case 1584: {
                sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT;
                break;
            }
            case 1600: {
                sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT;
                break;
            }
            case 1616: {
                sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT;
                break;
            }
            default: {
                dkh.c(5, "SFEnchantmentAttribute", "getEnchantmentIngredients() Invalid attributetype found: '" + this.getName() + "'");
                return null;
            }
        }
        int n2 = sFEnchantmentConstants$EnchantmentSlotTypes.ordinal();
        gg[] ggArray = new gg[this.IngredientResourceTypes.length];
        int n3 = ggArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes2 = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n2 + i2);
            ggArray[i2] = new gg(this.IngredientResourceTypes[i2], sFEnchantmentConstants$EnchantmentSlotTypes2);
        }
        return ggArray;
    }

    public String getEnchantmentName() {
        hek hek2 = this.getEnchantmentInfo();
        if (hek2 == null) {
            assert (this.Type == 1616);
            return "";
        }
        return hek2.Name;
    }

    public int[] getIngredientResourceTypeCopies() {
        if (this.IngredientResourceTypes == null) {
            return null;
        }
        int[] nArray = new int[this.IngredientResourceTypes.length];
        System.arraycopy(this.IngredientResourceTypes, 0, nArray, 0, this.IngredientResourceTypes.length);
        return nArray;
    }

    @Override
    public Object getValue() {
        return null;
    }

    public boolean Kj() {
        switch (this.Type) {
            case 1440: 
            case 1456: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void setValue(Object object) {
        dkh.c(5, "SFEnchantmentAttribute", "setValue() Not implemented.");
        assert (false);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(this.getName());
        stringBuilder.append("' Enchantment='");
        stringBuilder.append(this.getEnchantmentName());
        stringBuilder.append("' Strength=");
        stringBuilder.append(this.Q);
        return stringBuilder.toString();
    }

    @Override
    protected void b(dsy dsy2) {
        super.b(dsy2);
        bee bee2 = (bee)dsy2;
        bee2.hg(this.EnchantmentType);
        bee2.cc(this.Q);
        bee2.j(this.getIngredientResourceTypeCopies());
    }

    @Override
    public final String FG() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.Ke());
        stringBuilder.append(' ');
        stringBuilder.append(this.Kf());
        stringBuilder.append(' ');
        if (this.IngredientResourceTypes == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append("[");
            for (int i2 = 0; i2 < this.IngredientResourceTypes.length; ++i2) {
                if (i2 > 0) {
                    stringBuilder.append(',');
                }
                stringBuilder.append(this.IngredientResourceTypes[i2]);
            }
            stringBuilder.append("]");
        }
        return stringBuilder.toString();
    }

    @Override
    public final boolean cQ(String string) {
        float f2;
        int n2;
        String string2 = string;
        int n3 = string.indexOf(32);
        if (n3 < 0) {
            dkh.c(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' doesn't contain first space");
            return false;
        }
        String string3 = string.substring(0, n3);
        if ((n3 = (string = string.substring(n3 + 1)).indexOf(32)) < 0) {
            dkh.c(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' doesn't contain second space");
            return false;
        }
        String string4 = string.substring(0, n3);
        String string5 = string.substring(n3 + 1);
        string = string.substring(n3 + 1);
        try {
            n2 = Integer.parseInt(string3);
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' contains invalid ETPart integer");
            return false;
        }
        try {
            f2 = Float.parseFloat(string4);
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' contains invalid ESPart float");
            return false;
        }
        int[] nArray = null;
        if (!string.equalsIgnoreCase("null")) {
            if (!string.startsWith("[") || !string.endsWith("]")) {
                dkh.c(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' final part isn't contained in []");
                return false;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(string.substring(1, string.length() - 1), ",");
            nArray = new int[stringTokenizer.countTokens()];
            int n4 = 0;
            try {
                while (stringTokenizer.hasMoreTokens()) {
                    String string6 = stringTokenizer.nextToken();
                    nArray[n4] = Integer.parseInt(string6);
                    ++n4;
                }
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' final part index " + n4 + " isn't a valid integer");
                return false;
            }
        }
        this.hg(n2);
        this.cc(f2);
        this.j(nArray);
        return true;
    }
}

