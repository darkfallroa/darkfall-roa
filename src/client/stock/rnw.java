// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;

public final class rnw {
    public static final int coxn = 5;
    public static final int coxo = 30;
    public static final int coxp = 25;
    public static final float coxq = 3000.0f;
    public final long coxr;
    public final int coxs;
    public final int coxt;
    public final int coxu;
    public final String coxv;
    public final int coxw;
    private final int[] coxx;
    public static final int coxy = 64;
    public static final String coxz = "H";
    private static final long coya = -3335678366873096957L;

    public rnw(long l, int n, int n2, int n3) {
        this(l, n, n2, n3, "");
    }

    public rnw(long l, int n, int n2, int n3, String string) {
        this(l, n, n2, n3, string, 0, null);
    }

    public rnw(long l, int n, int n2, int n3, String string, int n4, int[] nArray) {
        this.coxr = l;
        this.coxs = n;
        this.coxt = n2;
        this.coxu = n3;
        this.coxv = string == null ? "" : string;
        this.coxx = nArray == null ? new int[]{} : (int[])nArray.clone();
        this.coxw = this.coxx.length == 0 ? 0 : n4;
    }

    public rnw cmf(String string) {
        return new rnw(this.coxr, this.coxs, this.coxt, this.coxu, string, this.coxw, this.coxx);
    }

    public rnw aaa(rnw rnw2) {
        if (rnw2 == null || rnw2.coxx.length == 0 || rnw2.coxw < this.coxs) {
            return this.coxx.length == 0 ? this : new rnw(this.coxr, this.coxs, this.coxt, this.coxu, this.coxv);
        }
        return new rnw(this.coxr, this.coxs, this.coxt, this.coxu, this.coxv, rnw2.coxw, rnw2.coxx);
    }

    public rnw aaj(int n, long l) {
        int[] nArray;
        int n2 = rnw.aff(l);
        int[] nArray2 = nArray = this.coxw == n2 ? this.coxx : new int[]{};
        if (rnw.aai(nArray, n)) {
            return this;
        }
        int n3 = Math.max(0, nArray.length + 1 - 64);
        int[] nArray3 = new int[nArray.length - n3 + 1];
        System.arraycopy(nArray, n3, nArray3, 0, nArray.length - n3);
        nArray3[nArray3.length - 1] = n;
        return new rnw(this.coxr, this.coxs, this.coxt, this.coxu, this.coxv, n2, nArray3);
    }

    public boolean aak(int n, long l) {
        return this.coxx.length > 0 && this.coxw == rnw.aff(l) && rnw.aai(this.coxx, n);
    }

    public int[] afd(long l) {
        return this.coxx.length > 0 && this.coxw == rnw.aff(l) ? (int[])this.coxx.clone() : new int[]{};
    }

    public static int afe(long l) {
        long l2 = ((long)rnw.aff(l) + 1L) * 30L * 60000L;
        return (int)Math.max(1L, (l2 - l + 59999L) / 60000L);
    }

    public String xhb() {
        String string = this.coxr + "|" + this.coxs + "|" + this.coxt + "|" + this.coxu;
        if (this.coxx.length > 0) {
            StringBuilder stringBuilder = new StringBuilder(coxz).append(this.coxw).append(':');
            for (int i = 0; i < this.coxx.length; ++i) {
                stringBuilder.append(i == 0 ? "" : ",").append(this.coxx[i]);
            }
            return string + "|" + String.valueOf(stringBuilder) + "|" + this.coxv;
        }
        return this.coxv.length() > 0 ? string + "|" + this.coxv : string;
    }

