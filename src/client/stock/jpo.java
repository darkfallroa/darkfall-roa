// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.darkfall.managers.SFManagerForParty$LinkRole;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class jpo {
    public static final nhw avjd = hhq.akxy;
    private final njj avje;
    private final SFManagerForCharacter avjf;
    final nfo avjg = new nfo();
    final nfo cvkp = new nfo();
    private final nfo chcb = new nfo();
    private final Map chcc = ner.rzk();
    public final ndf avjh = new jpp(this);
    public final ndf avji = new jpq(this);
    final List cvkq = new ArrayList();
    final List cvkr = new ArrayList();
    int cvks = 15;
    int cvkt = 0;
    int cvku = 1;
    int cvkv = 1;
    SFGUID cvkw = null;
    boolean cnry = false;
    int cnrz = 0;
    int cnsa = 0;
    String cnsb = "";
    public final ndf cvkx = new jpr(this);
    public final ndf avjj = new qqh(this);
    SFGUID avjk;
    final Map avjl = new HashMap();
    SFGUID fxu;
    SFGUID ckpp;
    final Map chcd = new HashMap();
    String cgvo;
    hry chce;
    int cgvp;
    private static final int chcf = 10000;
    private static final int chcg = 256;
    private static final List chch = new ArrayList();
    private static SFGUID cvky = null;
    static final String[] chci = new String[0];
    private static String[] chcj = chci;
    boolean cgvn;
    boolean cvkz;
    final Set cvla = new HashSet();
    List chck = Collections.emptyList();
    SFManagerForParty$LinkRole chcl = SFManagerForParty$LinkRole.NONE;
    private static final String chcm = "GUID:";
    static final SFColorRGBA chcn = new SFColorRGBA(new Color(255, 215, 0));
    int cvlb = 0;
    private long cvlc = 0L;
    boolean cnsh = false;
    final Set cvld = new HashSet();
    int cqxp = 0;
    final List cvle = new ArrayList();
    private int cnqd = 1;
    private Map cvlf = Collections.emptyMap();

    public final List ylr() {
        return Collections.unmodifiableList(this.cvkq);
    }

    public final void aaa(String[] stringArray, SFGUID[] sFGUIDArray, int[] nArray) {
        this.cvkq.clear();
        int n = stringArray == null ? 0 : stringArray.length;
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = sFGUIDArray != null && i < sFGUIDArray.length ? sFGUIDArray[i] : null;
            int n2 = nArray != null && i < nArray.length ? nArray[i] : 0;
            this.cvkq.add(new sgk(stringArray[i] == null ? "" : stringArray[i], sFGUID, n2));
        }
        this.avjg.say();
    }

    public final ndi yls() {
        return this.cvkp;
    }

    public final List ylt() {
        return Collections.unmodifiableList(this.cvkr);
    }

    public final int ylu() {
        return this.cvks;
    }

    public final int ylv() {
        return this.cvkt;
    }

    public final int ylw() {
        return this.cvku;
    }

    public final int ylx() {
        return this.cvkv;
    }

    public final SFGUID yly() {
        return this.cvkw;
    }

    public final boolean ylz() {
        return this.cnry;
    }

    public final int yma() {
        return this.cnrz;
    }

    public final int ymb() {
        return this.cnsa;
    }

    public final String ymc() {
        return this.cnsb;
    }

    private SFMessageBase fqd(int n) {
        SFMessageBase sFMessageBase = (SFMessageBase)this.avje.btqa.atl(n);
        sFMessageBase.bfa(this.avjf.eyp());
        sFMessageBase.aal(net.bpct);
        return sFMessageBase;
    }

    public final void aac(String string, int n, int n2, int n3, int n4) {
        if (this.avjf.eyp() == null) {
            return;
        }
        rsq rsq2 = (rsq)this.fqd(17976);
        rsq2.bntp = string;
        rsq2.cnra = n;
        rsq2.cnrb = n2;
        rsq2.atqs = n3;
        rsq2.cqws = n4;
        this.avje.btqb.aah(rsq2);
    }

    public final void bxz(SFGUID sFGUID) {
        if (sFGUID == null || this.avjf.eyp() == null) {
            return;
        }
        rsn rsn2 = (rsn)this.fqd(17972);
        rsn2.ajyf = 11;
        rsn2.jik = sFGUID;
        this.avje.btqb.aah(rsn2);
    }

    public final void ymd() {
        if (this.avjf.eyp() == null) {
            return;
        }
        rsn rsn2 = (rsn)this.fqd(17972);
        rsn2.ajyf = 2;
        this.avje.btqb.aah(rsn2);
    }

    public final void aaa(boolean bl, int n, int n2, String string) {
        if (this.avjf.eyp() == null) {
            return;
        }
        rss rss2 = (rss)this.fqd(17974);
        rss2.cqxb = bl;
        rss2.cnra = n;
        rss2.cnrb = n2;
        rss2.Description = string;
        this.avje.btqb.aah(rss2);
    }

    public final void aab(boolean bl, int n, int n2, String string) {
        this.cnry = bl;
        this.cnrz = n;
        this.cnsa = n2;
        this.cnsb = string == null ? "" : string;
        this.avjg.say();
    }

    static String aag(String[] stringArray, int n) {
        return stringArray != null && n < stringArray.length ? stringArray[n] : "";
    }

    static int aas(int[] nArray, int n) {
        return nArray != null && n < nArray.length ? nArray[n] : 0;
    }

    public jpo(njj njj2, SFManagerForCharacter sFManagerForCharacter) {
        this.avje = njj2;
        this.avjf = sFManagerForCharacter;
        assert (nfe.ahn(this.avjf));
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        assert (this.avjg.saz());
    }

    public final ndi vgp() {
        return this.chcb;
    }

    public final void ale(int n, int n2) {
        Integer n3 = (Integer)this.chcc.get(n);
        if (n3 != null && n3 == n2) {
            return;
        }
        this.chcc.put(n, n2);
        this.chcb.say();
    }

    public final int ekc(int n) {
        Integer n2 = (Integer)this.chcc.get(n);
        return n2 == null ? -1 : n2;
    }

    public final void abq(Set set2) {
        this.chcc.keySet().retainAll(set2);
    }

    public final ndi omt() {
        return this.avjg;
    }

    public final boolean omu() {
        return this.avjk != null;
    }

    public final Map omv() {
        return Collections.unmodifiableMap(this.avjl);
    }

    public final List vgq() {
        ArrayList arrayList = new ArrayList(this.avjl.values());
        Collections.sort(arrayList, new qqk(this.fxu));
        return arrayList;
    }

    public final SFGUID wbl() {
        return this.ckpp;
    }

    boolean aab(cqk cqk2) {
        return this.ckpp != null && cqk2 != null && this.ckpp.equals(cqk2.eiy);
    }

    boolean aaa(cqk cqk2) {
        return this.fxu != null && cqk2 != null && this.fxu.equals(cqk2.eiy);
    }

    public final SFGUID vgr() {
        return this.fxu;
    }

    public final boolean yme() {
        SFGUID sFGUID = this.vgs();
        return this.omu() && this.fxu != null && sFGUID != null && this.fxu.equals(sFGUID);
    }

    public final SFGUID vgs() {
        return this.avjf.aumn;
    }

    public final boolean bya(SFGUID sFGUID) {
        return sFGUID != null && this.cvle.contains(sFGUID);
    }

    public final List ymf() {
        return new ArrayList(this.cvle);
    }

    public final void ymg() {
        if (net.bpgc == null) {
            return;
        }
        rst rst2 = (rst)this.avje.btqa.atl(17978);
        rst2.bfa(net.bpgc);
        rst2.ajyf = 3;
        this.avje.btqb.aah(rst2);
    }

    public final int ymh() {
        if (this.cnsh || this.cvlb <= 0) {
            return 0;
        }
        long l = (System.currentTimeMillis() - this.cvlc) / 1000L;
        return (int)Math.max(0L, (long)this.cvlb - l);
    }

    public final boolean ymi() {
        return this.cnsh;
    }

    public final boolean byb(SFGUID sFGUID) {
        return sFGUID != null && this.cvld.contains(sFGUID);
    }

    public final int ymj() {
        return this.cvld.size();
    }

    public final int ymk() {
        return this.cqxp;
    }

    public final void aaa(int n, boolean bl, SFGUID[] sFGUIDArray, int n2, SFGUID[] sFGUIDArray2) {
        this.cvle.clear();
        if (sFGUIDArray2 != null) {
            for (SFGUID sFGUID : sFGUIDArray2) {
                if (sFGUID == null) continue;
                this.cvle.add(sFGUID);
            }
        }
        this.cvlb = n;
        this.cvlc = System.currentTimeMillis();
        this.cnsh = bl;
        this.cvld.clear();
        if (sFGUIDArray != null) {
            for (SFGUID sFGUID : sFGUIDArray) {
                if (sFGUID == null) continue;
                this.cvld.add(sFGUID);
            }
        }
        this.cqxp = n2;
        this.avjg.say();
    }

    public final void fqe(int n) {
        if (net.bpgc == null) {
            return;
        }
        rst rst2 = (rst)this.avje.btqa.atl(17978);
        rst2.bfa(net.bpgc);
        rst2.ajyf = 1;
        rst2.gbz = n;
        this.avje.btqb.aah(rst2);
    }

    public final Integer bqn(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (Integer)this.chcd.get(sFGUID);
    }

    public final String vgt() {
        return this.cgvo;
    }

    public final hry vgu() {
        return this.chce;
    }

    public final int vgv() {
        return this.cgvp;
    }

    public final boolean vgw() {
        return this.cgvn;
    }

    public final int yml() {
        return this.avjl.size();
    }

    public final List vgx() {
        return Collections.unmodifiableList(chch);
    }

    public final List vgy() {
        return this.chck;
    }

    public final boolean vgz() {
        return this.chcl == SFManagerForParty$LinkRole.COMMANDER;
    }

    public final boolean vha() {
        return this.chcl == SFManagerForParty$LinkRole.LIEUTENANT;
    }

    public final void bto(boolean bl) {
        if (net.bpgc == null) {
            return;
        }
        qph qph2 = (qph)this.avje.btqa.atl(17959);
        qph2.bfa(net.bpgc);
        qph2.Enabled = bl;
        this.avje.btqb.aah(qph2);
    }

    public final void acc(String string, int n) {
        if (string == null) {
            return;
        }
        if (net.bpgc == null) {
            return;
        }
        qpa qpa2 = (qpa)this.avje.btqa.atl(17957);
        qpa2.bfa(net.bpgc);
        qpa2.axzb = string;
        qpa2.gjm = n;
        this.avje.btqb.aah(qpa2);
    }

    public final void vhb() {
        if (net.bpgc == null) {
            return;
        }
        qpa qpa2 = (qpa)this.avje.btqa.atl(17957);
        qpa2.bfa(net.bpgc);
        this.avje.btqb.aah(qpa2);
    }

    public final void vhc() {
        this.buv(false);
    }

    public final void fqf(int n) {
        this.cnqd = n;
        this.buv(false);
    }

    public final void buv(boolean bl) {
        if (net.bpgc == null) {
            return;
        }
        qpk qpk2 = (qpk)this.avje.btqa.atl(17955);
        qpk2.bfa(net.bpgc);
        qpk2.citu = bl;
        qpk2.cqxk = bl ? 2 : this.cnqd;
        this.cnqd = 1;
        this.avje.btqb.aah(qpk2);
    }

    public final void bqo(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (net.bpgc == null) {
            return;
        }
        qpj qpj2 = (qpj)this.avje.btqa.atl(17954);
        qpj2.bfa(net.bpgc);
        qpj2.cgxp = sFGUID;
        this.avje.btqb.aah(qpj2);
    }

    public void bkr(SFGUID sFGUID) {
        if (this.avjk != null) {
            return;
        }
        this.avjk = sFGUID;
        if (!sFGUID.equals(cvky)) {
            chch.clear();
            chcj = chci;
            cvky = sFGUID;
            List list = sgt.cqw(jpo.byc(sFGUID));
            if (list != null) {
                chch.addAll(list);
            }
        }
        this.avjg.say();
    }

    public final void acd(String string, int n) {
        this.cgvo = string;
        this.chce = this.cdw(string);
        this.cgvp = n;
        this.chcd.clear();
        this.avjg.say();
    }

    public final void bsu(SFGUID sFGUID) {
        if (nle.aaj(this.ckpp, sFGUID)) {
            return;
        }
        this.ckpp = sFGUID;
        int n = 0;
        for (hue hue2 : this.avjl.values()) {
            boolean bl = this.ckpp != null && this.ckpp.equals(hue2.moa());
            hue2.buw(bl);
            if (!bl) continue;
            ++n;
        }
        this.avjg.say();
    }

    public final void acp(Map map2) {
        this.cvlf = map2 == null ? Collections.emptyMap() : map2;
    }

    public final boolean ymm() {
        SFGUID sFGUID = this.vgs();
        return sFGUID != null && this.cvlf.containsKey(sFGUID);
    }

    public final int aae(hue hue2) {
        if (hue2 == null || hue2.moa() == null) {
            return 0;
        }
        Integer n = (Integer)this.cvlf.get(hue2.moa());
        return n == null ? 0 : n;
    }

    public final void aaa(int n, SFGUID sFGUID, String string, String string2, String[] stringArray, int n2) {
        String string3 = string == null ? "" : string;
        int n3 = n2 < 1 ? 1 : n2;
        chch.add(new qqj(n, sFGUID, string3, string2, this.acl(stringArray), System.currentTimeMillis(), n3, switch (n) {
            case 0 -> string3 + " looted " + (string2 == null ? "an item" : string2) + (String)(n3 > 1 ? " x" + n3 : "");
            case 1 -> string3 + " joined the party";
            case 2 -> string3 + " left the party";
            case 3 -> string3 + " won " + (string2 == null ? "the roll" : string2) + " (" + n3 + ")";
            case 4 -> string3 + " tied for " + (string2 == null ? "the roll" : string2) + " (" + n3 + ")";
            case 5 -> "No one rolled for " + (string2 == null ? "the item" : string2);
            default -> string3 + " (unknown party log event)";
        }));
        if (chch.size() > 10256) {
            chch.subList(0, 256).clear();
        }
        if (n == 0 && cvky != null) {
            sgt.aae(jpo.byc(cvky), chch);
        }
        this.avjg.say();
    }

    private String[] acl(String[] stringArray) {
        if (stringArray == null || stringArray.length == 0) {
            return chci;
        }
        if (Arrays.equals(stringArray, chcj)) {
            return chcj;
        }
        chcj = (String[])stringArray.clone();
        return chcj;
    }

    private static String byc(SFGUID sFGUID) {
        return Long.toString(sFGUID.getGUID());
    }

    public final qyr ymn() {
        qyr qyr2 = new qyr();
        int n = chch.size();
        for (int i = 0; i < n; ++i) {
            String[] stringArray;
            qqj qqj2 = (qqj)chch.get(i);
            if (qqj2.chcv != 0) continue;
            if (qqj2.chcz == null || qqj2.chcz.length == 0) {
                String[] stringArray2 = new String[1];
                stringArray = stringArray2;
                stringArray2[0] = qqj2.chcx;
            } else {
                stringArray = qqj2.chcz;
            }
            String[] stringArray3 = stringArray;
            qyr2.aaa(qqj2.chcy == null ? "an item" : qqj2.chcy, qqj2.chdb, stringArray3);
        }
        return qyr2;
    }

    public final List vhd() {
        int n;
        qyr qyr2 = this.ymn();
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (Object object : qyr2.wlq()) {
            Object object2 = new ArrayList();
            n = 0;
            for (String string : qyr2.wlr()) {
                int n2 = qyr2.aew((String)object, string);
                if (n2 <= 0) continue;
                n += n2;
                object2.add("    " + string + (String)(n2 > 1 ? " x" + n2 : ""));
            }
            arrayList.add((String)object + " (" + n + ")");
            arrayList.addAll((Collection<Object>)object2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object object2 : qyr2.wlr()) {
            n = qyr2.cif((String)object2);
            if (n <= 0) continue;
            arrayList2.add("    " + (String)object2 + (String)(n > 1 ? " x" + n : ""));
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(nfb.cyct.fjh());
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public final void btp(boolean bl) {
        if (this.cgvn == bl) {
            return;
        }
        this.cgvn = bl;
        this.avjg.say();
    }

    public final boolean ymo() {
        return this.cvkz;
    }

    public final boolean aaf(hue hue2) {
        return this.cvkz && hue2 != null && hue2.moa() != null && this.cvla.contains(hue2.moa().getObjectSpaceGUID());
    }

    public final boolean ymp() {
        SFGUID sFGUID = this.vgs();
        return this.cvkz && sFGUID != null && this.cvla.contains(sFGUID.getObjectSpaceGUID());
    }

    public final void fqg(int n) {
        if (net.bpgc == null) {
            return;
        }
        rsv rsv2 = (rsv)this.avje.btqa.atl(17969);
        rsv2.bfa(net.bpgc);
        rsv2.ajyf = n;
        this.avje.btqb.aah(rsv2);
    }

    public final void aac(boolean bl, int[] nArray) {
        this.cvkz = bl;
        this.cvla.clear();
        if (nArray != null) {
            for (int i = 0; i < nArray.length; ++i) {
                this.cvla.add(nArray[i]);
            }
        }
        this.ymq();
        this.avjg.say();
    }

    void ymq() {
        Object object;
        boolean bl = this.ymp();
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        SFGUID sFGUID = this.vgs();
        if (bl) {
            object = this.avjl.values().iterator();
            while (object.hasNext()) {
                hue hue2 = (hue)object.next();
                if (hue2 == null || hue2.moa() == null || sFGUID != null && hue2.moa().getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID() || !this.aaf(hue2)) continue;
                arrayList.add(hue2.moa().getObjectSpaceGUID());
            }
        }
        object = new int[arrayList.size()];
        for (int i = 0; i < ((Object)object).length; ++i) {
            object[i] = (Integer)arrayList.get(i);
        }
        aku.bgw().aab(bl, (int[])object);
    }

    public final void aaa(String[] stringArray, int[] nArray, SFGUID[] sFGUIDArray, boolean[] blArray, int[] nArray2, SFGUID sFGUID) {
        int n = stringArray == null ? 0 : stringArray.length;
        ArrayList<qqi> arrayList = new ArrayList<qqi>(n);
        qqi qqi2 = null;
        for (int i = 0; i < n; ++i) {
            String string = stringArray[i] == null ? "" : stringArray[i];
            SFGUID sFGUID2 = sFGUIDArray != null && i < sFGUIDArray.length ? sFGUIDArray[i] : null;
            int n2 = nArray != null && i < nArray.length ? nArray[i] : 0;
            boolean bl = blArray != null && i < blArray.length && blArray[i];
            int n3 = nArray2 != null && i < nArray2.length ? nArray2[i] : 0;
            boolean bl2 = sFGUID2 != null && sFGUID != null && sFGUID2.equalsWithoutNodeID(sFGUID);
            qqi qqi3 = new qqi(sFGUID2, string, n2, bl, n3, bl2);
            if (bl2) {
                qqi2 = qqi3;
            }
            arrayList.add(qqi3);
        }
        Collections.sort(arrayList, new sgj(this));
        this.chck = Collections.unmodifiableList(arrayList);
        this.chcl = arrayList.isEmpty() ? SFManagerForParty$LinkRole.NONE : (qqi2 != null ? (qqi2.chcs ? SFManagerForParty$LinkRole.COMMANDER : SFManagerForParty$LinkRole.LIEUTENANT) : SFManagerForParty$LinkRole.LIEUTENANT);
        this.avjg.say();
    }

    public final void bqp(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (net.bpgc == null) {
            return;
        }
        qpm qpm2 = (qpm)this.avje.btqa.atl(17965);
        qpm2.bfa(net.bpgc);
        qpm2.cgxr = chcm + sFGUID.toString();
        this.avje.btqb.aah(qpm2);
    }

    private hry cdw(String string) {
        if (string == null) {
            return null;
        }
        int n = SFGamelogicInfo.sby().arm(string);
        if (n == -1) {
            return null;
        }
        return hry.cxk(n);
    }

    private void bal(boolean bl) {
        this.avje.btpz.aab(bl, gfp.class, this.avjh);
        this.avje.btpz.aab(bl, gfv.class, this.avjj);
        this.avje.btpz.aab(bl, rsr.class, this.cvkx);
        this.avje.btpz.aab(bl, ggr.class, this.avji);
    }
}

