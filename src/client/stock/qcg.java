// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;

public class qcg {
    public static final int cdou = 10;
    public static final int cdov = 5;
    public static final int clmr = 50;
    public static final int chls = 5;
    public static final int chlt = 2;
    public static final int cplr = 100;
    public static final int cpls = 2;
    public static final int cplt = 150;
    public static final int cplu = 10;
    public static final int cplv = 3;
    public static final float cplw = 0.5f;
    public static final float cplx = 0.75f;
    public static final float cply = 1.0f;
    public static final int cplz = 5;
    public static final int cpma = 7;
    public static final int cpmb = 3;
    public static final int cpmc = 50;
    public static final int cpmd = 3;
    public static final int cpme = 50;
    public static final int cpmf = 3;
    public static final int cpmg = 50;
    public static final int cdox = -1;
    private final List cdoy = new ArrayList();
    private final Map cdoz = new HashMap();
    private final Map cdpa = new HashMap();
    private final Map cdpb = new HashMap();
    private final Map cdpc = new HashMap();
    private final Map cdpd = new HashMap();
    private final Map cdpe = new HashMap();
    private final Map cdpf = new HashMap();
    private final List cdpg = new ArrayList();
    private final List cdph = new ArrayList();
    private final List cdpi = new ArrayList();
    private final List cdpj = new ArrayList();
    private final List cpmh = new ArrayList();
    private final Map cdpk = new HashMap();
    private boolean cdpl = true;
    private static final String[] cdpm = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};

    public static String can(String string) {
        if (string == null || string.length() == 0) {
            return null;
        }
        return "C:" + string;
    }

    public static String ego(int n) {
        if (n <= 0) {
            return null;
        }
        return "R:" + n;
    }

    public static boolean cao(String string) {
        return string != null && string.startsWith("R:");
    }

    public static boolean cap(String string) {
        return string != null && string.startsWith("C:");
    }

    public static String caq(String string) {
        return qcg.cap(string) ? string.substring(2) : null;
    }

    public static int car(String string) {
        if (!qcg.cao(string)) {
            return 0;
        }
        try {
            return Integer.parseInt(string.substring(2));
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    public static qcg aaa(SFTerritoryMapConfig sFTerritoryMapConfig) {
        qcg qcg2 = new qcg();
        if (sFTerritoryMapConfig == null) {
            return qcg2;
        }
        for (SFTerritoryGlyphDef sFTerritoryGlyphDef : sFTerritoryMapConfig.getAllGlyphs()) {
            if (sFTerritoryGlyphDef == null || sFTerritoryGlyphDef.TileCode == null) continue;
            qcg2.abe(sFTerritoryGlyphDef.TileCode, sFTerritoryGlyphDef.isLawful());
        }
        for (SFTerritoryGlyphDef sFTerritoryGlyphDef : sFTerritoryMapConfig.getAllGlyphs()) {
            if (sFTerritoryGlyphDef == null || sFTerritoryGlyphDef.TileCode == null) continue;
            for (String string : sFTerritoryMapConfig.getAdjacentGlyphs(sFTerritoryGlyphDef.TileCode)) {
                qcg2.addAdjacency(sFTerritoryGlyphDef.TileCode, string);
            }
        }
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                String string = sFTerritoryMapConfig.getOwningGlyphTileCode(j, i);
                if (string == null) continue;
                qcg2.adz(qcg.akq(j, i), string);
            }
        }
        for (SFTerritoryHoldingDef sFTerritoryHoldingDef : sFTerritoryMapConfig.getAllHoldings()) {
            if (sFTerritoryHoldingDef == null || sFTerritoryHoldingDef.Name == null) continue;
            qcg2.aaa(sFTerritoryHoldingDef.Name, sFTerritoryHoldingDef.Tile, sFTerritoryHoldingDef.Gateway, sFTerritoryHoldingDef.getKindOrDefault(), sFTerritoryHoldingDef.czj);
        }
        return qcg2;
    }

    public void abe(String string, boolean bl) {
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return;
        }
        if (!this.cdoz.containsKey(string2)) {
            this.cdoy.add(string2);
        }
        this.cdoz.put(string2, bl);
        this.cdpl = true;
    }

    public void addAdjacency(String string, String string2) {
        String string3 = qcg.normalizeTileCode(string);
        String string4 = qcg.normalizeTileCode(string2);
        if (string3 == null || string4 == null || string3.equals(string4)) {
            return;
        }
        this.ady(string3, string4);
        this.ady(string4, string3);
        this.cdpl = true;
    }

    private void ady(String string, String string2) {
        ArrayList<String> arrayList = (ArrayList<String>)this.cdpa.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList<String>();
            this.cdpa.put(string, arrayList);
        }
        if (!arrayList.contains(string2)) {
            arrayList.add(string2);
        }
    }

    public void adz(String string, String string2) {
        String string3 = qcg.normalizeTileCode(string);
        String string4 = qcg.normalizeTileCode(string2);
        if (string3 == null || string4 == null) {
            return;
        }
        this.cdpb.put(string3, string4);
    }

    public void aaa(String string, String string2, String string3, boolean bl, boolean bl2) {
        this.aaa(string, string2, string3, bl ? "city" : "hamlet", bl2);
    }

    public void aaa(String string, String string2, String string3, String string4, boolean bl) {
        if (string == null) {
            return;
        }
        this.cdpc.put(qcg.cbe(string), new qch(string, qcg.normalizeTileCode(string2), qcg.normalizeTileCode(string3), string4, bl));
        this.cdpl = true;
    }

    public void aea(String string, String string2) {
        String string3 = qcg.normalizeTileCode(string);
        if (string3 == null || !this.cdoz.containsKey(string3)) {
            return;
        }
        if (string2 == null) {
            this.cdpd.remove(string3);
        } else {
            this.cdpd.put(string3, string2);
        }
        this.cdpl = true;
    }

    public void aeb(String string, String string2) {
        if (string == null) {
            return;
        }
        String string3 = qcg.cbe(string);
        if (!this.cdpc.containsKey(string3)) {
            return;
        }
        if (string2 == null) {
            this.cdpe.remove(string3);
        } else {
            this.cdpe.put(string3, string2);
        }
        this.cdpl = true;
    }

    public String cas(String string) {
        String string2 = qcg.normalizeTileCode(string);
        return string2 == null ? null : (String)this.cdpd.get(string2);
    }

    public String cat(String string) {
        if (string == null) {
            return null;
        }
        return (String)this.cdpe.get(qcg.cbe(string));
    }

    public void urt() {
        if (!this.cdpl) {
            return;
        }
        this.uru();
    }

    public void uru() {
        Object object;
        Object object2;
        String string;
        Object object3;
        this.cdpf.clear();
        this.cdpg.clear();
        this.cdph.clear();
        this.cdpi.clear();
        this.cdpj.clear();
        this.cpmh.clear();
        this.cdpk.clear();
        for (int i = 0; i < this.cdoy.size(); ++i) {
            String object4 = (String)this.cdoy.get(i);
            if (this.cdpf.containsKey(object4)) continue;
            int n3 = this.cdpg.size();
            object3 = new ArrayList();
            string = (String)this.cdpd.get(object4);
            object2 = new LinkedList<String>();
            ((LinkedList)object2).add(object4);
            this.cdpf.put(object4, n3);
            object3.add(object4);
            while (!((AbstractCollection)object2).isEmpty()) {
                object = (String)((LinkedList)object2).removeFirst();
                List list = (List)this.cdpa.get(object);
                if (list == null) continue;
                for (int j = 0; j < list.size(); ++j) {
                    String string2 = (String)list.get(j);
                    if (this.cdpf.containsKey(string2) || !this.cdoz.containsKey(string2) || string == null || !string.equals(this.cdpd.get(string2))) continue;
                    this.cdpf.put(string2, n3);
                    object3.add(string2);
                    ((LinkedList)object2).addLast(string2);
                }
            }
            this.cdpg.add(object3);
            this.cdph.add(new ArrayList());
            this.cdpi.add(string);
            this.cdpj.add(0);
            this.cpmh.add(0);
        }
        for (Map.Entry entry : this.cdpc.entrySet()) {
            String string3 = (String)entry.getKey();
            object3 = (qch)entry.getValue();
            this.cdpk.put(string3, -1);
            string = (String)this.cdpe.get(string3);
            if (string == null || ((qch)object3).cdpp == null || (object2 = (String)this.cdpd.get(((qch)object3).cdpp)) == null || !((String)object2).equals(string) || (object = (Integer)this.cdpf.get(((qch)object3).cdpp)) == null) continue;
            ((List)this.cdph.get((Integer)object)).add(string3);
            this.cdpk.put(string3, object);
        }
        for (int i = 0; i < this.cdpg.size(); ++i) {
            int n;
            if (this.cdpi.get(i) == null) {
                this.cdpj.set(i, 0);
                this.cpmh.set(i, 0);
                continue;
            }
            int n2 = ((List)this.cdpg.get(i)).size();
            int n3 = 0;
            object3 = (List)this.cdph.get(i);
            for (n = 0; n < object3.size(); ++n) {
                n3 += ((qch)this.cdpc.get(object3.get(n))).ury();
            }
            n = 5 * n2 / 2 + n3;
            this.cdpj.set(i, qcg.fhx(n));
            this.cpmh.set(i, qcg.fhy(10 * n2 + n3));
        }
        this.cdpl = false;
    }

    public int urv() {
        return this.cdpg.size();
    }

    public int cau(String string) {
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return -1;
        }
        Integer n = (Integer)this.cdpf.get(string2);
        return n == null ? -1 : n;
    }

    public List egp(int n) {
        if (n < 0 || n >= this.cdpg.size()) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList((List)this.cdpg.get(n));
    }

    public List egq(int n) {
        if (n < 0 || n >= this.cdph.size()) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList((List)this.cdph.get(n));
    }

    public static int fhx(int n) {
        return qcg.api(n, 2);
    }

    public static int fhy(int n) {
        return qcg.api(n, 3);
    }

    private static int api(int n, int n2) {
        if (n <= 100) {
            return n;
        }
        int n3 = 100 + (n - 100) / n2;
        return n3 > 150 ? 150 : n3;
    }

    public int egr(int n) {
        if (n < 0 || n >= this.cdpj.size()) {
            return 0;
        }
        return (Integer)this.cdpj.get(n);
    }

    public int cav(String string) {
        return this.egr(this.cau(string));
    }

    public int fhz(int n) {
        if (n < 0 || n >= this.cpmh.size()) {
            return 0;
        }
        return (Integer)this.cpmh.get(n);
    }

    public int cnc(String string) {
        return this.fhz(this.cau(string));
    }

    public int cnd(String string) {
        if (string == null) {
            return 0;
        }
        Integer n = (Integer)this.cdpk.get(qcg.cbe(string));
        if (n == null) {
            return 0;
        }
        return this.fhz(n);
    }

    public int cab(String string) {
        String string2 = this.cax(string);
        return string2 == null ? 0 : this.cav(string2);
    }

    public int caa(String string) {
        if (string == null) {
            return 0;
        }
        Integer n = (Integer)this.cdpk.get(qcg.cbe(string));
        if (n == null) {
            return 0;
        }
        return this.egr(n);
    }

    public boolean caw(String string) {
        if (string == null) {
            return false;
        }
        Integer n = (Integer)this.cdpk.get(qcg.cbe(string));
        return n != null && n != -1;
    }

    public int cfk(String string) {
        if (string == null) {
            return -1;
        }
        Integer n = (Integer)this.cdpk.get(qcg.cbe(string));
        return n == null ? -1 : n;
    }

    public boolean aec(String string, String string2) {
        qch qch2 = this.cay(string2);
        if (qch2 == null) {
            return true;
        }
        if (qch2.cdpp == null) {
            return true;
        }
        if (string == null) {
            return false;
        }
        return string.equals(this.cdpd.get(qch2.cdpp));
    }

    public int aab(String string, String string2, List list) {
        String string3 = this.cax(string);
        if (string3 == null) {
            return 0;
        }
        int n = this.cav(string3);
        if (n == 0) {
            return 0;
        }
        String string4 = (String)this.cdpd.get(string3);
        if (string4 == null || string2 == null) {
            return 0;
        }
        if (string4.equals(string2)) {
            return n;
        }
        if (qcg.cao(string4) || qcg.cao(string2)) {
            return 0;
        }
        if (list != null && list.contains(string4)) {
            return n;
        }
        return 0;
    }

    public String cax(String string) {
        String string2 = qcg.normalizeTileCode(string);
        return string2 == null ? null : (String)this.cdpb.get(string2);
    }

    public qch cay(String string) {
        if (string == null) {
            return null;
        }
        return (qch)this.cdpc.get(qcg.cbe(string));
    }

    public String caz(String string) {
        qch qch2 = this.cay(string);
        return qch2 == null ? null : qch2.cdpp;
    }

    public boolean cba(String string) {
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return false;
        }
        Boolean bl = (Boolean)this.cdoz.get(string2);
        return bl != null && bl != false;
    }

    public boolean cbb(String string) {
        String string2 = qcg.normalizeTileCode(string);
        return string2 != null && this.cdoz.containsKey(string2);
    }

    public List urw() {
        return Collections.unmodifiableList(this.cdoy);
    }

    public Collection getAllHoldings() {
        return Collections.unmodifiableCollection(this.cdpc.values());
    }

    public int getGlyphCount() {
        return this.cdoy.size();
    }

    public int getHoldingCount() {
        return this.cdpc.size();
    }

    public int getOwnedTileCount() {
        return this.cdpb.size();
    }

    public int abf(String string, boolean bl) {
        if (string == null) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < this.cdoy.size(); ++i) {
            String string2 = (String)this.cdoy.get(i);
            if (!string.equals(this.cdpd.get(string2)) || bl && this.cba(string2)) continue;
            ++n;
        }
        return n;
    }

    public List urx() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < this.cdoy.size(); ++i) {
            String string = (String)this.cdpd.get(this.cdoy.get(i));
            if (string == null || arrayList.contains(string)) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static String akq(int n, int n2) {
        if (n < 0 || n >= cdpm.length) {
            return null;
        }
        if (n2 < 0 || n2 >= 32) {
            return null;
        }
        return cdpm[n] + (n2 + 1);
    }

    public static int cbc(String string) {
        int n;
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return -1;
        }
        for (n = 0; n < string2.length() && Character.isLetter(string2.charAt(n)); ++n) {
        }
        String string3 = string2.substring(0, n);
        for (int i = 0; i < cdpm.length; ++i) {
            if (!cdpm[i].equals(string3)) continue;
            return i;
        }
        return -1;
    }

    public static int cbd(String string) {
        int n;
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return -1;
        }
        for (n = 0; n < string2.length() && Character.isLetter(string2.charAt(n)); ++n) {
        }
        if (n >= string2.length()) {
            return -1;
        }
        try {
            int n2 = Integer.parseInt(string2.substring(n));
            return n2 < 1 || n2 > 32 ? -1 : n2 - 1;
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    public static String normalizeTileCode(String string) {
        int n;
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return null;
        }
        for (n = 0; n < string2.length() && Character.isLetter(string2.charAt(n)); ++n) {
        }
        if (n == 0 || n >= string2.length()) {
            return string2.toUpperCase(Locale.ROOT);
        }
        String string3 = string2.substring(0, n).toUpperCase(Locale.ROOT);
        String string4 = string2.substring(n);
        try {
            return string3 + Integer.parseInt(string4);
        }
        catch (NumberFormatException numberFormatException) {
            return string2.toUpperCase(Locale.ROOT);
        }
    }

    public static String cbe(String string) {
        if (string == null) {
            return null;
        }
        return string.trim().toLowerCase(Locale.ROOT);
    }
}