    public static rnw cmg(String string) {
        if (string == null || string.length() == 0) {
            return null;
        }
        String[] stringArray = string.split("\\|", -1);
        if (stringArray.length < 4 || stringArray.length > 6) {
            return null;
        }
        try {
            rnw rnw2 = new rnw(Long.parseLong(stringArray[0].trim()), Integer.parseInt(stringArray[1].trim()), Integer.parseInt(stringArray[2].trim()), Integer.parseInt(stringArray[3].trim()), stringArray.length == 4 ? "" : stringArray[stringArray.length - 1].trim());
            return stringArray.length == 6 ? rnw2.cmh(stringArray[4].trim()) : rnw2;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private rnw cmh(String string) {
        if (!string.startsWith(coxz)) {
            return this;
        }
        int n = string.indexOf(58);
        if (n < 0) {
            return this;
        }
        try {
            int n2 = Integer.parseInt(string.substring(coxz.length(), n).trim());
            String[] stringArray = string.substring(n + 1).split(",");
            int[] nArray = new int[]{};
            for (int i = 0; i < stringArray.length; ++i) {
                int n3;
                if (stringArray[i].trim().length() == 0 || rnw.aai(nArray, n3 = Integer.parseInt(stringArray[i].trim())) || nArray.length >= 64) continue;
                nArray = Arrays.copyOf(nArray, nArray.length + 1);
                nArray[nArray.length - 1] = n3;
            }
            return new rnw(this.coxr, this.coxs, this.coxt, this.coxu, this.coxv, n2, nArray);
        }
        catch (NumberFormatException numberFormatException) {
            return this;
        }
    }

    public static int aff(long l) {
        return (int)(l / 1800000L);
    }

    public long xhc() {
        return ((long)this.coxs + 1L) * 30L * 60000L;
    }

    public int xhd() {
        return this.coxt <= 0 ? 0 : 25 * this.coxt;
    }

    public int[] aaa(SFSlayerConfig sFSlayerConfig, int n) {
        if (this.coxv.length() == 0) {
            return new int[0];
        }
        return rnw.aaa(rnw.aaa(sFSlayerConfig, n, this.coxv), sFSlayerConfig, this.coxv);
    }

    public int[] aab(SFSlayerConfig sFSlayerConfig, int n) {
        int[] nArray = this.aaa(sFSlayerConfig, n);
        List list = rnw.aaa(sFSlayerConfig, n, null);
        for (int i = list.size() - 1; i >= 0; --i) {
            if (!rnw.aai(nArray, ((rof)list.get((int)i)).jrv)) continue;
            list.remove(i);
        }
        return rnw.aac(list, this.ada(n, null));
    }

    public boolean aaa(SFSlayerConfig sFSlayerConfig, int n, int n2) {
        return rnw.aai(this.aaa(sFSlayerConfig, n), n2) || this.aab(sFSlayerConfig, n, n2);
    }

    public boolean aab(SFSlayerConfig sFSlayerConfig, int n, int n2) {
        return rnw.aai(this.aab(sFSlayerConfig, n), n2);
    }

    public int aac(SFSlayerConfig sFSlayerConfig, int n, int n2) {
        rof rof2;
        rof rof3 = rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(n);
        if (rof2 == null || rof2.cpau == 0) {
            return 0;
        }
        return sFSlayerConfig.rollContractRarity(this.ffm(n), n2);
    }

    public double ffm(int n) {
        long l = this.coxr ^ 0xD1B54A32D192ED03L;
        l = (l + (long)this.coxs) * -7046029254386353131L;
        l = (l + (long)this.coxu) * -7046029254386353131L;
        l = (l + (long)n) * -7046029254386353131L;
        return (double)(rnw.add(l) >>> 11) * (double)1.110223E-16f;
    }

    private static long add(long l) {
        l = (l ^ l >>> 30) * -4658895280553007687L;
        l = (l ^ l >>> 27) * -7723592293110705685L;
        return l ^ l >>> 31;
    }

    private static int[] aac(List list, long l) {
        List list2 = new ArrayList(list);
        if (list2.size() > 5) {
            Collections.shuffle(list2, new Random(l));
            list2 = list2.subList(0, 5);
        }
        ArrayList<rof> arrayList = new ArrayList<rof>();
        for (int i = 0; i < list.size(); ++i) {
            if (!list2.contains(list.get(i))) continue;
            arrayList.add((rof)list.get(i));
        }
        int[] nArray = new int[arrayList.size()];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = ((rof)arrayList.get((int)i)).jrv;
        }
        return nArray;
    }

    private static int[] aaa(List list, SFSlayerConfig sFSlayerConfig, String string) {
        List list2 = new ArrayList(list);
        Collections.sort(list2, new rnx(sFSlayerConfig, string));
        if (list2.size() > 5) {
            list2 = list2.subList(0, 5);
        }
        ArrayList<rof> arrayList = new ArrayList<rof>();
        for (int i = 0; i < list.size(); ++i) {
            if (!list2.contains(list.get(i))) continue;
            arrayList.add((rof)list.get(i));
        }
        int[] nArray = new int[arrayList.size()];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = ((rof)arrayList.get((int)i)).jrv;
        }
        return nArray;
    }

    private static boolean aai(int[] nArray, int n) {
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != n) continue;
            return true;
        }
        return false;
    }

    public static List aaa(SFSlayerConfig sFSlayerConfig, int n, String string) {
        ArrayList<rof> arrayList = new ArrayList<rof>();
        rof[] rofArray = sFSlayerConfig == null ? null : sFSlayerConfig.getTasks();
        float f = string == null ? 0.0f : rnw.aab(sFSlayerConfig, n, string);
        for (int i = 0; rofArray != null && i < rofArray.length; ++i) {
            float f2;
            if (rofArray[i].cpau != n || !sFSlayerConfig.hasLiveQuarry(rofArray[i].jrv) || string != null && ((f2 = sFSlayerConfig.getCampDistance(string, rofArray[i].jrv)) < 0.0f || f2 > f)) continue;
            arrayList.add(rofArray[i]);
        }
        return arrayList;
    }

    public static float aab(SFSlayerConfig sFSlayerConfig, int n, String string) {
        ArrayList<Float> arrayList = new ArrayList<Float>();
        rof[] rofArray = sFSlayerConfig.getTasks();
        for (int i = 0; rofArray != null && i < rofArray.length; ++i) {
            float f;
            if (rofArray[i].cpau != n || !sFSlayerConfig.hasLiveQuarry(rofArray[i].jrv) || !((f = sFSlayerConfig.getCampDistance(string, rofArray[i].jrv)) >= 0.0f)) continue;
            arrayList.add(Float.valueOf(f));
        }
        Collections.sort(arrayList);
        if (arrayList.size() < 5) {
            return arrayList.isEmpty() ? 3000.0f : Math.max(3000.0f, ((Float)arrayList.get(arrayList.size() - 1)).floatValue());
        }
        return Math.max(3000.0f, ((Float)arrayList.get(4)).floatValue());
    }

    private long ada(int n, String string) {
        long l = this.coxr;
        l = l * -7046029254386353131L + (long)this.coxs;
        l = l * -7046029254386353131L + (long)this.coxu;
        l = l * -7046029254386353131L + (long)n;
        l = l * -7046029254386353131L + (long)(string == null ? 0 : string.hashCode());
        return l;
    }
}

