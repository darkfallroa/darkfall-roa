// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public final class DfSlayerROD {
    public static final int cozs = 0;
    public static final int cozt = 1;
    public static final int cozu = 2;
    public static final int cozv = -1;
    private static final int cozw = 3;
    private static final int cozx = 4;
    private static final int cozy = 3;
    private static final int cozz = 0;
    private static final int cpaa = 1;
    public static final DfSlayerROD cpab = DfSlayerROD.aam("", 0.0f);
    private final float cpac;
    private final String[] aiqn;
    private final float[] cpad;
    private final float[][] cpae;
    private final float[][] cpaf;
    private final int[] cpag;
    private final float[][] cpah;
    public final int cpai;
    public final String cpaj;

    private DfSlayerROD(float f, String[] stringArray, float[] fArray, float[][] fArray2, float[][] fArray3, int[] nArray, float[][] fArray4, int n, String string) {
        this.cpac = f;
        this.aiqn = stringArray;
        this.cpad = fArray;
        this.cpae = fArray2;
        this.cpaf = fArray3;
        this.cpag = nArray;
        this.cpah = fArray4;
        this.cpai = n;
        this.cpaj = string;
    }

    public static DfSlayerROD aam(String string, float f) {
        float[] fArray;
        Object object;
        String[] stringArray = string == null || string.trim().length() == 0 ? new String[]{} : string.split(";");
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<float[]> arrayList2 = new ArrayList<float[]>();
        ArrayList<float[]> arrayList3 = new ArrayList<float[]>();
        ArrayList<float[]> arrayList4 = new ArrayList<float[]>();
        int n = 0;
        Object object2 = null;
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i].trim();
            if (!string2.startsWith("@")) continue;
            object = DfSlayerROD.cmn(string2);
            if (object == null || arrayList.contains(string2.substring(1, string2.indexOf(124)).trim())) {
                ++n;
                object2 = object2 == null ? string2 : object2;
                continue;
            }
            arrayList.add(string2.substring(1, string2.indexOf(124)).trim());
            arrayList2.add(object[0]);
            arrayList3.add(object[1]);
            arrayList4.add(object[2]);
        }
        TreeMap<Integer, float[]> treeMap = new TreeMap<Integer, float[]>();
        for (int i = 0; i < stringArray.length; ++i) {
            object = stringArray[i].trim();
            if (((String)object).length() == 0 || ((String)object).startsWith("@")) continue;
            String[] stringArray2 = ((String)object).split("\\|");
            fArray = new float[(stringArray2.length - 1) * 3];
            int n2 = 0;
            boolean bl = stringArray2.length < 2;
            int n3 = 0;
            try {
                n3 = Integer.parseInt(stringArray2[0].trim());
                for (int j = 1; j < stringArray2.length; ++j) {
                    String[] stringArray3 = stringArray2[j].split(",");
                    int n4 = stringArray3.length == 3 ? arrayList.indexOf(stringArray3[2].trim()) : -1;
                    int n5 = n4;
                    if (stringArray3.length < 2 || stringArray3.length > 3 || stringArray3.length == 3 && n4 == -1) {
                        bl = true;
                        continue;
                    }
                    fArray[n2++] = Float.parseFloat(stringArray3[0].trim());
                    fArray[n2++] = Float.parseFloat(stringArray3[1].trim());
                    fArray[n2++] = n4;
                }
            }
            catch (NumberFormatException numberFormatException) {
                bl = true;
                n2 = 0;
            }
            if (bl || treeMap.containsKey(n3)) {
                Object object3;
                ++n;
                object2 = object2 == null ? object : (float[][])object2;
                object3 = object3;
            }
            if (n2 <= 0 || treeMap.containsKey(n3)) continue;
            treeMap.put(n3, Arrays.copyOf(fArray, n2));
        }
        int[] nArray = new int[treeMap.size()];
        object = new float[treeMap.size()][];
        int n6 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            nArray[n6] = (Integer)entry.getKey();
            object[n6++] = (float[])entry.getValue();
        }
        fArray = new float[arrayList2.size() * 4];
        for (int i = 0; i < arrayList2.size(); ++i) {
            System.arraycopy(arrayList2.get(i), 0, fArray, i * 4, 4);
        }
        return new DfSlayerROD(f, arrayList.toArray(new String[arrayList.size()]), fArray, (float[][])arrayList3.toArray((T[])new float[arrayList3.size()][]), (float[][])arrayList4.toArray((T[])new float[arrayList4.size()][]), nArray, (float[][])object, n, (String)object2);
    }

    private static float[][] cmn(String string) {
        String[] stringArray = string.split("\\|");
        if (stringArray.length < 2 || stringArray[0].trim().length() < 2) {
            return null;
        }
        try {
            float[] fArray = DfSlayerROD.aaa(stringArray[1].split(","), 0, 4);
            if (fArray == null || fArray[0] > fArray[2] || fArray[1] > fArray[3]) {
                return null;
            }
            float[] fArray2 = new float[stringArray.length * 4];
            float[] fArray3 = new float[stringArray.length * 3];
            int n = 0;
            int n2 = 0;
            for (int i = 2; i < stringArray.length; ++i) {
                float[] fArray4;
                String[] stringArray2 = stringArray[i].split(",");
                float[] fArray5 = stringArray2.length == 5 && "in".equals(stringArray2[0].trim()) ? DfSlayerROD.aaa(stringArray2, 1, 4) : (fArray4 = stringArray2.length == 4 && "out".equals(stringArray2[0].trim()) ? DfSlayerROD.aaa(stringArray2, 1, 3) : null);
                if (fArray4 == null) {
                    return null;
                }
                if (fArray4.length == 4) {
                    System.arraycopy(fArray4, 0, fArray2, n, 4);
                    n += 4;
                    continue;
                }
                System.arraycopy(fArray4, 0, fArray3, n2, 3);
                n2 += 3;
            }
            return new float[][]{fArray, Arrays.copyOf(fArray2, n), Arrays.copyOf(fArray3, n2)};
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private static float[] aaa(String[] stringArray, int n, int n2) {
        if (stringArray.length != n + n2) {
            return null;
        }
        float[] fArray = new float[n2];
        for (int i = 0; i < n2; ++i) {
            fArray[i] = Float.parseFloat(stringArray[n + i].trim());
        }
        return fArray;
    }

    public int xiq() {
        return this.aiqn.length;
    }

    public String fgt(int n) {
        return n >= 0 && n < this.aiqn.length ? this.aiqn[n] : null;
    }

    public boolean fgu(int n) {
        return this.fgv(n) != null;
    }

    public int xir() {
        return this.cpag.length;
    }

    public int abr(float f, float f2, float f3) {
        if (!(f2 < this.cpac) || this.aiqn.length == 0) {
            return -1;
        }
        int n = -1;
        float f4 = Float.MAX_VALUE;
        for (int i = 0; i < this.aiqn.length; ++i) {
            float f5;
            int n2 = i * 4;
            float f6 = f < this.cpad[n2] ? this.cpad[n2] - f : (f5 = f > this.cpad[n2 + 2] ? f - this.cpad[n2 + 2] : 0.0f);
            float f7 = f3 < this.cpad[n2 + 1] ? this.cpad[n2 + 1] - f3 : (f3 > this.cpad[n2 + 3] ? f3 - this.cpad[n2 + 3] : 0.0f);
            float f8 = f5 * f5 + f7 * f7;
            if (!(f8 < f4)) continue;
            f4 = f8;
            n = i;
        }
        return n;
    }

    public void aaa(DfSlayerROE dfSlayerROE, float f, float f2, float f3) {
        dfSlayerROE.cpal = false;
        dfSlayerROE.cpak = 0;
        dfSlayerROE.cpam = Integer.MAX_VALUE;
        dfSlayerROE.gpi = Float.MAX_VALUE;
        dfSlayerROE.asuo = f;
        dfSlayerROE.asup = f2;
        dfSlayerROE.cpao = f3;
        dfSlayerROE.cpan = this.abr(f, f2, f3);
    }

    public void aab(DfSlayerROE dfSlayerROE, float f, float f2, float f3) {
        this.aaa(dfSlayerROE, f, f3, this.abr(f, f2, f3));
    }

    public void aaa(DfSlayerROE dfSlayerROE, int n) {
        float[] fArray = this.fgv(n);
        if (fArray == null) {
            return;
        }
        int n2 = 0;
        while (n2 + 2 < fArray.length) {
            this.aaa(dfSlayerROE, fArray[n2], fArray[n2 + 1], (int)fArray[n2 + 2]);
            n2 += 3;
        }
    }

    private void aaa(DfSlayerROE dfSlayerROE, float f, float f2, int n) {
        if (dfSlayerROE.cpan != -1) {
            if (n == dfSlayerROE.cpan) {
                DfSlayerROD.aaa(dfSlayerROE, 0, DfSlayerROD.aam(dfSlayerROE.asuo, dfSlayerROE.cpao, f, f2), f, f2, 0);
                return;
            }
            int n2 = this.aaa(dfSlayerROE);
            if (n2 >= 0) {
                float[] fArray = this.cpaf[dfSlayerROE.cpan];
                DfSlayerROD.aaa(dfSlayerROE, 1, DfSlayerROD.aam(dfSlayerROE.asuo, dfSlayerROE.cpao, fArray[n2], fArray[n2 + 2]), fArray[n2], fArray[n2 + 2], 2);
            }
            return;
        }
        if (n == -1) {
            DfSlayerROD.aaa(dfSlayerROE, 0, DfSlayerROD.aam(dfSlayerROE.asuo, dfSlayerROE.cpao, f, f2), f, f2, 0);
            return;
        }
        float[] fArray = this.cpae[n];
        int n3 = 0;
        while (n3 + 4 - 1 < fArray.length) {
            float f3 = DfSlayerROD.aam(dfSlayerROE.asuo, dfSlayerROE.cpao, fArray[n3], fArray[n3 + 1]) + DfSlayerROD.aam(fArray[n3 + 2], fArray[n3 + 3], f, f2);
            DfSlayerROD.aaa(dfSlayerROE, 0, f3, fArray[n3], fArray[n3 + 1], 1);
            n3 += 4;
        }
    }

    private static void aaa(DfSlayerROE dfSlayerROE, int n, float f, float f2, float f3, int n2) {
        if (dfSlayerROE.cpal && (n > dfSlayerROE.cpam || n == dfSlayerROE.cpam && f >= dfSlayerROE.gpi)) {
            return;
        }
        dfSlayerROE.cpal = true;
        dfSlayerROE.cpam = n;
        dfSlayerROE.gpi = f;
        dfSlayerROE.aisz = f2;
        dfSlayerROE.Z = f3;
        dfSlayerROE.cpak = n2;
    }

    private int aaa(DfSlayerROE dfSlayerROE) {
        float[] fArray = this.cpaf[dfSlayerROE.cpan];
        int n = -1;
        float f = Float.MAX_VALUE;
        int n2 = 0;
        while (n2 + 3 - 1 < fArray.length) {
            float f2 = fArray[n2] - dfSlayerROE.asuo;
            float f3 = fArray[n2 + 1] - dfSlayerROE.asup;
            float f4 = fArray[n2 + 2] - dfSlayerROE.cpao;
            float f5 = f2 * f2 + f3 * f3 + f4 * f4;
            if (f5 < f) {
                f = f5;
                n = n2;
            }
            n2 += 3;
        }
        return n;
    }

    private float[] fgv(int n) {
        int n2 = Arrays.binarySearch(this.cpag, n);
        return n2 < 0 ? null : this.cpah[n2];
    }

    private static float aam(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float)Math.sqrt(f5 * f5 + f6 * f6);
    }
}

