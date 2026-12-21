// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFTimeRangeConfig;

public final class dag {
    public static final int tbt = -1;
    private static final long tbu = 86400000L;
    private static final long tbv = 60000L;

    private dag() {
    }

    static int aaa(SFTimeRangeConfig sFTimeRangeConfig) {
        return sFTimeRangeConfig.getStartHour() * 60 + sFTimeRangeConfig.getStartMinute();
    }

    static int aab(SFTimeRangeConfig sFTimeRangeConfig) {
        return sFTimeRangeConfig.getEndHour() * 60 + sFTimeRangeConfig.getEndMinute();
    }

    static boolean aac(SFTimeRangeConfig sFTimeRangeConfig) {
        return dag.aab(sFTimeRangeConfig) <= dag.aaa(sFTimeRangeConfig);
    }

    static int aad(SFTimeRangeConfig sFTimeRangeConfig) {
        return dag.aab(sFTimeRangeConfig) - dag.aaa(sFTimeRangeConfig);
    }

    public static boolean aab(List list, int n, int n2) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        if (n <= 0) {
            return false;
        }
        if (n2 <= 0) {
            return false;
        }
        for (int i = 0; i < list.size(); ++i) {
            SFTimeRangeConfig sFTimeRangeConfig = (SFTimeRangeConfig)list.get(i);
            if (dag.aac(sFTimeRangeConfig)) {
                return false;
            }
            int n3 = dag.aad(sFTimeRangeConfig);
            if (n3 <= 0) {
                return false;
            }
            if (n3 % n == 0) continue;
            return false;
        }
        return true;
    }

    static List acs(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new dah());
        return arrayList;
    }

    static int aac(List list, int n) {
        int n2 = 0;
        for (int i = 0; i < list.size(); ++i) {
            n2 += dag.aad((SFTimeRangeConfig)list.get(i)) / n;
        }
        return n2;
    }

    public static int aaa(List list, int n, int n2, long l) {
        List list2 = dag.acs(list);
        int n3 = (int)(l % 86400000L / 60000L);
        long l2 = l / 86400000L;
        long l3 = dag.aac(list2, n);
        long l4 = 0L;
        for (int i = 0; i < list2.size(); ++i) {
            SFTimeRangeConfig sFTimeRangeConfig = (SFTimeRangeConfig)list2.get(i);
            int n4 = dag.aaa(sFTimeRangeConfig);
            int n5 = dag.aab(sFTimeRangeConfig);
            int n6 = (n5 - n4) / n;
            if (n3 >= n4 && n3 < n5) {
                int n7 = (n3 - n4) / n;
                long l5 = l2 * l3 + l4 + (long)n7;
                long l6 = (l5 + l2) % (long)n2;
                if (l6 < 0L) {
                    l6 += (long)n2;
                }
                return (int)l6;
            }
            l4 += (long)n6;
        }
        return -1;
    }

    public static long aaa(List list, int n, long l) {
        List list2 = dag.acs(list);
        int n2 = (int)(l % 86400000L / 60000L);
        long l2 = l % 60000L;
        for (int i = 0; i < list2.size(); ++i) {
            SFTimeRangeConfig sFTimeRangeConfig = (SFTimeRangeConfig)list2.get(i);
            int n3 = dag.aaa(sFTimeRangeConfig);
            int n4 = dag.aab(sFTimeRangeConfig);
            if (n2 < n3 || n2 >= n4) continue;
            int n5 = (n2 - n3) / n;
            int n6 = n3 + (n5 + 1) * n;
            long l3 = n6 - n2;
            return l3 * 60000L - l2;
        }
        return -1L;
    }

    public static long aaa(List list, int n, int n2, int n3, long l) {
        List list2 = dag.acs(list);
        long l2 = dag.aac(list2, n);
        if (l2 <= 0L) {
            return -1L;
        }
        boolean bl = dag.aaa(list, n, n2, l) == n3;
        long l3 = (long)n * 60000L;
        long l4 = l / 86400000L;
        long l5 = n2 + 2;
        long l6 = -1L;
        for (long i = l4; i < l4 + l5; ++i) {
            long l7 = 0L;
            for (int j = 0; j < list2.size(); ++j) {
                SFTimeRangeConfig sFTimeRangeConfig = (SFTimeRangeConfig)list2.get(j);
                int n4 = dag.aad(sFTimeRangeConfig) / n;
                long l8 = i * 86400000L + (long)dag.aaa(sFTimeRangeConfig) * 60000L;
                for (int k = 0; k < n4; ++k) {
                    boolean bl2;
                    long l9 = l8 + (long)k * l3;
                    long l10 = l9 + l3;
                    if (l10 <= l) continue;
                    long l11 = i * l2 + l7 + (long)k;
                    long l12 = (l11 + i) % (long)n2;
                    if (l12 < 0L) {
                        l12 += (long)n2;
                    }
                    boolean bl3 = l12 == (long)n3;
                    boolean bl4 = bl2 = l9 <= l;
                    if (bl) {
                        if (l6 < 0L) {
                            if (bl2 && bl3) {
                                l6 = l10;
                                continue;
                            }
                            return -1L;
                        }
                        if (bl3 && l9 == l6) {
                            l6 = l10;
                            continue;
                        }
                        return l6 - l;
                    }
                    if (bl2 || !bl3) continue;
                    return l9 - l;
                }
                l7 += (long)n4;
            }
        }
        if (bl && l6 >= 0L) {
            return l6 - l;
        }
        return -1L;
    }
}

