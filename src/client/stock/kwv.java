// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bson.Document;
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig;
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig$Tier;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class kwv {
    private static final String chia = "SFPlayerBestiaryManager";
    private static final long chib = 60000L;
    private static final long chid = 5000L;
    private final aiq chih;
    private final rfs chje;
    private final rfo chor;
    private final rfz chos = new rfz();
    final ConcurrentLinkedQueue chot = new ConcurrentLinkedQueue();
    private boolean chou = false;
    private long chsg = -60000L;
    private final rfp chve = new rfp(250L);
    private final List chvf = new ArrayList();
    private static final Map chvg = new ConcurrentHashMap();
    private boolean chws = false;
    private SFGUID chwt = null;
    private final List chwu = new ArrayList();
    private static final Map ciba = new ConcurrentHashMap();
    private static volatile SFBestiaryConfig cibs = null;
    private static final int[] cibu = new int[0];

    public kwv(aiq aiq2) {
        this.chih = aiq2;
        this.chje = new rfs(new kww(this));
        this.chor = new rfo(new kwx(this));
    }

    private static SFBestiaryConfig wbn() {
        return SFGamelogicInfo.yrk();
    }

    static int[] cia(String string) {
        SFBestiaryConfig sFBestiaryConfig = kwv.wbn();
        if (sFBestiaryConfig == null) {
            return null;
        }
        rfm rfm2 = sFBestiaryConfig.ciw(string);
        if (rfm2 == null) {
            return null;
        }
        return sFBestiaryConfig.aaa(kwv.aaa(rfm2));
    }

    static int[] cib(String string) {
        String string2;
        int[] nArray;
        SFBestiaryConfig sFBestiaryConfig = kwv.wbn();
        if (sFBestiaryConfig == null || string == null) {
            return null;
        }
        if (sFBestiaryConfig != cibs) {
            ciba.clear();
            cibs = sFBestiaryConfig;
        }
        if ((nArray = (int[])ciba.get(string2 = string.toLowerCase(Locale.ROOT))) == null) {
            rfm rfm2 = sFBestiaryConfig.ciw(string);
            nArray = rfm2 == null ? cibu : sFBestiaryConfig.aab(kwv.aaa(rfm2));
            ciba.put(string2, nArray);
        }
        return nArray == cibu ? null : nArray;
    }

    static SFBestiaryConfig$Tier aaa(rfm rfm2) {
        if (rfm2.cmmd != null) {
            return rfm2.cmmd;
        }
        int n = SFGamelogicInfo.sby().arm(rfm2.cmmb);
        if (n <= 0) {
            return SFBestiaryConfig$Tier.LOW;
        }
        return rgb.aaa(SFResourceConstants.ben(SFResourceConstants.bry(n)), SFResourceConstants.bsf(n), SFResourceConstants.bsw(n));
    }

    static String[] euk(int n) {
        String string;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ArrayList<String> arrayList = new ArrayList<String>();
        int n2 = n;
        while (n2 > 0 && (string = sFListItemTree.dww(n2)) != null) {
            arrayList.add(string);
            if (string.equalsIgnoreCase("r_Monsters")) break;
            n2 = sFListItemTree.dxi(n2);
        }
        Collections.reverse(arrayList);
        if (arrayList.size() < 3) {
            return new String[]{"", ""};
        }
        if (((String)arrayList.get(1)).equalsIgnoreCase("r_Wildlife")) {
            return new String[]{(String)arrayList.get(1), arrayList.size() > 3 ? (String)arrayList.get(2) : ""};
        }
        String string2 = (String)arrayList.get(2);
        string = arrayList.size() > 4 ? (String)arrayList.get(3) : "";
        return new String[]{string2, string};
    }

    public void eul(int n) {
        rft rft2;
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null || kwv.cia(string) == null) {
            return;
        }
        if (!this.chje.wpp()) {
            this.wju();
        }
        if ((rft2 = this.chje.cjb(string)) != null) {
            this.aif(Collections.singletonList(rft2));
        }
    }

    private void wju() {
        if (this.chws) {
            return;
        }
        this.chws = true;
        this.chih.vwk().wkj();
    }

    void abx(Map map2) {
        if (map2 == null) {
            this.chws = false;
            ArrayList arrayList = new ArrayList(this.chwu);
            this.chwu.clear();
            for (qec qec2 : arrayList) {
                this.chih.vwk().aaa(qec2.aej(), qec2.nhn, qec2.baad, new String[0], new ArrayList(), 0);
            }
            return;
        }
        List list = this.chje.ace(map2);
        ArrayList arrayList = new ArrayList(this.chwu);
        this.chwu.clear();
        for (qec qec3 : arrayList) {
            this.aac(qec3);
        }
        if (!list.isEmpty()) {
            this.aif(list);
        }
    }

    public void aaa(int n, SFGUID sFGUID, int n2, int n3, float f) {
        if (f == 0.0f || n2 <= 0) {
            return;
        }
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null || kwv.cib(string) == null) {
            return;
        }
        String string2 = kwv.eum(n2);
        if (!rfo.abm(string2, n3 == 352)) {
            return;
        }
        if (("MALEDICTION".equals(string2) || "MENTAL".equals(string2)) && !this.chve.aaa(sFGUID == null ? 0L : (long)sFGUID.hashCode(), n2, System.currentTimeMillis())) {
            return;
        }
        this.bbc(false);
        rfq rfq2 = this.chor.afg(string, string2);
        if (rfq2 != null) {
            this.aai(Collections.emptyList(), Collections.singletonList(rfq2));
        }
    }

    static String eum(int n) {
        String string = (String)chvg.get(n);
        if (string == null) {
            String string2;
            SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
            ArrayList<String> arrayList = new ArrayList<String>();
            int n2 = n;
            while (n2 > 0 && arrayList.size() < 32 && (string2 = sFListItemTree.dww(n2)) != null) {
                arrayList.add(string2);
                n2 = sFListItemTree.dxi(n2);
            }
            String string3 = rfk.aik(arrayList);
            string = string3 == null ? "" : string3;
            chvg.put(n, string);
        }
        return string.isEmpty() ? null : string;
    }

    public static boolean amo(int n, int n2) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        String string = sFListItemTree.dww(n);
        String string2 = sFListItemTree.dww(n2);
        SFBestiaryConfig sFBestiaryConfig = kwv.wbn();
        if (string == null || string2 == null || sFBestiaryConfig == null || sFBestiaryConfig.ciw(string) == null || sFBestiaryConfig.afd(string, string2)) {
            return false;
        }
        hzu hzu2 = hzu.daw(n);
        return hzu2 != null && hzu2.bafl.containsKey(n2);
    }

    public void abp(int n, int n2, int n3) {
        if (n3 <= 0 || !kwv.amo(n, n2)) {
            return;
        }
        this.bbc(false);
        hzu hzu2 = hzu.daw(n);
        this.chos.aab(SFGamelogicInfo.sby().dww(n), n2, (String)hzu2.bafl.get(n2), n3);
    }

    private String wjv() {
        return rgd.ewb(this.chih.getGUID().getObjectSpaceGUID());
    }

    private void bbc(boolean bl) {
        if (this.chor.dme() || this.chou) {
            return;
        }
        long l = System.currentTimeMillis();
        if (!bl && l - this.chsg < 60000L) {
            return;
        }
        this.chsg = l;
        this.chor.wpl();
        this.chou = rgd.aaa(this.wjv(), new kyw(this));
        if (!this.chou) {
            this.chor.wpm();
        }
    }

    void aab(Document document, boolean bl) {
        ArrayList arrayList;
        this.chou = false;
        if (bl) {
            this.chor.wpm();
        } else {
            arrayList = this.chor.acd(rgd.abo(document));
            this.chos.ach(rgd.abp(document));
            if (!arrayList.isEmpty()) {
                this.aai(Collections.emptyList(), arrayList);
            }
        }
        arrayList = new ArrayList(this.chvf);
        this.chvf.clear();
        for (Object[] objectArray : arrayList) {
            this.aad((qec)objectArray[0]);
        }
    }

    public void hkh() {
        if (!this.chor.dme() || !this.chos.dme() || !this.chor.vqk() && !this.chos.vqk()) {
            return;
        }
        rgd.aaa(this.wjv(), rgd.aah(this.chor.wpn(), this.chos.wpn()));
        this.chor.wpo();
        this.chos.wpo();
    }

    public void bgf() {
        Runnable runnable = (Runnable)this.chot.poll();
        while (runnable != null) {
            runnable.run();
            runnable = (Runnable)this.chot.poll();
        }
        if (!this.chvf.isEmpty()) {
            long l = System.currentTimeMillis();
            Iterator iterator = this.chvf.iterator();
            while (iterator.hasNext()) {
                Object[] objectArray = (Object[])iterator.next();
                if (l - (Long)objectArray[1] < 5000L) continue;
                iterator.remove();
                this.aad((qec)objectArray[0]);
            }
        }
    }

    public void aaa(qec qec2) {
        if (qec2.baad == 19) {
            this.chwt = qec2.aej();
        }
        if (!this.chje.wpp()) {
            this.chwu.add(qec2);
            this.wju();
            return;
        }
        this.aac(qec2);
    }

    private void aac(qec qec2) {
        if (this.chor.dme()) {
            this.aad(qec2);
            return;
        }
        this.bbc(true);
        if (this.chou) {
            this.chvf.add(new Object[]{qec2, System.currentTimeMillis()});
        } else {
            this.aad(qec2);
        }
    }

    private void aad(qec qec2) {
        if (qec2.baad == 20) {
            this.aae(qec2);
        } else {
            this.aaa(qec2.aej(), qec2.nhn, Collections.emptyList(), Collections.emptyList());
        }
    }

    private void aif(List list) {
        this.aai(list, Collections.emptyList());
    }

    private void aai(List list, List list2) {
        if (this.chwt != null) {
            this.aaa(this.chwt, 0, list, list2);
        }
    }

    private void aaa(SFGUID sFGUID, int n, List list, List list2) {
        Object object22;
        ArrayList arrayList22;
        SFBestiaryConfig sFBestiaryConfig = kwv.wbn();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (ArrayList arrayList22 : list) {
            hashMap.put(((rft)((Object)arrayList22)).cmmt, ((rft)((Object)arrayList22)).cmmv);
        }
        HashMap hashMap2 = new HashMap();
        for (Object object22 : list2) {
            String string = (String)hashMap2.get(((rfq)object22).cmmo);
            hashMap2.put(((rfq)object22).cmmo, (String)(string == null ? "" : string + ",") + ((rfq)object22).bvpk + ":" + ((rfq)object22).aamw);
        }
        arrayList22 = new ArrayList();
        object22 = new LinkedHashMap();
        int n2 = 0;
        if (sFBestiaryConfig != null) {
            for (rfm object3 : sFBestiaryConfig.wpe()) {
                int n3 = sFListItemTree.arm(object3.cmmb);
                if (n3 <= 0) continue;
                String[] stringArray = kwv.euk(n3);
                int[] nArray = (int[])object22.get(stringArray[0]);
                if (nArray == null) {
                    nArray = new int[2];
                    object22.put(stringArray[0], nArray);
                }
                nArray[1] = nArray[1] + 1;
                int n4 = this.chje.cja(object3.cmmb);
                if (n4 > 0) {
                    nArray[0] = nArray[0] + 1;
                }
                int[] nArray2 = sFBestiaryConfig.aaa(kwv.aaa(object3));
                String string = object3.cmmb.toLowerCase(Locale.ROOT);
                Integer n5 = (Integer)hashMap.get(string);
                String string2 = (String)hashMap2.get(string);
                int n6 = rgb.aal(n4, nArray2);
                kwv.aaa(arrayList22, "M", String.valueOf(n3), object3.cmmc, stringArray[0], stringArray[1], kwv.aaa(object3).name(), String.valueOf(n4), String.valueOf(n6), String.valueOf(rgb.aam(n4, nArray2)), n5 == null ? "0" : n5.toString(), rfx.acg(this.aad(n3, object3.cmmb, n6)), string2 == null ? "" : string2);
                ++n2;
            }
        }
        for (Map.Entry entry : object22.entrySet()) {
            kwv.aaa(arrayList22, "F", (String)entry.getKey(), "", (String)entry.getKey(), "", "", String.valueOf(((int[])entry.getValue())[0]), String.valueOf(((int[])entry.getValue())[1]), "", "0", "", "");
            ++n2;
        }
        this.chih.vwk().aaa(sFGUID, n, 19, kwv.wjw(), arrayList22, n2);
    }

    private void aae(qec qec2) {
        int n;
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        SFBestiaryConfig sFBestiaryConfig = kwv.wbn();
        int n3 = kwv.cbv(qec2.abls);
        String string = n3 > 0 ? SFGamelogicInfo.sby().dww(n3) : null;
        rfm rfm2 = sFBestiaryConfig != null && string != null ? sFBestiaryConfig.ciw(string) : null;
        int n4 = n = rfm2 != null ? this.chje.cja(string) : 0;
        if (rfm2 != null) {
            hzu hzu2;
            int[] nArray = sFBestiaryConfig.aaa(kwv.aaa(rfm2));
            int n5 = rgb.aal(n, nArray);
            kwv.aaa(arrayList, "resource", String.valueOf(n3));
            ++n2;
            kwv.aaa(arrayList, "kills", String.valueOf(n));
            ++n2;
            kwv.aaa(arrayList, "stage", String.valueOf(n5));
            ++n2;
            kwv.aaa(arrayList, "next", String.valueOf(rgb.aam(n, nArray)));
            ++n2;
            kwv.aaa(arrayList, "tier", kwv.aaa(rfm2).name());
            ++n2;
            kwv.aaa(arrayList, "thresholds", kwv.abk(nArray));
            ++n2;
            hzu hzu3 = hzu2 = n5 >= 2 ? hzu.daw(n3) : null;
            if (n5 >= 2) {
                kwv.aaa(arrayList, "health", String.valueOf(Math.round(SFResourceConstants.bry(n3))));
                ++n2;
                if (hzu2 != null) {
                    kwv.aaa(arrayList, "attacks", String.join((CharSequence)",", hzu2.baea));
                    ++n2;
                    kwv.aaa(arrayList, "abilities", String.join((CharSequence)",", hzu2.baeb));
                    ++n2;
                }
            }
            hzu hzu4 = hzu.daw(n3);
            Map map2 = this.aad(n3, string, n5);
            kwv.aaa(arrayList, "loot", kwv.aaa(map2.keySet()));
            ++n2;
            kwv.aaa(arrayList, "lootdetail", rfx.acf(map2));
            ++n2;
            if (hzu4 != null) {
                kwv.aaa(arrayList, "learned", rfv.aaa(rfk.aca(hzu4.badz), rfk.acb(hzu4.badz), this.chor.ciz(string), sFBestiaryConfig.aab(kwv.aaa(rfm2))));
                ++n2;
            }
        }
        this.chih.vwk().aaa(qec2.aej(), qec2.nhn, 20, new String[]{"key", "value"}, arrayList, n2);
    }

    private Map aad(int n, String string, int n2) {
        hzu hzu2 = hzu.daw(n);
        if (hzu2 == null) {
            return rfx.aag(new HashMap(), this.cic(string));
        }
        return rfx.aaa(rfx.aag(rfx.cje(rfx.aaf(hzu2.baec, n2)), this.cic(string)), hzu2.bafm);
    }

    private Map cic(String string) {
        hzu hzu2;
        HashMap<Integer, int[]> hashMap = new HashMap<Integer, int[]>();
        SFBestiaryConfig sFBestiaryConfig = kwv.wbn();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n = sFListItemTree.arm(string);
        hzu hzu3 = hzu2 = n > 0 ? hzu.daw(n) : null;
        if (sFBestiaryConfig == null || hzu2 == null) {
            return hashMap;
        }
        for (Map.Entry entry : rgd.aai(this.chos.cjf(string), hzu2.bafl).entrySet()) {
            String string2 = sFListItemTree.dww((Integer)entry.getKey());
            if (string2 == null || sFBestiaryConfig.afd(string, string2)) continue;
            hashMap.put((Integer)entry.getKey(), (int[])entry.getValue());
        }
        return hashMap;
    }

    private static String aaa(Iterable iterable) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Integer n : iterable) {
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ",").append(n);
        }
        return stringBuilder.toString();
    }

    private static String abk(int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nArray.length; ++i) {
            stringBuilder.append(i == 0 ? "" : ",").append(nArray[i]);
        }
        return stringBuilder.toString();
    }

    private static String[] wjw() {
        return new String[]{"kind", "key", "variant", "family", "subfamily", "tier", "kills", "stage", "next", "new", "loot", "learned"};
    }

    private static void aaa(List list, String ... stringArray) {
        for (String string : stringArray) {
            list.add(string == null ? "" : string);
        }
    }

    private static int cbv(String string) {
        try {
            return string == null ? -1 : Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }
}

