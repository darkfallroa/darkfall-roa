// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public final class rod {
    public static final int cozs = 0;
    public static final int cozt = 1;
    public static final int cozu = 2;
    public static final int cozv = -1;
    private static final int cozw = 3;
    private static final int cozx = 4;
    private static final int cozy = 3;
    private static final int cozz = 0;
    private static final int cpaa = 1;
    public static final rod cpab = rod.aam("", 0.0f);
    private final float cpac;
    private final String[] aiqn;
    private final float[] cpad;
    private final float[][] cpae;
    private final float[][] cpaf;
    private final int[] cpag;
    private final float[][] cpah;
    public final int cpai;
    public final String cpaj;

    private rod(float f, String[] stringArray, float[] fArray, float[][] fArray2, float[][] fArray3, int[] nArray, float[][] fArray4, int n, String string) {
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

    public static rod aam(String string, float f) {
        Object object;
        Object object2;
        String[] stringArray = string == null || string.trim().length() == 0 ? new String[]{} : string.split(";");
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        ArrayList<Object> arrayList3 = new ArrayList<Object>();
        ArrayList<Object> arrayList4 = new ArrayList<Object>();
        int n = 0;
        Object object3 = null;
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i].trim();
            if (!string2.startsWith("@")) continue;
            object2 = rod.cmn(string2);
            if (object2 == null || arrayList.contains(string2.substring(1, string2.indexOf(124)).trim())) {
                ++n;
                object3 = object3 == null ? string2 : object3;
                continue;
            }
            arrayList.add(string2.substring(1, string2.indexOf(124)).trim());
            arrayList2.add(object2[0]);
            arrayList3.add(object2[1]);
            arrayList4.add(object2[2]);
        }
        TreeMap<Integer, float[]> treeMap = new TreeMap<Integer, float[]>();
        for (int i = 0; i < stringArray.length; ++i) {
            object2 = stringArray[i].trim();
            if (object2.length() == 0 || object2.startsWith("@")) continue;
            String[] stringArray2 = object2.split("\\|");
            object = new float[(stringArray2.length - 1) * 3];
            int n2 = 0;
            boolean bl = stringArray2.length < 2;
            int n3 = 0;
            try {
                n3 = Integer.parseInt(stringArray2[0].trim());
                for (int j = 1; j < stringArray2.length; ++j) {
                    int n4;
                    String[] stringArray3 = stringArray2[j].split(",");
                    int n5 = n4 = stringArray3.length == 3 ? arrayList.indexOf(stringArray3[2].trim()) : -1;
                    if (stringArray3.length < 2 || stringArray3.length > 3 || stringArray3.length == 3 && n4 == -1) {
                        bl = true;
                        continue;
                    }
                    object[n2++] = Float.parseFloat(stringArray3[0].trim());
                    object[n2++] = Float.parseFloat(stringArray3[1].trim());
                    object[n2++] = (float)n4;
                }
            }
            catch (NumberFormatException numberFormatException) {
                bl = true;
                n2 = 0;
            }
            if (bl || treeMap.containsKey(n3)) {
                ++n;
                Object object4 = object3 = object3 == null ? object2 : object3;
            }
            if (n2 <= 0 || treeMap.containsKey(n3)) continue;
            treeMap.put(n3, Arrays.copyOf((float[])object, n2));
        }
        int[] nArray = new int[treeMap.size()];
        object2 = new float[treeMap.size()][];
        int n6 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            nArray[n6] = (Integer)entry.getKey();
            object2[n6++] = (float[])entry.getValue();
        }
        object = new float[arrayList2.size() * 4];
        for (int i = 0; i < arrayList2.size(); ++i) {
            System.arraycopy(arrayList2.get(i), 0, object, i * 4, 4);
        }
        return new rod(f, arrayList.toArray(new String[arrayList.size()]), (float[])object, (float[][])arrayList3.toArray((T[])new float[arrayList3.size()][]), (float[][])arrayList4.toArray((T[])new float[arrayList4.size()][]), nArray, (float[][])object2, n, (String)object3);
    }

    private static float[][] cmn(String string) {
        String[] stringArray = string.split("\\|");
        if (stringArray.length < 2 || stringArray[0].trim().length() < 2) {
            return null;
        }
        try {
            float[] fArray = rod.aaa(stringArray[1].split(","), 0, 4);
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
                float[] fArray5 = stringArray2.length == 5 && "in".equals(stringArray2[0].trim()) ? rod.aaa(stringArray2, 1, 4) : (fArray4 = stringArray2.length == 4 && "out".equals(stringArray2[0].trim()) ? rod.aaa(stringArray2, 1, 3) : null);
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

    public void aaa(roe roe2, float f, float f2, float f3) {
        roe2.cpal = false;
        roe2.cpak = 0;
        roe2.cpam = Integer.MAX_VALUE;
        roe2.gpi = Float.MAX_VALUE;
        roe2.asuo = f;
        roe2.asup = f2;
        roe2.cpao = f3;
        roe2.cpan = this.abr(f, f2, f3);
    }

    public void aab(roe roe2, float f, float f2, float f3) {
        this.aaa(roe2, f, f3, this.abr(f, f2, f3));
    }

    public void aaa(roe roe2, int n) {
        float[] fArray = this.fgv(n);
        if (fArray == null) {
            return;
        }
        int n2 = 0;
        while (n2 + 2 < fArray.length) {
            this.aaa(roe2, fArray[n2], fArray[n2 + 1], (int)fArray[n2 + 2]);
            n2 += 3;
        }
    }

    private void aaa(roe roe2, float f, float f2, int n) {
        if (roe2.cpan != -1) {
            if (n == roe2.cpan) {
                rod.aaa(roe2, 0, rod.aam(roe2.asuo, roe2.cpao, f, f2), f, f2, 0);
                return;
            }
            int n2 = this.aaa(roe2);
            if (n2 >= 0) {
                float[] fArray = this.cpaf[roe2.cpan];
                rod.aaa(roe2, 1, rod.aam(roe2.asuo, roe2.cpao, fArray[n2], fArray[n2 + 2]), fArray[n2], fArray[n2 + 2], 2);
            }
            return;
        }
        if (n == -1) {
            rod.aaa(roe2, 0, rod.aam(roe2.asuo, roe2.cpao, f, f2), f, f2, 0);
            return;
        }
        float[] fArray = this.cpae[n];
        int n3 = 0;
        while (n3 + 4 - 1 < fArray.length) {
            float f3 = rod.aam(roe2.asuo, roe2.cpao, fArray[n3], fArray[n3 + 1]) + rod.aam(fArray[n3 + 2], fArray[n3 + 3], f, f2);
            rod.aaa(roe2, 0, f3, fArray[n3], fArray[n3 + 1], 1);
            n3 += 4;
        }
    }

    private static void aaa(roe roe2, int n, float f, float f2, float f3, int n2) {
        if (roe2.cpal && (n > roe2.cpam || n == roe2.cpam && f >= roe2.gpi)) {
            return;
        }
        roe2.cpal = true;
        roe2.cpam = n;
        roe2.gpi = f;
        roe2.aisz = f2;
        roe2.Z = f3;
        roe2.cpak = n2;
    }

    private int aaa(roe roe2) {
        float[] fArray = this.cpaf[roe2.cpan];
        int n = -1;
        float f = Float.MAX_VALUE;
        int n2 = 0;
        while (n2 + 3 - 1 < fArray.length) {
            float f2 = fArray[n2] - roe2.asuo;
            float f3 = fArray[n2 + 1] - roe2.asup;
            float f4 = fArray[n2 + 2] - roe2.cpao;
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

