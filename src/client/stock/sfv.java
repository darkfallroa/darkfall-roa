// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGamelogicInfo;

public class sfv {
    private static final long cvhl = 15000L;
    private static final long cvhm = 4000L;
    private final SFGuiManagerDarkfall cvhn;
    private final nfr cvho = new nfr();
    private final nfr cvhp = new nfr();
    private final Map cvhq = new LinkedHashMap();
    private final List cvhr = new ArrayList();
    private final Map cvhs = new HashMap();
    private boolean cvht = false;
    private boolean cvhu = false;
    private long cvhv = 0L;
    private final Map cvhw = new LinkedHashMap();
    private final Map cvhx = new LinkedHashMap();
    private long cvhy = 0L;
    private final ndq cvhz = new sfw(this);

    public sfv(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.cvhn = sFGuiManagerDarkfall;
    }

    public void dispose() {
        qdz qdz2 = qdz.uue();
        if (this.cvhu && qdz2 != null) {
            qdz2.uuf().aaa(false, this.cvhz);
        }
        this.cvhu = false;
    }

    public void bgf() {
        long l = System.currentTimeMillis();
        if (!this.cvhu) {
            qdz qdz2 = qdz.uue();
            if (qdz2 == null) {
                return;
            }
            qdz2.uuf().aaa(true, this.cvhz);
            this.cvhu = true;
        }
        if (!this.cvht && l - this.cvhv >= 15000L) {
            this.ykx();
        }
        if (!(this.cvhw.isEmpty() && this.cvhx.isEmpty() || l - this.cvhy < 4000L)) {
            this.yky();
        }
    }

    public void ykx() {
        if (this.cvhn.cedw == null) {
            return;
        }
        this.cvhv = System.currentTimeMillis();
        this.cvhn.cedw.aaj(19, 0, "");
    }

    public void fpx(int n) {
        if (this.cvhn.cedw != null) {
            this.cvhn.cedw.aaj(20, 0, String.valueOf(n));
        }
    }

    void aae(qdy qdy2) {
        boolean bl = !this.cvht;
        this.cvhq.clear();
        this.cvhr.clear();
        this.cvhs.clear();
        for (String[] stringArray : qdy2.ceat) {
            if (stringArray == null || stringArray.length < 11) continue;
            if ("M".equals(stringArray[0])) {
                int n;
                sfx sfx2 = new sfx(stringArray);
                if (sfx2.cvib <= 0) continue;
                this.cvhq.put(sfx2.cvib, sfx2);
                nlg nlg2 = SFResourceConstants.brs(sfx2.cvib);
                if (nlg2 != null) {
                    ArrayList<sfx> arrayList = (ArrayList<sfx>)this.cvhs.get(nlg2.fjh().toLowerCase());
                    if (arrayList == null) {
                        arrayList = new ArrayList<sfx>();
                        this.cvhs.put(nlg2.fjh().toLowerCase(), arrayList);
                    }
                    arrayList.add(sfx2);
                }
                if ((n = sfv.cbv(stringArray[9])) > 0 && !bl) {
                    this.arw(sfx2.cvib, n);
                }
                if (bl || stringArray.length <= 11 || stringArray[11].isEmpty()) continue;
                this.adl(sfx2.cvib, stringArray[11]);
                continue;
            }
            if (!"F".equals(stringArray[0])) continue;
            this.cvhr.add(new sfy(stringArray));
        }
        this.cvht = true;
        this.cvho.abt(this);
    }

    void aaf(qdy qdy2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (String[] stringArray : qdy2.ceat) {
            if (stringArray == null || stringArray.length < 2) continue;
            hashMap.put(stringArray[0], stringArray[1]);
        }
        this.cvhp.abt(hashMap);
    }

    private void arw(int n, int n2) {
        Integer n3;
        if (this.cvhw.isEmpty() && this.cvhx.isEmpty()) {
            this.cvhy = System.currentTimeMillis();
        }
        if ((n3 = (Integer)this.cvhw.get(n)) == null || n3 < n2) {
            this.cvhw.put(n, n2);
        }
    }

