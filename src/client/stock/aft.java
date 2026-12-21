// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class aft
extends afm {
    private static final int[] cxg = new int[0];
    private int EnchantmentType;
    private float cxh;
    private int[] IngredientResourceTypes = cxg;
    private SFGUID cxi;
    private azm cxj;
    private int SkillType = 0;
    private int cxk = 0;
    private float Probability = 0.0f;

    public aft() {
        super(1);
    }

    public int aoc() {
        return this.EnchantmentType;
    }

    public void aeo(int n) {
        this.EnchantmentType = n;
    }

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    public int aoe() {
        return this.cxk;
    }

    public void aeq(int n) {
        this.cxk = n;
    }

    public float aof() {
        return this.Probability;
    }

    public void aah(float f) {
        this.Probability = f;
    }

    public float aog() {
        return this.cxh;
    }

    public void aai(float f) {
        this.cxh = f;
        if (this.cap != null) {
            this.cap.aae(this);
        }
    }

    public int[] aoh() {
        return this.IngredientResourceTypes;
    }

    public void aaa(int[] nArray) {
        this.IngredientResourceTypes = nArray;
    }

    public SFGUID aoi() {
        return this.cxi;
    }

    public void abj(SFGUID sFGUID) {
        this.cxi = sFGUID;
    }

    public azm getEnchantmentInfo() {
        if (this.cxj == null && this.EnchantmentType > 0) {
            this.cxj = (azm)SFGamelogicInfo.scf().get(this.EnchantmentType);
        }
        return this.cxj;
    }

    @Override
    public afm anj() {
        aft aft2 = new aft();
        this.aaa(aft2);
        return aft2;
    }

    @Override
    public afm ank() {
        return this.anj();
    }

    public azn[] aoj() {
        if (this.IngredientResourceTypes == null) {
            nhv.aav(5, "SFEnchantmentAttribute", "getEnchantmentIngredients() IngredientResourceTypes array is null.");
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
                nhv.aav(5, "SFEnchantmentAttribute", "getEnchantmentIngredients() Invalid attributetype found: '" + this.anh() + "'");
                return null;
            }
        }
        int n = sFEnchantmentConstants$EnchantmentSlotTypes.ordinal();
        azn[] aznArray = new azn[this.IngredientResourceTypes.length];
        int n2 = aznArray.length;
        for (int i = 0; i < n2; ++i) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes2 = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n + i);
            aznArray[i] = new azn(this.IngredientResourceTypes[i], sFEnchantmentConstants$EnchantmentSlotTypes2);
        }
        return aznArray;
    }

    public String getEnchantmentName() {
        azm azm2 = this.getEnchantmentInfo();
        if (azm2 == null) {
            assert (this.Type == 1616 || this.EnchantmentType == -1);
            return "";
        }
        return azm2.Name;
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
    public Object anl() {
        return null;
    }

    public boolean aok() {
        switch (this.Type) {
            case 1440: 
            case 1456: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void aae(Object object) {
        nhv.aav(5, "SFEnchantmentAttribute", "setValue() Not implemented.");
        assert (false);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(this.anh());
        stringBuilder.append("' Enchantment='");
        stringBuilder.append(this.getEnchantmentName());
        stringBuilder.append("' Strength=");
        stringBuilder.append(this.cxh);
        return stringBuilder.toString();
    }

    @Override
    protected void aaa(afm afm2) {
        super.aaa(afm2);
        aft aft2 = (aft)afm2;
        aft2.aeo(this.EnchantmentType);
        aft2.aai(this.cxh);
        aft2.aaa(this.getIngredientResourceTypeCopies());
        aft2.aep(this.SkillType);
        aft2.aeq(this.cxk);
        aft2.aah(this.Probability);
    }

    @Override
    public final String ang() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.aoc());
        stringBuilder.append(' ');
        stringBuilder.append(this.aog());
        stringBuilder.append(' ');
        if (this.IngredientResourceTypes == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append("[");
            for (int i = 0; i < this.IngredientResourceTypes.length; ++i) {
                if (i > 0) {
                    stringBuilder.append(',');
                }
                stringBuilder.append(this.IngredientResourceTypes[i]);
            }
            stringBuilder.append("]");
        }
        return stringBuilder.toString();
    }

    @Override
    public final boolean acd(String string) {
        float f;
        int n;
        String string2 = string;
        int n2 = string.indexOf(32);
        if (n2 < 0) {
            nhv.aav(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' doesn't contain first space");
            return false;
        }
        String string3 = string.substring(0, n2);
        if ((n2 = (string = string.substring(n2 + 1)).indexOf(32)) < 0) {
            nhv.aav(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' doesn't contain second space");
            return false;
        }
        String string4 = string.substring(0, n2);
        String string5 = string.substring(n2 + 1);
        string = string.substring(n2 + 1);
        try {
            n = Integer.parseInt(string3);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' contains invalid ETPart integer");
            return false;
        }
        try {
            f = Float.parseFloat(string4);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' contains invalid ESPart float");
            return false;
        }
        int[] nArray = null;
        if (!string.equalsIgnoreCase("null")) {
            if (!string.startsWith("[") || !string.endsWith("]")) {
                nhv.aav(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' final part isn't contained in []");
                return false;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(string.substring(1, string.length() - 1), ",");
            nArray = new int[stringTokenizer.countTokens()];
            int n3 = 0;
            try {
                while (stringTokenizer.hasMoreTokens()) {
                    String string6 = stringTokenizer.nextToken();
                    nArray[n3] = Integer.parseInt(string6);
                    ++n3;
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFEnchantmentAttribute", "setDataAsString(): Data '" + string2 + "' final part index " + n3 + " isn't a valid integer");
                return false;
            }
        }
        this.aeo(n);
        this.aai(f);
        this.aaa(nArray);
        return true;
    }
}

