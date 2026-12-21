// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public final class sku {
    private sku() {
    }

    public static float[] aaa(String[] stringArray, float[] fArray) {
        int n;
        int n2 = n = stringArray == null ? 0 : stringArray.length;
        if (fArray != null && fArray.length == n) {
            return (float[])fArray.clone();
        }
        float[] fArray2 = new float[n];
        for (int i = 0; i < n; ++i) {
            fArray2[i] = sku.crl(stringArray[i]);
        }
        return fArray2;
    }

    public static boolean aaa(String[] stringArray, float[] fArray, String[] stringArray2, float[] fArray2) {
        if (stringArray == null || fArray == null || stringArray2 == null || fArray2 == null) {
            return false;
        }
        return Arrays.equals(stringArray, stringArray2) && Arrays.equals(fArray, fArray2);
    }

    static float crl(String string) {
        if (string == null) {
            return 1.0f;
        }
        String string2 = string.trim();
        if (string2.equals("Id")) {
            return 0.5f;
        }
        if (string2.equals("Qty") || string2.equals("Crafted")) {
            return 0.6f;
        }
        if (string2.equals("Clan")) {
            return 1.2f;
        }
        if (string2.equals("Time") || string2.equals("Date")) {
            return 1.4f;
        }
        if (string2.equals("Name") || string2.equals("Player") || string2.equals("Item") || string2.equals("Source") || string2.equals("Enchant") || string2.equals("Result") || string2.equals("Monster") || string2.equals("Target") || string2.equals("Title")) {
            return 1.7f;
        }
        return 1.0f;
    }
}

