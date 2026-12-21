// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public final class rcq {
    private static rct[] clje = new rct[0];
    private static rct[] cmdy = new rct[0];
    public static final nfo cljf = new nfo();
    public static String cljg = "";

    private rcq() {
    }

    public static void aaa(rct[] rctArray, String string) {
        ArrayList<rct> arrayList = new ArrayList<rct>();
        ArrayList<rct> arrayList2 = new ArrayList<rct>();
        if (rctArray != null) {
            for (rct rct2 : rctArray) {
                if (rct2 == null) continue;
                if (rct2.ccrg == -3) {
                    arrayList2.add(rct2);
                    continue;
                }
                arrayList.add(rct2);
            }
        }
        clje = arrayList.toArray(new rct[arrayList.size()]);
        cmdy = arrayList2.toArray(new rct[arrayList2.size()]);
        cljg = string == null ? "" : string;
        cljf.say();
    }

    public static rct[] wft() {
        return (rct[])clje.clone();
    }

    public static rct cgq(String string) {
        string = rcv.cgv(string);
        for (rct rct2 : clje) {
            if (rct2 == null || !rct2.Name.equals(string)) continue;
            return rct2;
        }
        return null;
    }

    public static boolean cgr(String string) {
        rct rct2 = rcq.cgq(string);
        return rct2 != null && rct2.cljo;
    }

    public static int[] est(int n) {
        for (rct rct2 : clje) {
            if (rct2 == null || rct2.ccrg != 1 || rct2.cljk != n || !rct2.cljo || !rct2.Active) continue;
            return (int[])rct2.cljn.clone();
        }
        return new int[0];
    }

    public static int[] wmx() {
        return res.aab(clje);
    }

    public static rct[] evi(int n) {
        return res.aaa(clje, n);
    }

    public static rct evj(int n) {
        return res.aab(clje, n);
    }

    public static int[] wmy() {
        return res.aab(rcq.aaa(cmdy));
    }

    public static rct[] evk(int n) {
        rct[] rctArray = res.aaa(rcq.aaa(cmdy), n);
        ArrayList<rct> arrayList = new ArrayList<rct>();
        for (rct rct2 : rctArray) {
            for (rct rct3 : cmdy) {
                if (rct3.ID != rct2.ID) continue;
                arrayList.add(rct3);
            }
        }
        return arrayList.toArray(new rct[arrayList.size()]);
    }

    public static boolean wmz() {
        return rcq.wmx().length > 0 || rcq.wmy().length > 0;
    }

    private static rct[] aaa(rct[] rctArray) {
        rct[] rctArray2 = new rct[rctArray.length];
        for (int i = 0; i < rctArray.length; ++i) {
            rct rct2 = new rct();
            rct2.ID = rctArray[i].ID;
            rct2.ccrg = 3;
            rct2.cljk = rctArray[i].cljk;
            rct2.Name = rctArray[i].Name;
            rct2.cljl = rctArray[i].cljl;
            rct2.cljm = rctArray[i].cljm;
            rctArray2[i] = rct2;
        }
        return rctArray2;
    }
}

