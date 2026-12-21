// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashSet;
import java.util.Set;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class amg {
    public static final int ewx = 64;
    public static final int ewy = 100000;
    public static final int ewz = 40;
    public static final float exa = 6.0f;
    public static final float exb = 0.0f;
    public static final float exc = 100.0f;
    public static final int exd = 16;

    private amg() {
    }

    public static cet aab(cet cet2) {
        int n;
        if (cet2 == null) {
            return null;
        }
        int n2 = cet2.getResourceType();
        if (n2 <= 0) {
            return null;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree != null && sFListItemTree.dxj(n2) == null) {
            nhv.aav(0, "SFLoadoutValidator", "sanitizeEntry() dropped unknown resourceType=" + n2);
            return null;
        }
        int n3 = cet2.byd();
        if (n3 <= 0) {
            return null;
        }
        if (n3 > 100000) {
            nhv.aav(0, "SFLoadoutValidator", "sanitizeEntry() clamped quantity " + n3 + " -> 100000 for resourceType=" + n2);
            n3 = 100000;
        }
        if ((n = cet2.ftb()) < 0) {
            n = 0;
        }
        cet cet3 = new cet(n2, n3, n);
        int n4 = amg.aio(cet2.ftc());
        cet3.bcw(n4);
        float[] fArray = amg.aab(cet2.ftd(), cet2.fte());
        cet3.aho(fArray[0]);
        cet3.ahp(fArray[1]);
        int n5 = -1;
        float f = 0.0f;
        float f2 = 0.0f;
        if (n4 > 0) {
            n5 = amg.aio(cet2.ftf());
            if (n5 == 0) {
                n5 = -1;
            }
            if (n5 == n4) {
                n5 = -1;
            }
            if (n5 > 0) {
                float[] fArray2 = amg.aab(cet2.ftg(), cet2.fth());
                f = fArray2[0];
                f2 = fArray2[1];
            }
        }
        cet3.bcx(n5);
        cet3.ahq(f);
        cet3.ahr(f2);
        float f3 = amg.abi(cet2.fti());
        float f4 = amg.abi(cet2.ftj());
        if (f3 > 0.0f && f4 > 0.0f && f3 > f4) {
            float f5 = f3;
            f3 = f4;
            f4 = f5;
        }
        cet3.ahs(f3);
        cet3.aht(f4);
        cet3.alq(cet2.ftk());
        return cet3;
    }

    private static int aio(int n) {
        return n < -1 ? -1 : n;
    }

    private static float[] aab(float f, float f2) {
        float f3 = amg.abh(f);
        float f4 = amg.abh(f2);
        if (f3 > 0.0f && f4 > 0.0f && f3 > f4) {
            float f5 = f3;
            f3 = f4;
            f4 = f5;
        }
        return new float[]{f3, f4};
    }

    private static float abh(float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            return 0.0f;
        }
        if (f > 6.0f) {
            return 6.0f;
        }
        return f;
    }

    private static float abi(float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            return 0.0f;
        }
        if (f > 100.0f) {
            return 100.0f;
        }
        return f;
    }

    public static cer aaa(cer cer2) {
        cet[] cetArray;
        if (cer2 == null) {
            return new cer();
        }
        cet[] cetArray2 = cer2.fsu();
        if (cetArray2 == null) {
            cetArray2 = new cet[]{};
        }
        int n = 0;
        int n2 = 0;
        cet[] cetArray3 = new cet[Math.min(cetArray2.length, 64)];
        int n3 = 0;
        for (int i = 0; i < cetArray2.length; ++i) {
            if (n3 >= 64) {
                n2 = cetArray2.length - i;
                break;
            }
            cet cet2 = amg.aab(cetArray2[i]);
            if (cet2 == null) {
                ++n;
                continue;
            }
            cetArray3[n3++] = cet2;
        }
        if (n3 == cetArray3.length) {
            cetArray = cetArray3;
        } else {
            cetArray = new cet[n3];
            System.arraycopy(cetArray3, 0, cetArray, 0, n3);
        }
        if (n > 0 || n2 > 0) {
            nhv.aav(0, "SFLoadoutValidator", "sanitizeDefinition() dropped=" + n + " truncated=" + n2 + " kept=" + n3);
        }
        return new cer(cetArray, cer2.fsw(), cer2.fsx(), cer2.fsy(), cer2.fsz());
    }

    public static fzw aaa(fzw fzw2) {
        if (fzw2 == null) {
            return null;
        }
        String string = amg.adw(fzw2.Name);
        if (string == null) {
            return null;
        }
        cer cer2 = amg.aaa(fzw2.aipi);
        if (cer2.isEmpty()) {
            return null;
        }
        fzw fzw3 = new fzw(string, cer2);
        fzw3.aipz = fzw2.aipz;
        fzw3.aiqa = fzw2.aiqa;
        return fzw3;
    }

    public static String adw(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return null;
        }
        if (string2.length() > 40) {
            string2 = string2.substring(0, 40);
        }
        return string2;
    }

    public static long[] aaa(long[] lArray, Set set2) {
        if (lArray == null || lArray.length == 0) {
            return new long[0];
        }
        LinkedHashSet<Long> linkedHashSet = new LinkedHashSet<Long>();
        for (int i = 0; i < lArray.length && linkedHashSet.size() < 16; ++i) {
            long l = lArray[i];
            if (l == 0L || set2 != null && set2.contains(l)) continue;
            linkedHashSet.add(l);
        }
        long[] lArray2 = new long[linkedHashSet.size()];
        int n = 0;
        for (Long l : linkedHashSet) {
            lArray2[n++] = l;
        }
        return lArray2;
    }
}

