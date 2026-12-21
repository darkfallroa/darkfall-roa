// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hzl
extends kub {
    private final ndk apgc = new hzm(this);
    private final ndk apgd = new hzn(this);
    private final ndk apge = new hzo(this);
    private final ndk apgf = new hzp(this);
    private final ndk apgg = new hzq(this);
    SFListItemTree sin = SFGamelogicInfo.sby();
    private static final SFSize apgh = new SFSize(0, 4);
    private static final int apgi = 450;
    private static final int csxj = 26;
    private static final int csxk = 40;
    kgb csxl;
    private kuh csxm;
    String awba = "";
    private final ndk csxn = new hzr(this);
    private final ArrayList apgj = new ArrayList();
    private static final HashSet csxo = new HashSet<String>(Arrays.asList("r_cooked cod", "r_smoked bass", "r_smoked salmon", "r_tasty herring", "r_fried lobster", "r_berry oatmeal", "r_cod stew", "r_bass stew", "r_sausage omelette", "r_blueberry cobbler", "r_apple pie", "r_berry pie", "r_wildberry pie", "r_shortcake", "r_cod sushi", "r_herring sushi", "r_salmon sushi", "r_bass sushi", "r_trout sushi", "r_swordfish sushi", "r_lobster pasta", "r_dough", "r_batter", "r_broth", "r_pie crust", "r_squid", "r_beef broth", "r_vegetable broth", "r_fish cooked"));
    private final kuh apgk;
    private final SFControlButton apgl;
    private final kvo apgm;
    private final boolean apgn = true;
    final lez apgo;
    lez apgp = null;
    boolean Initialized;
    private kdw apbi;
    private final lev apgq;
    private final jaf apgr;
    private final ikj apgs;
    private final nky apgt = new nky();
    private leg apgu;

    private boolean aau(hry hry2) {
        String string;
        if (this.awba.length() == 0) {
            return true;
        }
        if (hry2 == null) {
            return false;
        }
        nlg nlg2 = hry2.miq();
        String string2 = string = nlg2 == null ? null : nlg2.fjh();
        if (string != null && string.toLowerCase().indexOf(this.awba) >= 0) {
            return true;
        }
        String string3 = hry2.mip();
        return string3 != null && string3.toLowerCase().indexOf(this.awba) >= 0;
    }

    public hzl(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        int n = hzl.apgh.W;
        int n2 = hzl.apgh.H;
        jal jal2 = new jal(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awuc, jze.awqk);
        this.apgs = new ikj(sFGuiDarkfall.axav, sFGuiDarkfall.axad, jal2, sFGuiDarkfall.awyx);
        this.csxm = new kuh((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(sFSize.W, 26 + 2 * hzl.apgh.H), sFGuiDarkfall.axar);
        this.aal((SFComponent)this.csxm);
        this.csxl = new kgb(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(sFSize.W - 1 - 2 * hzl.apgh.W, 26));
        this.csxl.aaj((nlg)new nly("Search items"));
        this.aal((SFComponent)this.csxl);
        n2 += 26 + hzl.apgh.H;
        this.apgq = new lev(this.axfv, null, new SFPoint(n, 0), SFSize.btwg, this.apgs.aqqj);
        n2 += this.apgq.ovu();
        n2 += hzl.apgh.H;
        this.apgr = new jaf((SFGuiDarkfall)((Object)this.axfv), null, SFPoint.ZERO, SFSize.btwg, this.apgs.aqqk, this.apgt);
        this.apgq.pvk().ouf().aaa((laz)this.apgr);
        this.aac(0, 0, (SFComponent)this.apgq);
        this.aar((SFComponent)this.apgq);
        this.apgm = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.amrg);
        this.aal(this.apgm);
        this.apgk = new kuh((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, this.ovu() - 40), new SFSize(sFSize.W - 1 - 2 * hzl.apgh.W, 40), sFGuiDarkfall.axar);
        this.aal((SFComponent)this.apgk);
        this.apgl = new lfp((kbr)((Object)sFGuiDarkfall), null, new SFPoint(338, 4), new SFSize(120, 32), SFControlButton.Mode.Click, sFGuiDarkfall.awyx, "Equip Item");
        this.apgl.pti().aaa(true, (ndm)this.apgc);
        this.apgl.bga(true);
        this.apgk.aal((SFComponent)this.apgl);
        this.apgo = new lez((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, 4), new SFSize(215, 15), sFGuiDarkfall.awys, "In Container");
        this.apgo.pti().aaa(true, (ndm)new hzs(this));
        this.apgk.aal((SFComponent)this.apgo);
        this.apgp = new lez((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, 25), new SFSize(215, 15), sFGuiDarkfall.awys, "Entire Group");
        this.apgp.pti().aaa(true, (ndm)new rxk(this));
        this.apgk.aal((SFComponent)this.apgp);
        n = 220;
        n2 = 8;
        this.apgu = new hzt(this, this.axfv, null, new SFPoint(n + 58, n2), new SFSize(54, 31), sFGuiDarkfall.axbz, 1.0, 100000.0, 1.0, 0, 1.0);
        this.apgk.aal((SFComponent)this.apgu);
    }

    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        Collection collection = this.mty();
        this.apgj.clear();
        for (hrv hrv2 : collection) {
            if (!(hrv2 instanceof hsc)) continue;
            this.apgj.add(hrv2.aobs);
        }
        this.mrg();
        this.mtv();
        this.bal(true);
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.apgj.clear();
        this.Initialized = false;
    }

    void mrg() {
        int n;
        int n2 = n = this.csxl == null ? 0 : 26 + 2 * hzl.apgh.H;
        if (this.csxl != null) {
            this.csxl.ahl(hzl.apgh.W, hzl.apgh.H);
            this.csxl.ahm(Math.max(1, this.ovt() - 1 - 2 * hzl.apgh.W), 26);
        }
        if (this.csxm != null) {
            this.csxm.ahm(this.ovt(), n);
        }
        int n3 = this.ovu() - 40 - n;
        this.apgq.ahm(this.ovt(), n3);
        this.apgq.ddv(n);
        int n4 = this.apgq.pvk().ouf().otl().W;
        if (n4 < 450) {
            n4 = 450;
        }
        n4 = Math.min(n4, 450);
        this.apgr.dau(n4);
        this.apgk.ddv(this.ovu() - 40);
    }

    void mtv() {
        int n;
        csxo.clear();
        this.apgt.slr();
        int[] nArray = new int[]{SFResourceConstants.aql((String)"r_Items"), SFResourceConstants.aql((String)"r_Store Items")};
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (n = 0; n < nArray.length; ++n) {
            hashSet.add(nArray[n]);
        }
        n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            ngx ngx2;
            hry hry2;
            if (nArray[i] <= 0 || this.apgt.abz((Object)(hry2 = hry.cxk((int)(ngx2 = sFListItemTree.dxj(nArray[i])).getType())))) continue;
            n += this.aaa(this.apgt, sFListItemTree, hry2, null, hashSet);
        }
        this.apgt.aaa(null, (Comparator)hry.aoci, true);
        this.apgr.asze.pwj();
    }

    private int aaa(nky nky2, SFListItemTree sFListItemTree, hry hry2, hry hry3, HashSet hashSet) {
        if (hry3 != null && hashSet != null && hashSet.contains(hry2.Type)) {
            return 0;
        }
        if (hry2.miv() == null) {
            if (this.apgj.isEmpty()) {
                // empty if block
            }
            if (!this.apgj.contains(hry2)) {
                return 0;
            }
            String string = SFGamelogicInfo.sby().dww(hry2.Type);
            if (string != null && csxo.contains(string.toLowerCase())) {
                return 0;
            }
            if (!this.aau(hry2)) {
                return 0;
            }
            nky2.aaa((Object)hry2, (Object)hry3, null);
            return 1;
        }
        nky2.aaa((Object)hry2, (Object)hry3, null);
        int n = 0;
        for (hry hry4 = (hry)hry2.miv(); hry4 != null; hry4 = (hry)hry4.miw()) {
            n += this.aaa(nky2, sFListItemTree, hry4, hry2, hashSet);
        }
        if (n == 0) {
            nky2.acc((Object)hry2);
        }
        return n;
    }

    hsc mtw() {
        hry hry2 = (hry)this.apgr.prk();
        if (hry2 == null) {
            return null;
        }
        if (!this.apgt.aca((Object)hry2)) {
            return null;
        }
        hsc hsc2 = this.aac(hry2);
        if (hsc2 == null) {
            return null;
        }
        return hsc2;
    }

    private final hsc aac(hry hry2) {
        for (Map.Entry entry : this.sin.sgf().entrySet()) {
            ngx ngx2 = (ngx)entry.getValue();
            if (ngx2.getType() != hry2.Type) continue;
            hry hry3 = hry.cxk((int)ngx2.getType());
            return (hsc)hry3.aaa(null, SFGUID.DUMMY_GUID);
        }
        return null;
    }

    void mtx() {
        hsc hsc2 = this.mtw();
        this.apgl.bga(hsc2 == null);
    }

    void aai(hrv hrv2) {
        String string;
        int n;
        int n2 = (int)this.apgu.pvh().oub();
        String string2 = "equip";
        if (this.apgo.ptk()) {
            string2 = "equip_container";
        }
        String string3 = this.sin.dww(hrv2.aobs.Type);
        if (this.apgp != null && this.apgp.ptk() && (n = this.sin.dxi(hrv2.aobs.Type)) > 0 && (string = this.sin.dww(n)) != null && !string.equals("")) {
            string3 = string;
        }
        hzl.routeTokenEquip(((SFGuiDarkfall)((Object)this.axfv)).mfz(), string2 + " '" + string3 + ":" + n2 + "'", null, "");
    }

    private Collection mty() {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.sin.sgf().entrySet()) {
            ngx ngx2 = (ngx)entry.getValue();
            hry hry2 = hry.cxk((int)ngx2.getType());
            arrayList.add(hry2.aaa(null, SFGUID.DUMMY_GUID));
        }
        return arrayList;
    }

    private void bal(boolean bl) {
        this.apgr.ouz().aaa(bl, (ndm)this.apgf);
        this.apgr.prj().aaa(bl, (ndm)this.apgg);
        this.apgr.bavg.pbq().aaa(bl, (ndm)this.apge);
        this.apgq.pvk().ouf().otk().aaa(bl, (ndm)this.apgd);
        if (this.csxl != null) {
            this.csxl.pen().aaa(bl, (ndm)this.csxn);
        }
    }

    static String tokenGrant(String string, String string2) {
        if (string == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("equip(?:_container)? '(r_character alteration token|r_name change token):([0-9]+)'", 2).matcher(string);
        if (!matcher.matches()) {
            return null;
        }
        if (!matcher.group(2).equals("1") || string2 == null || !string2.matches("[A-Za-z0-9]+ [A-Za-z0-9]+")) {
            return "";
        }
        return "say !give \"" + matcher.group(1).toLowerCase(Locale.ROOT) + "\" " + string2;
    }

    public static void routeTokenEquip(SFGuiManagerDarkfall sFGuiManagerDarkfall, String string, String string2, String string3) {
        String string4 = sFGuiManagerDarkfall.aofz == null ? null : sFGuiManagerDarkfall.aofz.obq();
        String string5 = hzl.tokenGrant(string, string4);
        if (string5 == null) {
            sFGuiManagerDarkfall.aad(string, string2, string3);
        } else if (string5.isEmpty()) {
            sFGuiManagerDarkfall.aaa(new nlg[]{new nly("Select one character token at a time.")}, SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        } else {
            sFGuiManagerDarkfall.aad(string5, null, "");
        }
    }
}

