// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public final class rqo {
    public static final String cpyt = "glyph_name";
    public static final String cpyu = "rune_phase";
    public static final String cpyv = "rune_phase_left_ms";
    public static final String cpyw = "rune_regroup_left_ms";
    public static final String cpyx = "rune_overtime_used_ms";
    public static final String cpyy = "rune_protection_ends_at";
    public static final String cpyz = "saved_at";
    public static final String cpza = "rune_last_result";
    public static final String cpzb = "rune_stability";
    public static final String cpzc = "rune_min_stability";
    public static final String cpzd = "rune_altars_taken";
    public static final String cpze = "rune_overcharge_paid_at";
    public static final String cpzf = "rune_nearing_fired";
    public static final String cpzg = "rune_owner";
    public static final String cpzh = "rune_declarer";
    public static final String cpzi = "rune_side_keys";
    public static final String cpzj = "rune_side_names";
    public static final String cpzk = "rune_altar_holders";
    public static final String cpzl = "rune_altar_challengers";
    public static final String cpzm = "rune_altar_progress";

    private rqo() {
    }

    public static Document aaa(rqq rqq2, String string) {
        rqq rqq3 = rqq2 == null ? new rqq() : rqq2;
        Document document = new Document();
        document.append(cpyt, (Object)(string == null ? "" : string.trim()));
        document.append(cpyu, (Object)rqq3.cqal);
        document.append(cpyv, (Object)rqq3.cqam);
        document.append(cpyw, (Object)rqq3.cqan);
        document.append(cpyx, (Object)rqq3.cqao);
        document.append(cpyy, (Object)rqq3.cqap);
        document.append(cpyz, (Object)rqq3.cqaq);
        document.append(cpza, (Object)rqq3.cqar);
        document.append(cpzb, (Object)rqq3.cqas);
        document.append(cpzc, (Object)rqq3.cqat);
        document.append(cpzd, (Object)rqq3.cqau);
        document.append(cpze, (Object)rqq3.cqav);
        document.append(cpzf, (Object)rqq3.cqaw);
        document.append(cpzg, (Object)rqq3.cqax);
        document.append(cpzh, (Object)rqq3.cqay);
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        int n = rqq3.cqaz == null ? 0 : rqq3.cqaz.length;
        for (int i = 0; i < n; ++i) {
            arrayList.add(rqq3.cqaz[i]);
            String string2 = rqq3.cqba != null && i < rqq3.cqba.length ? rqq3.cqba[i] : null;
            arrayList2.add(string2 == null ? "" : string2);
        }
        document.append(cpzi, arrayList);
        document.append(cpzj, arrayList2);
        document.append(cpzk, (Object)rqo.acp(rqq3.cqbb));
        document.append(cpzl, (Object)rqo.acp(rqq3.cqbc));
        ArrayList<Double> arrayList3 = new ArrayList<Double>();
        for (int i = 0; i < 3; ++i) {
            arrayList3.add(rqq3.cqbd != null && i < rqq3.cqbd.length ? rqq3.cqbd[i] : 0.0);
        }
        document.append(cpzm, arrayList3);
        return document;
    }

    private static List acp(String[] stringArray) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < 3; ++i) {
            arrayList.add(stringArray != null && i < stringArray.length ? stringArray[i] : null);
        }
        return arrayList;
    }

    public static rqq abr(Document document) {
        List list;
        rqq rqq2 = new rqq();
        if (document == null) {
            return rqq2;
        }
        rqq2.cqal = rqo.aaf(document.get((Object)cpyu), rqq2.cqal);
        rqq2.cqam = rqo.aab(document.get((Object)cpyv), rqq2.cqam);
        rqq2.cqan = rqo.aab(document.get((Object)cpyw), rqq2.cqan);
        rqq2.cqao = rqo.aab(document.get((Object)cpyx), rqq2.cqao);
        rqq2.cqap = rqo.aab(document.get((Object)cpyy), rqq2.cqap);
        rqq2.cqaq = rqo.aab(document.get((Object)cpyz), rqq2.cqaq);
        rqq2.cqar = rqo.aaf(document.get((Object)cpza), rqq2.cqar);
        rqq2.cqas = rqo.aaa(document.get((Object)cpzb), rqq2.cqas);
        rqq2.cqat = rqo.aaa(document.get((Object)cpzc), rqq2.cqat);
        rqq2.cqau = rqo.aaf(document.get((Object)cpzd), rqq2.cqau);
        rqq2.cqav = rqo.aab(document.get((Object)cpze), rqq2.cqav);
        Object object = document.get((Object)cpzf);
        rqq2.cqaw = object instanceof Boolean && (Boolean)object != false;
        rqq2.cqax = rqo.afj(document.get((Object)cpzg));
        rqq2.cqay = rqo.afj(document.get((Object)cpzh));
        List list2 = rqo.afk(document.get((Object)cpzi));
        List list3 = rqo.afk(document.get((Object)cpzj));
        rqq2.cqaz = new String[list2.size()];
        rqq2.cqba = new String[list2.size()];
        for (int i = 0; i < list2.size(); ++i) {
            rqq2.cqaz[i] = rqo.afj(list2.get(i));
            list = i < list3.size() ? rqo.afj(list3.get(i)) : null;
            rqq2.cqba[i] = list == null ? "" : list;
        }
        List list4 = rqo.afk(document.get((Object)cpzk));
        list = rqo.afk(document.get((Object)cpzl));
        List list5 = rqo.afk(document.get((Object)cpzm));
        rqq2.cqbb = new String[3];
        rqq2.cqbc = new String[3];
        rqq2.cqbd = new double[3];
        for (int i = 0; i < 3; ++i) {
            rqq2.cqbb[i] = i < list4.size() ? rqo.afj(list4.get(i)) : null;
            rqq2.cqbc[i] = i < list.size() ? rqo.afj(list.get(i)) : null;
            rqq2.cqbd[i] = i < list5.size() ? rqo.aaa(list5.get(i), 0.0) : 0.0;
        }
        return rqq2;
    }

    private static int aaf(Object object, int n) {
        return object instanceof Number ? ((Number)object).intValue() : n;
    }

    private static long aab(Object object, long l) {
        return object instanceof Number ? ((Number)object).longValue() : l;
    }

    private static double aaa(Object object, double d) {
        return object instanceof Number ? ((Number)object).doubleValue() : d;
    }

    private static String afj(Object object) {
        return object instanceof String ? (String)object : null;
    }

    private static List afk(Object object) {
        return object instanceof List ? (List)object : new ArrayList();
    }
}

