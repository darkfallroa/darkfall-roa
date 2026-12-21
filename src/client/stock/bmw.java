// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFTimeRangeConfig;

public class bmw
implements Comparable {
    private static final String lao = bmw.class.getSimpleName();
    private final Calendar lap;
    private final Calendar laq;

    public static bmw aab(int n, int n2, int n3, int n4) {
        Calendar calendar = ntt.ake(n, n2);
        Calendar calendar2 = ntt.ake(n3, n4);
        if (calendar2.before(calendar)) {
            calendar2.add(10, 24);
            Calendar calendar3 = ntt.aab(calendar);
            Calendar calendar4 = ntt.aab(calendar2);
            if (ntt.aaa(calendar3, calendar4)) {
                calendar = calendar3;
                calendar2 = calendar4;
            }
        }
        return new bmw(calendar, calendar2);
    }

    private bmw(Calendar calendar, Calendar calendar2) {
        this.lap = calendar;
        this.laq = calendar2;
    }

    public Calendar wqs() {
        return (Calendar)this.lap.clone();
    }

    public Calendar wqt() {
        return (Calendar)this.laq.clone();
    }

    public boolean ecn() {
        return ntt.aaa(this.lap, this.laq);
    }

    public boolean eco() {
        return ntt.sxb().compareTo(this.laq) >= 0;
    }

    public bmw ecp() {
        return new bmw(ntt.aaa(this.lap), ntt.aaa(this.laq));
    }

    public String toString() {
        return "SFTimeRange{StartTime=" + String.valueOf(this.lap.getTime()) + ", EndTime=" + String.valueOf(this.laq.getTime()) + "}";
    }

    public int aaa(bmw bmw2) {
        return this.lap.compareTo(bmw2.lap);
    }

    public int ecq() {
        return (int)ntt.aad(this.laq);
    }

    public int ecr() {
        return (int)ntt.aad(this.lap);
    }

    public int ecs() {
        return (int)(this.laq.getTimeInMillis() - this.lap.getTimeInMillis()) / 1000;
    }

    public long ect() {
        nhv.acv(lao, "getRandomTimeInMillisWithinRange(): Values: " + String.valueOf(this));
        long l = this.lap.getTimeInMillis();
        long l2 = this.laq.getTimeInMillis();
        int n = (int)(l2 - l);
        long l3 = niu.six().ajx(0, n);
        long l4 = l + l3;
        nhv.acv(lao, "getRandomTimeInMillisWithinRange(): Random value: " + l3 + ", result: " + l4);
        return l4;
    }

    public static List abm(List list) {
        ArrayList arrayList = ner.dwb(list.size() + 1);
        bmw bmw2 = null;
        for (SFTimeRangeConfig sFTimeRangeConfig : list) {
            bmw bmw3 = sFTimeRangeConfig.buildTimeRange();
            if (bmw3.eco()) {
                bmw3 = bmw3.ecp();
            } else if (bmw3.ecn()) {
                bmw2 = bmw3;
            }
            arrayList.add(bmw3);
        }
        if (bmw2 != null) {
            arrayList.add(bmw2.ecp());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int abn(List list) {
        int n = 0;
        for (SFTimeRangeConfig sFTimeRangeConfig : list) {
            n += sFTimeRangeConfig.buildTimeRange().ecs();
        }
        return n;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((bmw)object);
    }
}