    private void adl(int n, String string) {
        if (this.cvhw.isEmpty() && this.cvhx.isEmpty()) {
            this.cvhy = System.currentTimeMillis();
        }
        String string2 = (String)this.cvhx.get(n);
        this.cvhx.put(n, string2 == null ? string : string2 + "," + string);
    }

    private String abc(Integer n) {
        sfx sfx2 = (sfx)this.cvhq.get(n);
        return sfx2 != null ? sfx2.displayName() : String.valueOf(n);
    }

    private void yky() {
        String string;
        String[] stringArray;
        HashSet hashSet = new HashSet(this.cvhw.keySet());
        hashSet.addAll(this.cvhx.keySet());
        String[] stringArray2 = stringArray = this.cvhx.isEmpty() ? new String[]{} : ((String)this.cvhx.values().iterator().next()).split(",");
        if (this.cvhw.size() == 1 && this.cvhx.isEmpty()) {
            Map.Entry entry = this.cvhw.entrySet().iterator().next();
            string = nfb.cyex.aad(new nly(this.abc((Integer)entry.getKey())), sfv.fpy((Integer)entry.getValue())).fjh();
        } else if (this.cvhw.isEmpty() && this.cvhx.size() == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            boolean bl = false;
            HashSet<String> hashSet2 = new HashSet<String>();
            for (String string2 : stringArray) {
                String[] stringArray3 = string2.split(":");
                bl |= stringArray3.length > 1 && "2".equals(stringArray3[1]);
                if (!hashSet2.add(stringArray3[0])) continue;
                stringBuilder.append(stringBuilder.length() == 0 ? "" : ", ").append(new nmc("bestiary_type_" + stringArray3[0].toLowerCase()).fjh());
            }
            nlg nlg2 = (bl ? nfb.cygd : nfb.cygc).aad(new nly(stringBuilder.toString()));
            string = nfb.cyex.aad(new nly(this.abc((Integer)this.cvhx.keySet().iterator().next())), nlg2).fjh();
        } else {
            string = nfb.cyey.aad(new nly(String.valueOf(hashSet.size()))).fjh();
        }
        this.cvhw.clear();
        this.cvhx.clear();
        qxs.cjxw.aam(string, "system", "milestone");
    }

    public static nlg fpy(int n) {
        switch (n) {
            case 1: {
                return nfb.cyet;
            }
            case 2: {
                return nfb.cyeu;
            }
        }
        return nfb.cyev;
    }

    public boolean ykz() {
        return this.cvht;
    }

    public List fst() {
        return Collections.unmodifiableList(new ArrayList(this.cvhq.values()));
    }

    public sfx fpz(int n) {
        return (sfx)this.cvhq.get(n);
    }

    public List cqs(String string) {
        List list = string == null ? null : (List)this.cvhs.get(string.toLowerCase());
        return list == null ? Collections.emptyList() : list;
    }

    public static String fqa(int n) {
        nlg nlg2 = SFResourceConstants.brs(n);
        return nlg2 != null ? nlg2.fjh() : String.valueOf(n);
    }

    public static boolean fqb(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        return string != null && string.toLowerCase().startsWith("r_recipes tier");
    }

    public static List aji(List list) {
        TreeSet<String> treeSet = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        for (sfx sfx2 : list) {
            for (Integer n : sfx2.cvii) {
                treeSet.add(sfv.fqa(n));
            }
        }
        return new ArrayList(treeSet);
    }

    public List yla() {
        return Collections.unmodifiableList(this.cvhr);
    }

    public nfr ylb() {
        return this.cvho;
    }

    public nfr ylc() {
        return this.cvhp;
    }

    static int cbv(String string) {
        try {
            return string == null || string.isEmpty() ? 0 : Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }
}

