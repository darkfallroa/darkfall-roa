// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.abilities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFAbilityEntry$Kind;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel$ListMode;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel$SortColumn;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class SFComponentAbilitiesListPanel
extends kay {
    private static final int cfdc = 40;
    private static final int cfdd = 32;
    private static final int cfde = 4;
    private static final int cfdf = 54;
    private static final int cfdg = 20;
    private static final int cfdh = 74;
    private static final int cfdi = 28;
    private static final SFColorRGBA cfdj = sjj.cwby;
    private static final double cfdk = 0.24;
    private static final double cfdl = 0.19;
    private static final double cfdm = 0.21;
    private static final int cssw = 500;
    private static final int cssx = 380;
    private static final int cssy = 260;
    private static final int cssz = 24;
    private static final int csta = 48;
    private static final String cstb = "...";
    private qjf cstc;
    private final List cstd = new ArrayList();
    private final Map cste = new HashMap();
    public boolean cstf;
    private final ndk cstg = new qip(this);
    private static final nkh cfdn = new nkh(16, 16, "gui/locked_recipe.dds", true, true);
    private static final nkh cfdo = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private static final SFColorRGBA cfdp = sjj.cwck;
    public static final SFColorRGBA cfdq = sjj.cwcl;
    private static final SFColorRGBA cfdr = sjj.cwcw;
    private static final SFColorRGBA cjzf = new SFColorRGBA(0.05f, 0.05f, 0.06f, 0.55f);
    private final lev cfds;
    private final laz cfdt;
    private final kwy cfdu;
    private final kwy cfdv;
    private final kwy cfdw;
    private final kwy cfdx;
    private final kwy cfdy;
    private final kvo cfdz;
    private final SFComponentText cfea;
    private lfr cjzg;
    private SFAbilityEntry cjzh;
    private final ndk cjzi = new qix(this);
    private final SFComponentText cfeb;
    private final SFComponentText cfec;
    private final SFComponentText cfed;
    private final kvo cfee;
    private final SFComponentText cfef;
    private final SFComponentText cfeg;
    private final SFComponentText cfeh;
    private final SFComponentText cfei;
    private final List aqgg = new ArrayList();
    private final List cfej = new ArrayList();
    public final List cfek = new ArrayList();
    private final List cfel = new ArrayList();
    private final Map cito = new HashMap();
    private final Map citp = new HashMap();
    public SFComponentAbilitiesListPanel$ListMode cfem = SFComponentAbilitiesListPanel$ListMode.ABILITIES;
    private List cfen = new ArrayList();
    private List cfeo = new ArrayList();
    private SFComponentAbilitiesListPanel$SortColumn cfep = SFComponentAbilitiesListPanel$SortColumn.REQUIREMENT;
    private boolean bxmv = true;
    public hsa cfeq;
    public int cfer = -1;
    private ndq cfes;
    private ndq cfet;
    private final qil cfeu;
    private final qjl cfev;
    public ndk cfew;
    private qjm cfex;
    private final lfq cfey;
    private kvo csth;
    private SFComponentText csti;
    private SFComponentText cstj;
    private static final int cstk = 128;
    private static final String cstl = "Choose a category from the list to view available skills and details.";
    public final List cstm = new ArrayList();
    public Set cstn = new HashSet();
    public boolean csto;
    public final Map cstp = new HashMap();
    public final ndk cstq = new qiu(this);
    private String cstr = "";
    private String csts = "";
    private final ndk cjzj = new rwz(this);

    public SFComponentAbilitiesListPanel(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lew lew2, kwy kwy2, kwy kwy3, lfq lfq2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cfdu = kwy2;
        this.cfdv = kwy3;
        this.cfey = lfq2;
        kbp kbp2 = kwy2.bapz;
        this.cfdw = new kxa(new kbp(kbp2.axka, kbp2.axkb + 4, kbp2.axkc, kbp2.axkd), SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cfdx = new kxa(kbp2, cfdj, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cfdy = new kxa(new kbp(kbp2.axka, kbp2.axkb + 4, kbp2.axkc, kbp2.axkd), SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cfdz = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, 3), new SFSize(28, 28), nkh.btxu);
        this.aal(this.cfdz);
        int n = 36;
        this.cfea = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(sFSize.W - n - 110, 24), this.cfdw, "");
        this.aal(this.cfea);
        this.cjzg = new lfr((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(74, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ckiq.fjh());
        this.cjzg.bew(true);
        this.aal(this.cjzg);
        this.cfeb = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFSize.W - 110 - 4, 0), new SFSize(110, 14), this.cfdx, "");
        this.aal(this.cfeb);
        this.cfec = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFSize.W - 110 - 4, 14), new SFSize(110, 20), this.cfdy, "");
        this.aal(this.cfec);
        this.cfed = new SFComponentText(sFGuiDarkfall, null, new SFPoint(4, 34), new SFSize(sFSize.W - 8, 16), this.cfdv, "");
        this.aal(this.cfed);
        this.cfee = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, 52), new SFSize(sFSize.W - 8, 1), sFGuiDarkfall.annr.awhl);
        this.cfee.abi((float)(sFSize.W - 8) / 32.0f, 0.03125f);
        this.cfee.abw(sjj.cwbu);
        this.aal(this.cfee);
        this.cfef = this.aaa(sFGuiDarkfall, "Abilities List Column Name", 0, 0, SFComponentAbilitiesListPanel$SortColumn.NAME);
        this.cfeg = this.aaa(sFGuiDarkfall, "Abilities List Column Level", 0, 0, SFComponentAbilitiesListPanel$SortColumn.LEVEL);
        this.cfeh = this.aaa(sFGuiDarkfall, "Abilities List Column Effect", 0, 0, SFComponentAbilitiesListPanel$SortColumn.EFFECT);
        this.cfei = this.aaa(sFGuiDarkfall, "Abilities List Column Requirement", 0, 0, SFComponentAbilitiesListPanel$SortColumn.REQUIREMENT);
        this.cfds = new lev(sFGuiDarkfall, null, new SFPoint(0, 74), new SFSize(sFSize.W, sFSize.H - 74), lew2, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cfds);
        this.cfdt = new qiy(this, sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 0), new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.cfds.pvk().ouf().aaa(this.cfdt);
        this.csth = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(128, 128), new nkh(128, 128, "gui/abilities/compass_watermark.dds", true, true));
        this.aal(this.csth);
        kbp kbp3 = kwy2.bapz;
        this.csti = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 24), new kxa(new kbp(kbp3.axka, kbp3.axkb + 4, kbp3.axkc, kbp3.axkd), sjj.cwce, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), "SELECT A SKILL CATEGORY");
        this.aal(this.csti);
        this.cstj = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 18), new kxa(kbp3, sjj.cwcf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), cstl);
        this.aal(this.cstj);
        this.cfev = new qjl(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, new qiz(this));
        this.aal(this.cfev);
        this.cfev.bew(true);
        this.cfeu = new qil(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.awys, lfq2);
        this.aal(this.cfeu);
        this.cfeu.bew(true);
        this.cfeu.uyd().aaa(true, new qja(this));
        this.uye();
    }

    private SFComponentText aaa(SFGuiDarkfall sFGuiDarkfall, String string, int n, int n2, SFComponentAbilitiesListPanel$SortColumn sFComponentAbilitiesListPanel$SortColumn) {
        qjl qjl2 = new qjl(sFGuiDarkfall, null, new SFPoint(n, 54), new SFSize(n2, 20), new qjb(this, sFComponentAbilitiesListPanel$SortColumn));
        this.aal(qjl2);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n2, 20), this.cfdu, "");
        qjl2.aal(sFComponentText);
        return sFComponentText;
    }

    private void uye() {
        qjf qjf2 = this.yai();
        this.aaa(this.cfef, qjf2.cffu, qjf2.cffv);
        this.aaa(this.cfeg, qjf2.cffw, qjf2.cffx);
        this.aaa(this.cfeh, qjf2.cffy, qjf2.cffz);
        this.aaa(this.cfei, qjf2.cfga, qjf2.cfgb);
        this.uyf();
    }

    private void aaa(SFComponentText sFComponentText, int n, int n2) {
        kay kay2 = sFComponentText.ovj();
        kay2.aaj(n, 54, Math.max(0, n2), n2 > 0 ? 20 : 0);
        kay2.bew(n2 <= 0);
        sFComponentText.ddw(Math.max(0, n2));
    }

    private void uyf() {
        qjf qjf2 = this.yai();
        if (this.cfem == SFComponentAbilitiesListPanel$ListMode.RECIPES) {
            this.aaa(this.cfef, this.aaa("Name", SFComponentAbilitiesListPanel$SortColumn.NAME));
            this.aaa(this.cfeg, qjf2.csub ? "Filter" : this.aaa(qjf2.csuc ? nfb.cgnk.fjh() : "Required Level", SFComponentAbilitiesListPanel$SortColumn.REQUIREMENT));
            this.aaa(this.cfeh, this.aaa("Category", SFComponentAbilitiesListPanel$SortColumn.EFFECT));
            this.aaa(this.cfei, this.aaa("Required Level", SFComponentAbilitiesListPanel$SortColumn.REQUIREMENT));
            return;
        }
        this.aaa(this.cfef, this.aaa("Name", SFComponentAbilitiesListPanel$SortColumn.NAME));
        this.aaa(this.cfeg, this.aaa(qjf2.csuc ? nfb.cgnk.fjh() : "Skill Level", SFComponentAbilitiesListPanel$SortColumn.LEVEL));
        this.aaa(this.cfeh, this.vwy() ? this.aaa("Effect", SFComponentAbilitiesListPanel$SortColumn.EFFECT) : "");
        this.aaa(this.cfei, this.aaa("Requirement", SFComponentAbilitiesListPanel$SortColumn.REQUIREMENT));
    }

    private void aaa(SFComponentText sFComponentText, String string) {
        sFComponentText.bdx(this.aaa(this.cfdu.bapz, string, sFComponentText.ovt()));
    }

    public qjf yai() {
        if (this.cstc == null || this.cstc.atpm != this.cfdt.ovt()) {
            this.cstc = new qjf(this.cfdt.ovt());
        }
        return this.cstc;
    }

    private String aaa(kbp kbp2, String string, int n) {
        if (string == null || string.length() == 0) {
            return "";
        }
        if (n <= 0) {
            return "";
        }
        int n2 = this.aad(kbp2, string);
        if (n2 <= n) {
            return string;
        }
        int n3 = this.aad(kbp2, cstb);
        if (n3 >= n) {
            return "";
        }
        int n4 = (int)((long)string.length() * (long)(n - n3) / (long)Math.max(1, n2));
        for (n4 = Math.max(0, Math.min(n4, string.length() - 1)); n4 > 0 && this.axfv.aaa((kbp)kbp2, (String)string.substring((int)0, (int)n4)).W + n3 > n; --n4) {
        }
        while (n4 + 1 < string.length() && this.axfv.aaa((kbp)kbp2, (String)string.substring((int)0, (int)(n4 + 1))).W + n3 <= n) {
            ++n4;
        }
        return n4 == 0 ? "" : string.substring(0, n4).trim() + cstb;
    }

    private int aad(kbp kbp2, String string) {
        Integer n;
        HashMap<String, Integer> hashMap = (HashMap<String, Integer>)this.cste.get(kbp2);
        if (hashMap == null) {
            hashMap = new HashMap<String, Integer>();
            this.cste.put(kbp2, hashMap);
        }
        if ((n = (Integer)hashMap.get(string)) == null) {
            n = this.axfv.aaa((kbp)kbp2, (String)string).W;
            hashMap.put(string, n);
        }
        return n;
    }

    private boolean vwy() {
        int n = this.cfen.size();
        for (int i = 0; i < n; ++i) {
            if (SFComponentAbilitiesListPanel.aaj((SFAbilityEntry)this.cfen.get(i)).length() <= 0) continue;
            return true;
        }
        return false;
    }

    private String aaa(String string, SFComponentAbilitiesListPanel$SortColumn sFComponentAbilitiesListPanel$SortColumn) {
        if (sFComponentAbilitiesListPanel$SortColumn != this.cfep) {
            return string;
        }
        return string + (this.bxmv ? " ^" : " v");
    }

    public void aaa(SFComponentAbilitiesListPanel$SortColumn sFComponentAbilitiesListPanel$SortColumn) {
        if (this.cfep == sFComponentAbilitiesListPanel$SortColumn) {
            this.bxmv = !this.bxmv;
        } else {
            this.cfep = sFComponentAbilitiesListPanel$SortColumn;
            this.bxmv = true;
        }
        this.uyf();
        if (this.cfem == SFComponentAbilitiesListPanel$ListMode.RECIPES) {
            this.uyr();
        } else if (this.cfem == SFComponentAbilitiesListPanel$ListMode.MIXED) {
            this.uyp();
        } else {
            this.uyq();
        }
    }

    private Comparator uyg() {
        Comparator comparator = switch (this.cfep.ordinal()) {
            case 1 -> new qjc(this);
            case 2 -> new qjd(this);
            case 3 -> new qje(this);
            default -> new qiq(this);
        };
        return this.bxmv ? comparator : Collections.reverseOrder(comparator);
    }

    public void vmh() {
        for (Map.Entry entry : this.citp.entrySet()) {
            SFAbilityEntry sFAbilityEntry = (SFAbilityEntry)entry.getKey();
            double d = sFAbilityEntry.cfaf;
            ((SFComponentText)entry.getValue()).bdx(this.aon(d));
            iuk iuk2 = (iuk)this.cito.get(sFAbilityEntry);
            if (iuk2 == null) continue;
            iuk2.ahn((float)(d / 100.0));
        }
        if (this.cjzh != null && SFComponentAbilitiesListPanel.aad(this.cjzh)) {
            this.cfec.bdx(SFComponentAbilitiesListPanel.akx(this.cjzh.cfaf) + " / 100");
        }
    }

    private String aon(double d) {
        return this.yai().csuc ? SFComponentAbilitiesListPanel.akx(d) : SFComponentAbilitiesListPanel.akx(d) + " / 100";
    }

    private double aau(SFAbilityEntry sFAbilityEntry) {
        if (sFAbilityEntry == null || sFAbilityEntry.cezr == null) {
            return 0.0;
        }
        hsf hsf2 = this.lyt().mfz().aofz.aag(sFAbilityEntry.cezr);
        return hsf2 == null ? 0.0 : (double)hsf2.mkr();
    }

    public void aaa(ndq ndq2) {
        this.cfes = ndq2;
    }

    public void aab(ndq ndq2) {
        this.cfet = ndq2;
    }

    public void aah(ndk ndk2) {
        this.cfew = ndk2;
    }

    public boolean aag(SFAbilityEntry sFAbilityEntry) {
        return this.cfeu.aag(sFAbilityEntry);
    }

    public void uyh() {
        if (this.cfem == SFComponentAbilitiesListPanel$ListMode.RECIPES) {
            this.uyl();
        } else {
            this.uyi();
        }
    }

    public void uyi() {
        if (this.cfeu.ovr()) {
            this.uyj();
        } else {
            this.uyk();
        }
    }

    private void uyj() {
        kay kay2 = this.cfeh.ovj();
        this.cfeu.ahl(this.aqs(kay2.ovn(), this.cfeu.ovt()), 74);
        this.cfev.bew(false);
        this.cfeu.bew(false);
        this.aam(this.cfev);
        this.aam(this.cfeu);
    }

    public void uyk() {
        this.cfeu.bew(true);
        this.cfev.bew(true);
    }

    public boolean aab(qjr qjr2) {
        return this.cfex == null || this.cfex.aad(qjr2);
    }

    public void acj(String[] stringArray) {
        boolean bl;
        boolean bl2 = bl = this.cfex != null && !this.cfex.ovr();
        if (this.cfex != null) {
            this.cfex.ous();
            this.cfex = null;
        }
        this.cfex = new qjm(this.lyt(), null, SFPoint.ZERO, this.lyt().awys, this.cfey, stringArray);
        this.aal(this.cfex);
        this.cfex.bew(true);
        this.cfex.uyw().aaa(true, new qir(this));
        if (bl) {
            this.uym();
        }
    }

    public void uyl() {
        if (this.cfex == null) {
            return;
        }
        if (this.cfex.ovr()) {
            this.uym();
        } else {
            this.uyn();
        }
    }

    private void uym() {
        if (this.cfex == null) {
            return;
        }
        kay kay2 = this.cfeg.ovj();
        this.cfex.ahl(this.aqs(kay2.ovn(), this.cfex.ovt()), 74);
        this.cfev.bew(false);
        this.cfex.bew(false);
        this.aam(this.cfev);
        this.aam(this.cfex);
    }

    private int aqs(int n, int n2) {
        return Math.max(0, Math.min(n, this.ovt() - n2));
    }

    public void uyn() {
        if (this.cfex != null) {
            this.cfex.bew(true);
        }
        this.cfev.bew(true);
    }

    public void uyo() {
        this.uyk();
        this.uyn();
    }

    public void aah(SFAbilityEntry sFAbilityEntry) {
        this.cjzh = sFAbilityEntry;
        this.vxa();
        if (sFAbilityEntry == null) {
            this.cfdz.aag(nkh.btxu);
            this.cstr = "";
            this.csts = "";
            this.yan();
            this.cfeb.bdx("");
            this.cfec.bdx("");
            this.cfee.bew(true);
            return;
        }
        this.cfdz.aag(sFAbilityEntry.cezv);
        if (sFAbilityEntry.cezv.btxx.W > 0 && sFAbilityEntry.cezv.btxx.H > 0) {
            this.cfdz.abi(28.0f / (float)sFAbilityEntry.cezv.btxx.W, 28.0f / (float)sFAbilityEntry.cezv.btxx.H);
        }
        this.cstr = sFAbilityEntry.cezt;
        this.csts = SFComponentAbilitiesListPanel.aai(sFAbilityEntry);
        this.yan();
        this.cfee.bew(false);
        boolean bl = sFAbilityEntry.cezs == SFAbilityEntry$Kind.SCHOOL;
        boolean bl2 = SFComponentAbilitiesListPanel.aad(sFAbilityEntry);
        String string = bl ? nfb.cgnj.fjh() : (bl2 ? nfb.cgnk.fjh() : "");
        this.cfeb.bdx(string);
        this.cfec.bdx((String)(bl2 ? SFComponentAbilitiesListPanel.akx(sFAbilityEntry.cfaf) + " / 100" : ""));
    }

    private static boolean aad(SFAbilityEntry sFAbilityEntry) {
        return sFAbilityEntry.cezs == SFAbilityEntry$Kind.SCHOOL || sFAbilityEntry.cezs == SFAbilityEntry$Kind.WEAPON_CATEGORY || sFAbilityEntry.cezs == SFAbilityEntry$Kind.SUBCATEGORY || sFAbilityEntry.cezs == SFAbilityEntry$Kind.CRAFTING_SKILL;
    }

    private static String aai(SFAbilityEntry sFAbilityEntry) {
        ArrayList<String> arrayList = new ArrayList<String>();
        Object object = sFAbilityEntry;
        while (object != null && ((SFAbilityEntry)object).cezs != SFAbilityEntry$Kind.CATEGORY) {
            arrayList.add(0, ((SFAbilityEntry)object).cezt);
            object = ((SFAbilityEntry)object).cfal;
        }
        if (arrayList.size() <= 1) {
            return "";
        }
        object = new StringBuilder();
        for (int i = 0; i < arrayList.size(); ++i) {
            if (i > 0) {
                ((StringBuilder)object).append(" > ");
            }
            ((StringBuilder)object).append((String)arrayList.get(i));
        }
        return ((StringBuilder)object).toString();
    }

    private void yaj() {
        boolean bl = this.cfdt.oxp().isEmpty();
        this.csth.bew(!bl);
        this.csti.bew(!bl);
        this.cstj.bew(!bl);
        this.yak();
    }

    private void yak() {
        if (this.csth == null) {
            return;
        }
        int n = this.ovt();
        int n2 = 74 + (this.ovu() - 74) / 2 - 40;
        this.csth.ahl((n - 128) / 2, n2 - 64);
        this.csti.aaj(0, n2 + 64 + 14, n, 24);
        this.cstj.aaj(0, n2 + 64 + 40, n, 18);
        this.cstj.bdx(this.aaa(this.cfdu.bapz, cstl, n - 8));
    }

    public void acg(List list) {
        this.cfem = SFComponentAbilitiesListPanel$ListMode.ABILITIES;
        this.cfen = new ArrayList(list);
        this.uyf();
        this.uyq();
        this.yaj();
    }

    public void ahs(List list) {
        this.cfem = SFComponentAbilitiesListPanel$ListMode.RECIPES;
        this.cfeo = new ArrayList(list);
        this.uyf();
        this.uyr();
        this.yaj();
    }

    public void aag(List list, List list2) {
        this.cfem = SFComponentAbilitiesListPanel$ListMode.MIXED;
        this.cfen = new ArrayList(list);
        this.cfeo = new ArrayList(list2);
        this.uyf();
        this.uyp();
        this.yaj();
    }

    private void uyp() {
        int n;
        int n2;
        ArrayList arrayList = new ArrayList(this.cfen);
        Collections.sort(arrayList, this.uyg());
        ArrayList arrayList2 = new ArrayList(this.cfeo);
        Collections.sort(arrayList2, this.uys());
        for (n2 = 0; n2 < this.aqgg.size(); ++n2) {
            ((qjl)this.aqgg.get(n2)).ous();
        }
        this.aqgg.clear();
        this.cfej.clear();
        this.cstm.clear();
        this.cfek.clear();
        this.cfel.clear();
        this.cito.clear();
        this.citp.clear();
        this.cstd.clear();
        n2 = 0;
        for (n = 0; n < arrayList.size(); ++n) {
            this.aab((SFAbilityEntry)arrayList.get(n), n2);
            n2 += 40;
        }
        for (n = 0; n < arrayList2.size(); ++n) {
            this.aab((qjr)arrayList2.get(n), n2);
            n2 += 40;
        }
        this.cfdt.ahm(this.cfdt.ovt(), n2);
    }

    private void uyq() {
        int n;
        ArrayList arrayList = new ArrayList(this.cfen);
        Collections.sort(arrayList, this.uyg());
        for (n = 0; n < this.aqgg.size(); ++n) {
            ((qjl)this.aqgg.get(n)).ous();
        }
        this.aqgg.clear();
        this.cfej.clear();
        this.cstm.clear();
        this.cfek.clear();
        this.cfel.clear();
        this.cito.clear();
        this.citp.clear();
        this.cstd.clear();
        n = 0;
        for (int i = 0; i < arrayList.size(); ++i) {
            this.aab((SFAbilityEntry)arrayList.get(i), n);
            n += 40;
        }
        this.cfdt.ahm(this.cfdt.ovt(), n);
    }

    private void aab(SFAbilityEntry sFAbilityEntry, int n) {
        Object object;
        int n2 = this.cfej.size();
        int n3 = this.cfek.size();
        qjl qjl2 = new qjl(this.axfv, null, new SFPoint(0, n), new SFSize(this.cfdt.ovt(), 40), new qis(this, sFAbilityEntry));
        this.cfdt.aal(qjl2);
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(this.cfdt.ovt(), 40), nkh.btxu);
        qjl2.aal(kvo2);
        qjl2.aaj(new qit(this, sFAbilityEntry, qjl2, kvo2, n2, n3));
        hsf hsf2 = this.lyt().mfz().aofz.aag(sFAbilityEntry.cezr);
        iqg iqg2 = new iqg(this.lyt(), null, new SFPoint(4, 4), sFAbilityEntry.cezr, hsf2, hsf2 != null, true);
        iqg2.ahm(32, 32);
        qjl2.aal(iqg2);
        qjf qjf2 = this.yai();
        rxa rxa2 = new rxa();
        rxa2.csud = qjl2;
        rxa2.aoyk = kvo2;
        rxa2.csug = sFAbilityEntry;
        rxa2.csuf = sFAbilityEntry.cezt;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(qjf2.cffu, 12), new SFSize(qjf2.cffv, 16), this.cfdu, sFAbilityEntry.cezt);
        qjl2.aal(sFComponentText);
        rxa2.csue = sFComponentText;
        ium ium2 = new ium(cfdo, sjj.cwcx, cfdo, this.lyt().annr.amyv);
        SFSize sFSize = new SFSize(Math.max(1, qjf2.cffx - 4), 6);
        iuk iuk2 = new iuk(this.lyt(), null, new SFPoint(qjf2.cffw, 22), sFSize, ium2, 0.0f, 1.0f, 0.0f, new nmc("Progress"));
        qjl2.aal(iuk2);
        iuk2.abh(0.0f, 1.0f);
        iuk2.ahn((float)(sFAbilityEntry.cfaf / 100.0));
        this.cito.put(sFAbilityEntry, iuk2);
        rxa2.csuh = iuk2;
        SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(qjf2.cffw, 4), new SFSize(Math.max(0, qjf2.cffx - 4), 16), this.cfdv, this.aon(sFAbilityEntry.cfaf));
        qjl2.aal(sFComponentText2);
        this.citp.put(sFAbilityEntry, sFComponentText2);
        rxa2.cfbm = sFComponentText2;
        rxa2.csuj = SFComponentAbilitiesListPanel.aaj(sFAbilityEntry);
        SFComponentText sFComponentText3 = new SFComponentText(this.axfv, null, new SFPoint(qjf2.cffy, 12), new SFSize(Math.max(0, qjf2.cffz - 4), 16), this.cfdv, rxa2.csuj);
        qjl2.aal(sFComponentText3);
        rxa2.csui = sFComponentText3;
        if (sFAbilityEntry.cfah != null) {
            object = new SFComponentText(this.axfv, null, new SFPoint(qjf2.cfga, 12), new SFSize(Math.max(0, qjf2.cfgb - 24), 16), this.cfdv, sFAbilityEntry.cfah);
            qjl2.aal((SFComponent)object);
            rxa2.csuk = object;
            rxa2.csul = sFAbilityEntry.cfah;
        }
        if (sFAbilityEntry.cfah != null) {
            object = sFAbilityEntry.cfaj ? cfdn : this.lyt().annr.anko.dyk(1);
            kvo kvo3 = new kvo(this.axfv, null, new SFPoint(this.cfdt.ovt() - 20, 12), new SFSize(16, 16), (nkh)object);
            qjl2.aal(kvo3);
            rxa2.csun = kvo3;
        }
        if (sFAbilityEntry.cfaj) {
            object = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(this.cfdt.ovt(), 40), this.lyt().awtk.awhl);
            ((kuo)object).abw(cjzf);
            qjl2.aal((SFComponent)object);
            rxa2.csuo = object;
        }
        this.aqgg.add(qjl2);
        this.cfej.add(kvo2);
        this.cfek.add(sFAbilityEntry);
        this.cstm.add(sFComponentText);
        this.cstd.add(rxa2);
        this.aaa(rxa2);
        this.ala(this.cfej.size() - 1, this.cfek.size() - 1);
    }

    private void aaa(rxa rxa2) {
        qjf qjf2 = this.yai();
        int n = qjf2.atpm;
        if (rxa2.csup == n) {
            return;
        }
        rxa2.csup = n;
        int n2 = 12;
        rxa2.csud.ddw(n);
        rxa2.aoyk.ddw(n);
        if (rxa2.aoyk.pph() != nkh.btxu) {
            rxa2.aoyk.abi((float)n / 32.0f, 1.25f);
        }
        if (rxa2.csuo != null) {
            rxa2.csuo.ddw(n);
        }
        if (rxa2.csun != null) {
            rxa2.csun.ahl(n - 20, n2);
        }
        rxa2.csue.aaj(qjf2.cffu, n2, qjf2.cffv, 16);
        rxa2.csue.bdx(this.aaa(this.cfdu.bapz, rxa2.csuf, qjf2.cffv));
        if (rxa2.csui != null) {
            rxa2.csui.bew(!qjf2.csua);
            rxa2.csui.aaj(qjf2.cffy, n2, Math.max(0, qjf2.cffz - 4), 16);
            rxa2.csui.bdx(this.aaa(this.cfdv.bapz, rxa2.csuj, qjf2.cffz - 4));
        }
        int n3 = Math.max(0, qjf2.cffx - 4);
        if (rxa2.csug != null) {
            rxa2.csuh.bew(qjf2.csuc);
            if (qjf2.csuc) {
                rxa2.csuh.ahl(-n3 - 100, 22);
            } else {
                rxa2.csuh.aaj(qjf2.cffw, 22, Math.max(1, n3), 6);
            }
            rxa2.cfbm.aaj(qjf2.cffw, qjf2.csuc ? n2 : 4, n3, 16);
            rxa2.cfbm.bdx(this.aon(this.aau(rxa2.csug)));
            if (rxa2.csuk != null) {
                rxa2.csuk.bew(!qjf2.csub);
                rxa2.csuk.aaj(qjf2.cfga, n2, Math.max(0, qjf2.cfgb - 24), 16);
                rxa2.csuk.bdx(this.aaa(this.cfdv.bapz, rxa2.csul, qjf2.cfgb - 24));
            }
        } else if (rxa2.csuk != null) {
            String string = this.aon(rxa2.csum);
            if (qjf2.csub) {
                rxa2.csuk.aaj(qjf2.cfga, n2, Math.max(0, qjf2.cfgb - 24), 16);
                rxa2.csuk.bdx(this.aaa(this.cfdv.bapz, string, qjf2.cfgb - 24));
            } else {
                rxa2.csuk.aaj(qjf2.cffw, n2, n3, 16);
                rxa2.csuk.bdx(this.aaa(this.cfdv.bapz, string, n3));
            }
        }
    }

    public void yal() {
        this.uye();
        for (int i = 0; i < this.cstd.size(); ++i) {
            this.aaa((rxa)this.cstd.get(i));
        }
    }

    public void abw(Set set2) {
        this.yam();
        HashSet hashSet = this.cstn = set2 == null ? new HashSet() : new HashSet(set2);
        if (this.cstn.isEmpty() || this.csto) {
            return;
        }
        this.csto = true;
        this.axfv.axkj.aag(this.cstq);
    }

    public void yam() {
        for (Map.Entry entry : this.cstp.entrySet()) {
            if (entry.getKey() == null || !((SFComponentText)entry.getKey()).ouu()) continue;
            ((SFComponentText)entry.getKey()).abw((SFColorRGBA)entry.getValue());
        }
        this.cstp.clear();
    }

    private void uyr() {
        int n;
        ArrayList arrayList = new ArrayList(this.cfeo);
        Collections.sort(arrayList, this.uys());
        for (n = 0; n < this.aqgg.size(); ++n) {
            ((qjl)this.aqgg.get(n)).ous();
        }
        this.aqgg.clear();
        this.cfej.clear();
        this.cstm.clear();
        this.cfek.clear();
        this.cfel.clear();
        this.cito.clear();
        this.citp.clear();
        this.cstd.clear();
        n = 0;
        for (int i = 0; i < arrayList.size(); ++i) {
            this.aab((qjr)arrayList.get(i), n);
            n += 40;
        }
        this.cfdt.ahm(this.cfdt.ovt(), n);
    }

    private Comparator uys() {
        Comparator comparator = switch (this.cfep.ordinal()) {
            case 3 -> new qiv(this);
            case 2 -> new qiw(this);
            default -> new quj(this);
        };
        return this.bxmv ? comparator : Collections.reverseOrder(comparator);
    }

    private void aab(qjr qjr2, int n) {
        int n2 = this.cfej.size();
        int n3 = this.cfel.size();
        qjl qjl2 = new qjl(this.axfv, null, new SFPoint(0, n), new SFSize(this.cfdt.ovt(), 40), new qya(this, qjr2));
        this.cfdt.aal(qjl2);
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(this.cfdt.ovt(), 40), nkh.btxu);
        qjl2.aal(kvo2);
        qjl2.aaj(new qyb(this, qjr2, qjl2, kvo2, n2, n3));
        kvo kvo3 = new kvo(this.axfv, null, new SFPoint(4, 4), new SFSize(32, 32), qjr2.cfiq);
        if (qjr2.cfiq.btxx.W > 0 && qjr2.cfiq.btxx.H > 0) {
            kvo3.abi(32.0f / (float)qjr2.cfiq.btxx.W, 32.0f / (float)qjr2.cfiq.btxx.H);
        }
        qjl2.aal(kvo3);
        qjf qjf2 = this.yai();
        rxa rxa2 = new rxa();
        rxa2.csud = qjl2;
        rxa2.aoyk = kvo2;
        rxa2.csuf = qjr2.cfio;
        rxa2.csuj = qjr2.buev;
        rxa2.csum = qjr2.cfir;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(qjf2.cffu, 12), new SFSize(qjf2.cffv, 16), this.cfdu, qjr2.cfio);
        qjl2.aal(sFComponentText);
        rxa2.csue = sFComponentText;
        SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(qjf2.cffy, 12), new SFSize(Math.max(0, qjf2.cffz - 4), 16), this.cfdv, qjr2.buev);
        qjl2.aal(sFComponentText2);
        rxa2.csui = sFComponentText2;
        SFComponentText sFComponentText3 = new SFComponentText(this.axfv, null, new SFPoint(qjf2.cfga, 12), new SFSize(Math.max(0, qjf2.cfgb - 24), 16), this.cfdv, SFComponentAbilitiesListPanel.akx(qjr2.cfir) + " / 100");
        qjl2.aal(sFComponentText3);
        rxa2.csuk = sFComponentText3;
        nkh nkh2 = qjr2.cfit && qjr2.csvc ? this.lyt().annr.anko.dyk(1) : cfdn;
        kvo kvo4 = new kvo(this.axfv, null, new SFPoint(this.cfdt.ovt() - 20, 12), new SFSize(16, 16), nkh2);
        qjl2.aal(kvo4);
        rxa2.csun = kvo4;
        this.aqgg.add(qjl2);
        this.cfej.add(kvo2);
        this.cfel.add(qjr2);
        this.cstd.add(rxa2);
        this.aaa(rxa2);
        this.akz(this.cfej.size() - 1, this.cfel.size() - 1);
    }

    public void aac(qjr qjr2) {
        this.cfer = qjr2.cfin;
        int n = 0;
        for (int i = 0; i < this.cfej.size(); ++i) {
            if (i < this.cfek.size()) continue;
            this.akz(i, n);
            ++n;
        }
        if (this.cfet != null) {
            this.cfet.aay(qjr2);
        }
    }

    public void akz(int n, int n2) {
        if (n < 0 || n >= this.cfej.size() || n2 < 0 || n2 >= this.cfel.size()) {
            return;
        }
        boolean bl = ((qjr)this.cfel.get((int)n2)).cfin == this.cfer;
        kvo kvo2 = (kvo)this.cfej.get(n);
        if (bl) {
            this.aab(kvo2, cfdp);
        } else if (n % 2 == 1) {
            this.aab(kvo2, cfdr);
        } else {
            kvo2.aag(nkh.btxu);
            kvo2.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    private static String akx(double d) {
        double d2 = (double)Math.round(d * 10.0) / 10.0;
        return String.valueOf(d2);
    }

    public static String aaj(SFAbilityEntry sFAbilityEntry) {
        StringBuilder stringBuilder = new StringBuilder();
        SFComponentAbilitiesListPanel.aaa(stringBuilder, sFAbilityEntry.cezz);
        SFComponentAbilitiesListPanel.aaa(stringBuilder, sFAbilityEntry.cfaa);
        SFComponentAbilitiesListPanel.aaa(stringBuilder, sFAbilityEntry.cfab);
        return stringBuilder.toString();
    }

    private static void aaa(StringBuilder stringBuilder, Set set2) {
        Iterator iterator = set2.iterator();
        while (iterator.hasNext()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" . ");
            }
            stringBuilder.append((String)iterator.next());
        }
    }

    public void aak(SFAbilityEntry sFAbilityEntry) {
        this.cfeq = sFAbilityEntry.cezr;
        for (int i = 0; i < this.cfek.size(); ++i) {
            this.ala(i, i);
        }
        if (this.cfes != null) {
            this.cfes.aay(sFAbilityEntry);
        }
    }

    public void ala(int n, int n2) {
        if (n < 0 || n >= this.cfej.size() || n2 < 0 || n2 >= this.cfek.size()) {
            return;
        }
        boolean bl = this.cfeq != null && ((SFAbilityEntry)this.cfek.get((int)n2)).cezr.aac(this.cfeq);
        kvo kvo2 = (kvo)this.cfej.get(n);
        if (bl) {
            this.aab(kvo2, cfdp);
        } else if (n % 2 == 1) {
            this.aab(kvo2, cfdr);
        } else {
            kvo2.aag(nkh.btxu);
            kvo2.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    public void aab(kvo kvo2, SFColorRGBA sFColorRGBA) {
        kvo2.aag(this.lyt().annr.awhl);
        kvo2.abi((float)kvo2.ovt() / 32.0f, (float)kvo2.ovu() / 32.0f);
        kvo2.abw(sFColorRGBA);
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    public void lzw() {
        super.lzw();
        this.cfds.ahl(0, 74);
        this.cfds.ahm(this.ovt(), this.ovu() - 74);
        this.cfdt.ddw(this.ovt() - 25);
        this.yak();
        this.cfev.ahm(this.ovt(), this.ovu());
        this.cfeb.ddu(this.ovt() - 110 - 4);
        this.cfeb.ddw(110);
        this.cfec.ddu(this.ovt() - 110 - 4);
        this.cfec.ddw(110);
        this.cfee.ddw(this.ovt() - 8);
        this.cfee.abi((float)(this.ovt() - 8) / 32.0f, 0.03125f);
        this.vxa();
        if (this.cstc == null || this.cstc.atpm != this.cfdt.ovt()) {
            if (!this.ouu()) {
                this.yal();
            } else if (!this.cstf) {
                this.cstf = true;
                this.axfv.axkj.aag(this.cstg);
            }
        }
    }

    private void yan() {
        int n = 36;
        int n2 = this.cjzg != null && !this.cjzg.ovr() ? this.cjzg.ovn() - 4 : this.ovt() - 110 - 4;
        int n3 = Math.max(0, n2 - n);
        this.cfea.ddw(n3);
        this.cfea.bdx(this.aaa(this.cfdw.bapz, this.cstr, n3));
        int n4 = Math.max(0, this.ovt() - 8);
        this.cfed.ddw(n4);
        this.cfed.bdx(this.aaa(this.cfdv.bapz, this.csts, n4));
    }

    @Override
    public boolean cww(int n) {
        return this.cfds.ddz(n);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cjzg.pti().aaa(true, this.cjzi);
        this.lyt().ceyz.uxs().aaa(true, this.cjzj);
    }

    @Override
    public void cne() {
        this.cjzg.pti().aaa(false, this.cjzi);
        this.lyt().ceyz.uxs().aaa(false, this.cjzj);
        super.cne();
    }

    public int vwz() {
        if (this.cjzh == null || !this.cjzh.wbh()) {
            return 0;
        }
        return SFGuiItemClass.cxg(this.cjzh.cezr.Type);
    }

    public void vxa() {
        if (this.cjzg == null) {
            return;
        }
        int n = this.vwz();
        if (n == 0) {
            this.cjzg.bew(true);
            this.yan();
            return;
        }
        boolean bl = this.lyt().ceyz.ejb(n);
        this.cjzg.setText(bl ? nfb.ckir.fjh() : nfb.ckiq.fjh());
        this.cjzg.bew(false);
        this.cjzg.ahl(this.ovt() - 110 - 4 - 74 - 4, 2);
        this.yan();
    }
}

