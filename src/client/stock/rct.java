// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rct {
    public static final int clji = 1;
    public static final int cljj = 2;
    public static final int cmdz = 3;
    public static final int cmea = -3;
    public int ID;
    public int ccrg;
    public int cljk;
    public int glg;
    public String Name = "";
    public String cljl = "";
    public String cljm = "";
    public int[] cljn = new int[0];
    public boolean cljo;
    public boolean Active;

    public static int aad(int[] nArray, int n) {
        if (nArray == null || nArray.length % 2 != 0) {
            return n;
        }
        for (int i = 0; i < nArray.length; i += 2) {
            if (nArray[i] != n || nArray[i + 1] <= 0) continue;
            return nArray[i + 1];
        }
        return n;
    }
}

