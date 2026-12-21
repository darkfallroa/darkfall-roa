// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class rno {
    private static final String[][] coqw = new String[][]{{"s_Disabling Blow", "s_Disabling Blow_Axe", "s_Disabling Blow_Club", "s_Disabling Blow_Greataxe", "s_Disabling Blow_Greatclub", "s_Disabling Blow_Greatsword", "s_Disabling Blow_Knives", "s_Disabling Blow_Polearm", "s_Disabling Blow_Sithra", "s_Disabling Blow_Sword"}, {"s_Power Attack", "s_Power Attack_Axe", "s_Power Attack_Club", "s_Power Attack_Greataxe", "s_Power Attack_Greatclub", "s_Power Attack_Greatsword", "s_Power Attack_Knife", "s_Power Attack_Polearm", "s_Power Attack_sithra", "s_Power Attack_Sword"}, {"s_Whirlwind Attack", "s_Whirlwind Attack_Axe", "s_Whirlwind Attack_Club", "s_Whirlwind Attack_Greataxe", "s_Whirlwind Attack_Greatclub", "s_Whirlwind Attack_Greatsword", "s_Whirlwind Attack_Knife", "s_Whirlwind Attack_Polearm", "s_Whirlwind Attack_Sithra", "s_Whirlwind Attack_Sword"}, {"s_Seize", "s_Seize_Axe", "s_Seize_Club", "s_Seize_Greataxe", "s_Seize_Greatclub", "s_Seize_Greatsword", "s_Seize_Knife", "s_Seize_Polearm", "s_Seize_Sithras", "s_Seize_Sword"}, {"s_Knockback", "s_Knockback_Axe", "s_Knockback_Club", "s_Knockback_Greataxe", "s_Knockback_Greatclub", "s_Knockback_Greatsword", "s_Knockback_Knife", "s_Knockback_Polearm", "s_Knockback_Sithras", "s_Knockback_Sword"}};
    private static final float[] coqx = new float[]{0.55f, 1.8f, 1.75f, 1.17f, 1.8f};
    private static final Map coqy = new HashMap();
    private static rnq coqz;
    private static int[][] cora;
    private static final double corb = 0.0495;
    private static final double corc = 5.0;

    private static void aak(String string, float f) {
        coqy.put(string, Float.valueOf(f));
    }

    private rno() {
    }

    public static synchronized void aaa(rnq rnq2) {
        coqz = rnq2;
        cora = null;
    }

    private static synchronized int[][] xgc() {
        Object object;
        if (cora != null) {
            return cora;
        }
        if (coqz == null) {
            object = SFGamelogicInfo.sbz();
            if (object == null) {
                return new int[0][];
            }
            coqz = new rnp((SFListItemTree)object);
        }
        object = new int[coqw.length][];
        for (int i = 0; i < coqw.length; ++i) {
            int n = coqz.arm(coqw[i][0]);
            if (n <= 0) continue;
            int[] nArray = new int[coqw[i].length];
            nArray[0] = n;
            boolean bl = true;
            for (int j = 1; j < coqw[i].length; ++j) {
                nArray[j] = coqz.arm(coqw[i][j]);
                bl &= nArray[j] > 0;
            }
            if (!bl) continue;
            object[i] = nArray;
        }
        cora = (int[][])object;
        return cora;
    }

    private static int[] fea(int n) {
        if (n <= 0) {
            return null;
        }
        for (int[] nArray : rno.xgc()) {
            if (nArray == null) continue;
            for (int n2 : nArray) {
                if (n2 != n) continue;
                return nArray;
            }
        }
        return null;
    }

    public static boolean feb(int n) {
        int[] nArray = rno.fea(n);
        return nArray != null && nArray[0] == n;
    }

    public static boolean fec(int n) {
        int[] nArray = rno.fea(n);
        return nArray != null && nArray[0] != n;
    }

    public static boolean aor(int n, int n2) {
        if (n == n2) {
            return true;
        }
        int[] nArray = rno.fea(n);
        if (nArray == null || nArray[0] != n) {
            return false;
        }
        for (int i = 1; i < nArray.length; ++i) {
            if (nArray[i] != n2) continue;
            return true;
        }
        return false;
    }

    public static int[] fed(int n) {
        int[] nArray = rno.fea(n);
        return nArray == null ? null : (int[])nArray.clone();
    }

    public static int aos(int n, int n2) {
        int[] nArray = rno.fea(n);
        if (nArray == null || nArray[0] != n || n2 <= 0) {
            return -1;
        }
        for (int i = 1; i < nArray.length; ++i) {
            if (!coqz.adz(nArray[i], n2)) continue;
            return nArray[i];
        }
        return -1;
    }

    public static int[][] xgd() {
        ArrayList<int[]> arrayList = new ArrayList<int[]>();
        for (int[] nArray : rno.xgc()) {
            if (nArray == null) continue;
            arrayList.add((int[])nArray.clone());
        }
        return (int[][])arrayList.toArray((T[])new int[arrayList.size()][]);
    }

    public static float aap(float[] fArray) {
        float f = 0.0f;
        for (float f2 : fArray) {
            f = Math.max(f, f2);
        }
        return f;
    }

    private static int fee(int n) {
        if (n <= 0) {
            return -1;
        }
        int[][] nArray = rno.xgc();
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] == null) continue;
            for (int n2 : nArray[i]) {
                if (n2 != n) continue;
                return i;
            }
        }
        return -1;
    }

    public static int fef(int n) {
        int n2 = rno.fee(n);
        return n2 < 0 ? 0 : 1 << n2;
    }

    public static int xge() {
        int n = 0;
        int[][] nArray = rno.xgc();
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] == null) continue;
            n |= 1 << i;
        }
        return n;
    }

    public static float feg(int n) {
        int n2 = rno.fee(n);
        if (n2 < 0) {
            return 0.0f;
        }
        int[] nArray = rno.xgc()[n2];
        for (int i = 1; i < nArray.length; ++i) {
            if (nArray[i] != n) continue;
            Float f = (Float)coqy.get(coqw[n2][i]);
            return f == null ? 0.0f : f.floatValue();
        }
        return 0.0f;
    }

    public static float feh(int n) {
        int n2 = rno.fee(n);
        return n2 < 0 ? 0.0f : coqx[n2];
    }

    private static double amv(double d) {
        return 0.0165 * d * d * d + 5.0 * d;
    }

    public static float bfv(float f) {
        return (float)rno.amv(f);
    }

    public static float bfw(float f) {
        return (float)rno.amw(f);
    }

    private static double amw(double d) {
        if (d <= 0.0) {
            return 0.0;
        }
        double d2 = 0.0;
        double d3 = 100.0;
        while (rno.amv(d3) < d) {
            d3 *= 2.0;
        }
        for (int i = 0; i < 100; ++i) {
            double d4 = (d2 + d3) / 2.0;
            if (rno.amv(d4) < d) {
                d2 = d4;
                continue;
            }
            d3 = d4;
        }
        return (d2 + d3) / 2.0;
    }

    public static float aaa(float[] fArray, float[] fArray2, float f) {
        if (fArray == null || fArray.length == 0) {
            return 0.0f;
        }
        double d = rno.amv(1.0);
        double d2 = 0.0;
        double d3 = 0.0;
        float f2 = 0.0f;
        for (int i = 0; i < fArray.length; ++i) {
            float f3 = Math.min(100.0f, Math.max(1.0f, fArray[i]));
            f2 = Math.max(f2, f3);
            double d4 = rno.amv(f3) - d;
            d3 += d4;
            float f4 = fArray2 != null && i < fArray2.length && fArray2[i] > 0.0f ? fArray2[i] : f;
            d2 += f > 0.0f ? d4 / (double)f4 * (double)f : d4;
        }
        float f5 = (float)rno.amw(d + Math.max(d2, d3));
        return Math.min(100.0f, Math.max(f2, f5));
    }

    static {
        rno.aak("s_Disabling Blow_Axe", 0.5f);
        rno.aak("s_Disabling Blow_Club", 0.5f);
        rno.aak("s_Disabling Blow_Greataxe", 0.6f);
        rno.aak("s_Disabling Blow_Greatclub", 0.6f);
        rno.aak("s_Disabling Blow_Greatsword", 0.55f);
        rno.aak("s_Disabling Blow_Knives", 0.35f);
        rno.aak("s_Disabling Blow_Polearm", 0.66f);
        rno.aak("s_Disabling Blow_Sithra", 1.2f);
        rno.aak("s_Disabling Blow_Sword", 0.46f);
        rno.aak("s_Power Attack_Axe", 1.75f);
        rno.aak("s_Power Attack_Club", 1.75f);
        rno.aak("s_Power Attack_Greataxe", 1.85f);
        rno.aak("s_Power Attack_Greatclub", 1.85f);
        rno.aak("s_Power Attack_Greatsword", 1.8f);
        rno.aak("s_Power Attack_Knife", 1.28f);
        rno.aak("s_Power Attack_Polearm", 2.23f);
        rno.aak("s_Power Attack_sithra", 7.4f);
        rno.aak("s_Power Attack_Sword", 1.71f);
        rno.aak("s_Whirlwind Attack_Axe", 1.75f);
        rno.aak("s_Whirlwind Attack_Club", 1.75f);
        rno.aak("s_Whirlwind Attack_Greataxe", 1.75f);
        rno.aak("s_Whirlwind Attack_Greatclub", 1.75f);
        rno.aak("s_Whirlwind Attack_Greatsword", 1.75f);
        rno.aak("s_Whirlwind Attack_Knife", 1.44f);
        rno.aak("s_Whirlwind Attack_Polearm", 2.06f);
        rno.aak("s_Whirlwind Attack_Sithra", 3.5f);
        rno.aak("s_Whirlwind Attack_Sword", 1.75f);
        rno.aak("s_Seize_Axe", 1.13f);
        rno.aak("s_Seize_Club", 1.13f);
        rno.aak("s_Seize_Greataxe", 1.23f);
        rno.aak("s_Seize_Greatclub", 1.23f);
        rno.aak("s_Seize_Greatsword", 1.17f);
        rno.aak("s_Seize_Knife", 0.85f);
        rno.aak("s_Seize_Polearm", 1.29f);
        rno.aak("s_Seize_Sithras", 2.46f);
        rno.aak("s_Seize_Sword", 1.08f);
        rno.aak("s_Knockback_Axe", 1.75f);
        rno.aak("s_Knockback_Club", 1.75f);
        rno.aak("s_Knockback_Greataxe", 1.85f);
        rno.aak("s_Knockback_Greatclub", 1.85f);
        rno.aak("s_Knockback_Greatsword", 1.8f);
        rno.aak("s_Knockback_Knife", 1.28f);
        rno.aak("s_Knockback_Polearm", 1.92f);
        rno.aak("s_Knockback_Sithras", 7.8f);
        rno.aak("s_Knockback_Sword", 1.71f);
        coqz = null;
        cora = null;
    }
}

