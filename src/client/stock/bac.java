// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bac {
    public static final int hjw = 1;
    public static final int hjx = 2;
    public static final int hjy = 3;
    public static final int hjz = 4;
    public static final int hka = 5;
    public static final int hkb = 6;
    public static final int hkc = 7;
    public static final int hkd = 8;
    public static final int hke = 6;
    private static final String[] hkf = new String[]{"Undefined Layer", "Layer Stackable", "Layer Magical Positive", "Layer Magical Negative", "Layer Physical Positive", "Layer Physical Negative", "Layer Special Positive", "Layer Special Negative"};

    public static String apg(int n) {
        if (n <= 0 || n >= hkf.length) {
            nhv.aav(5, "SFModifierLayerTypes", "getModifierLayerName() ModifierLayerType " + n + " is invalid.");
            return null;
        }
        return hkf[n];
    }

    public static int afi(String string) {
        if (string == null) {
            nhv.aav(5, "SFModifierLayerTypes", "getModifierLayerType() ModifierLayerName is null.");
            return -1;
        }
        int n = hkf.length;
        for (int i = 0; i < n; ++i) {
            if (!hkf[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFModifierLayerTypes", "getModifierLayerType() ModifierLayerName '" + string + "' is invalid.");
        return -1;
    }

    public static boolean aph(int n) {
        switch (n) {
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
        nhv.aav(5, "SFModifierLayerTypes", "isNegativeModifierLayer() Unhandled modifierlayertype provided: " + n);
        assert (false);
        return false;
    }

    public static boolean api(int n) {
        switch (n) {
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
        nhv.aav(5, "SFModifierLayerTypes", "isPositiveModifierLayer() Unhandled modifierlayertype provided: " + n);
        assert (false);
        return false;
    }

    public static boolean apj(int n) {
        switch (n) {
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
        nhv.aav(5, "SFModifierLayerTypes", "isStackableModifierLayer() Unhandled modifierlayertype provided: " + n);
        assert (false);
        return true;
    }

    private bac() {
    }
}

