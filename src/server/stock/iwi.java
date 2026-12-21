// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iwi {
    public static final int jkd = 1;
    public static final int jke = 2;
    public static final int jkf = 3;
    public static final int jkg = 4;
    public static final int jkh = 5;
    public static final int jki = 6;
    public static final int jkj = 7;
    public static final int jkk = 8;
    public static final int jkl = 6;
    private static final String[] jkm = new String[]{"Undefined Layer", "Layer Stackable", "Layer Magical Positive", "Layer Magical Negative", "Layer Physical Positive", "Layer Physical Negative", "Layer Special Positive", "Layer Special Negative"};

    public static String Ee(int n2) {
        if (n2 <= 0 || n2 >= jkm.length) {
            dkh.c(5, "SFModifierLayerTypes", "getModifierLayerName() ModifierLayerType " + n2 + " is invalid.");
            return null;
        }
        return jkm[n2];
    }

    public static int oB(String string) {
        if (string == null) {
            dkh.c(5, "SFModifierLayerTypes", "getModifierLayerType() ModifierLayerName is null.");
            return -1;
        }
        int n2 = jkm.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!jkm[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFModifierLayerTypes", "getModifierLayerType() ModifierLayerName '" + string + "' is invalid.");
        return -1;
    }

    public static boolean Ef(int n2) {
        switch (n2) {
            case 3: 
            case 5: 
            case 7: {
                return true;
            }
            case 1: 
            case 2: 
            case 4: 
            case 6: {
                return false;
            }
        }
        dkh.c(5, "SFModifierLayerTypes", "isNegativeModifierLayer() Unhandled modifierlayertype provided: " + n2);
        assert (false);
        return false;
    }

    public static boolean Eg(int n2) {
        switch (n2) {
            case 2: 
            case 4: 
            case 6: {
                return true;
            }
            case 1: 
            case 3: 
            case 5: 
            case 7: {
                return false;
            }
        }
        dkh.c(5, "SFModifierLayerTypes", "isPositiveModifierLayer() Unhandled modifierlayertype provided: " + n2);
        assert (false);
        return false;
    }

    public static boolean Eh(int n2) {
        switch (n2) {
            case 1: {
                return true;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                return false;
            }
        }
        dkh.c(5, "SFModifierLayerTypes", "isStackableModifierLayer() Unhandled modifierlayertype provided: " + n2);
        assert (false);
        return true;
    }

    private iwi() {
    }
}

