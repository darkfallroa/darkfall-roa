// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFAbilityEntry$Kind;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qjg
extends kay {
    private static final int cfge = 22;
    private static final int cfgf = 14;
    private static final int cfgg = 16;
    private static final int cfgh = 50;
    private static final int cfgi = 14;
    private static final int cfgj = 28;
    private static final int cfgk = 6;
    private static final int cfgl = 22;
    private static final int cfgm = 4;
    private static final SFColorRGBA cfgn = sjj.cwby;
    private static final SFColorRGBA cfgo = sjj.cwck;
    static final SFColorRGBA cfgp = sjj.cwcl;
    private final lev cfgq;
    final laz cfgr;
    private final kwy cfgs;
    private final kwy cfgt;
    private final kwy cfgu;
    private final List cfgv = new ArrayList();
    private final List cfgw = new ArrayList();
    private final List csuq = new ArrayList();
    final List cfgx = new ArrayList();
    private final Map csur = new HashMap();
    private final List cfgy = new ArrayList();
    private static final int cfgz = 1;
    private final Set cfha = new HashSet();
    Integer cfhb;
    private ndq cfes;
    private ndk cfhc;
    private static final long cfhd = 400L;
    long cfhe = 0L;
    Integer cfhf = null;
    private SFComponentText cfhg;
    int csus = -1;
    boolean csut;
    long csuu;
    private static final long csuv = 100L;
    private final ndk csuw = new rxb(this);
    Set cstn = new HashSet();
    boolean csto;
    private final Map csux = new HashMap();
    final ndk csuy = new rxc(this);

    public qjg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lew lew2, kwy kwy2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cfgs = kwy2;
        kbp kbp2 = kwy2.bapz;
        this.cfgt = new kxa(new kbp(kbp2.axka, kbp2.axkb + 2, kbp2.axkc, kbp2.axkd), SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cfgu = new kxa(new kbp(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd), cfgn, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cfgq = new lev(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, lew2, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cfgq);
        this.cfgr = new qjh(this, sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 0), new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.cfgq.pvk().ouf().aaa(this.cfgr);
    }

    public void aaa(ndq ndq2) {
        this.cfes = ndq2;
    }

    public void aai(ndk ndk2) {
        this.cfhc = ndk2;
    }

    public Set uxg() {
        return new HashSet(this.cfha);
    }

    public void abn(Set set2) {
        this.cfha.clear();
        this.cfha.addAll(set2);
    }

    public void aal(SFAbilityEntry sFAbilityEntry) {
        this.aak(sFAbilityEntry);
    }

    public void acg(List list) {
        int n;
        for (n = 0; n < this.cfgv.size(); ++n) {
            ((kay)this.cfgv.get(n)).ous();
        }
        this.cfgv.clear();
        this.cfgw.clear();
        this.csuq.clear();
        this.cfgx.clear();
        this.cfgy.clear();
        this.csur.clear();
        if (this.cfhg != null) {
            this.cfhg.ous();
            this.cfhg = null;
        }
        this.cfhg = new SFComponentText(this.axfv, null, new SFPoint(4, 4), new SFSize(this.cfgr.ovt() - 8, 22), this.cfgu, nfb.cgmy.fjh());
        this.cfgr.aal(this.cfhg);
        n = 26;
        for (int i = 0; i < list.size(); ++i) {
            n = this.aaa((SFAbilityEntry)list.get(i), 0, n);
            if (i >= list.size() - 1) continue;
            n += 6;
        }
        this.cfgr.ahm(this.cfgr.ovt(), n);
        this.csus = this.cfgr.ovt();
    }

    private static boolean aar(SFAbilityEntry sFAbilityEntry) {
        List list = sFAbilityEntry.getChildren();
        for (int i = 0; i < list.size(); ++i) {
            if (((SFAbilityEntry)list.get(i)).uxv() != SFSkillConstants.wbg) continue;
            return true;
        }
        return false;
    }

    private void aas(SFAbilityEntry sFAbilityEntry) {
        List list = sFAbilityEntry.getChildren();
        for (int i = 0; i < list.size(); ++i) {
            if (!qjg.aam((SFAbilityEntry)list.get(i))) continue;
            this.cfha.add(((SFAbilityEntry)list.get(i)).uxv());
            this.aas((SFAbilityEntry)list.get(i));
        }
    }

    static boolean aam(SFAbilityEntry sFAbilityEntry) {
        List list = sFAbilityEntry.getChildren();
        for (int i = 0; i < list.size(); ++i) {
            SFAbilityEntry$Kind sFAbilityEntry$Kind = ((SFAbilityEntry)list.get((int)i)).cezs;
            if (sFAbilityEntry$Kind != SFAbilityEntry$Kind.SCHOOL && sFAbilityEntry$Kind != SFAbilityEntry$Kind.WEAPON_CATEGORY && sFAbilityEntry$Kind != SFAbilityEntry$Kind.SUBCATEGORY && sFAbilityEntry$Kind != SFAbilityEntry$Kind.CRAFTING_SKILL) continue;
            return true;
        }
        return false;
    }

    private int aaa(SFAbilityEntry sFAbilityEntry, int n, int n2) {
        boolean bl;
        int n3 = n * 14;
        boolean bl2 = qjg.aam(sFAbilityEntry);
        boolean bl3 = this.cfha.contains(sFAbilityEntry.uxv());
        boolean bl4 = n == 0;
        int n4 = bl4 ? 28 : 22;
        kwy kwy2 = bl4 ? this.cfgt : this.cfgs;
        int n5 = this.cfgw.size();
        kay kay2 = new kay(this.axfv, null, new SFPoint(0, n2), new SFSize(this.cfgr.ovt(), n4));
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(this.cfgr.ovt(), n4), nkh.btxu);
        kay2.aal(kvo2);
        kvo[] kvoArray = this.alb(this.cfgr.ovt(), n4);
        for (int i = 0; i < kvoArray.length; ++i) {
            kay2.aal(kvoArray[i]);
        }
        this.cfgy.add(kvoArray);
        qjl qjl2 = null;
        if (bl2) {
            qjl2 = new qjl(this.axfv, null, new SFPoint(n3, 0), new SFSize(16, n4), new qji(this, sFAbilityEntry));
            SFComponentText sFComponentText = new SFComponentText(this.axfv, null, SFPoint.ZERO, new SFSize(16, n4), kwy2, bl3 ? "-" : "+");
            qjl2.aal(sFComponentText);
            kay2.aal(qjl2);
        }
        boolean bl5 = bl = sFAbilityEntry.cezs == SFAbilityEntry$Kind.SCHOOL || sFAbilityEntry.cezs == SFAbilityEntry$Kind.WEAPON_CATEGORY || sFAbilityEntry.cezs == SFAbilityEntry$Kind.SUBCATEGORY || sFAbilityEntry.cezs == SFAbilityEntry$Kind.CRAFTING_SKILL;
        String string = sFAbilityEntry.cezr == null ? String.valueOf(sFAbilityEntry.getChildren().size()) : (bl ? qjg.akx(sFAbilityEntry.cfaf) : String.valueOf(sFAbilityEntry.uxw().size()));
        int n6 = 50;
        int n7 = n3 + 16;
        int n8 = this.cfgr.ovt() - n7 - n6;
        qjl qjl3 = new qjl(this.axfv, null, new SFPoint(n7, 0), new SFSize(n8 + n6, n4), new qjj(this, sFAbilityEntry));
        qjl qjl4 = qjl2;
        qjk qjk2 = new qjk(this, qjl4, qjl3, sFAbilityEntry, kvo2, n5);
        if (qjl2 != null) {
            qjl2.aaj(qjk2);
        }
        qjl3.aaj(qjk2);
        kvo kvo3 = new kvo(this.axfv, null, new SFPoint(0, (n4 - 14) / 2), new SFSize(14, 14), sFAbilityEntry.cezv);
        if (sFAbilityEntry.cezv.btxx.W > 0 && sFAbilityEntry.cezv.btxx.H > 0) {
            kvo3.abi(14.0f / (float)sFAbilityEntry.cezv.btxx.W, 14.0f / (float)sFAbilityEntry.cezv.btxx.H);
        }
        qjl3.aal(kvo3);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(16, 0), new SFSize(n8 - 14 - 2, n4), kwy2, sFAbilityEntry.cezt);
        qjl3.aal(sFComponentText);
        if (sFAbilityEntry.cezs != SFAbilityEntry$Kind.ABILITY) {
            SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(n8, 0), new SFSize(n6, n4), kwy2, string);
            qjl3.aal(sFComponentText2);
            if (sFAbilityEntry.cezr != null && bl) {
                this.csur.put(sFAbilityEntry, sFComponentText2);
            }
        }
        kay2.aal(qjl3);
        this.cfgr.aal(kay2);
        this.cfgv.add(kay2);
        this.cfgw.add(kvo2);
        this.cfgx.add(sFAbilityEntry);
        this.csuq.add(sFComponentText);
        int n9 = n2 + n4;
        if (bl2 && bl3) {
            List list = sFAbilityEntry.getChildren();
            for (int i = 0; i < list.size(); ++i) {
                SFAbilityEntry sFAbilityEntry2 = (SFAbilityEntry)list.get(i);
                if (sFAbilityEntry2.cezs != SFAbilityEntry$Kind.SCHOOL && sFAbilityEntry2.cezs != SFAbilityEntry$Kind.WEAPON_CATEGORY && sFAbilityEntry2.cezs != SFAbilityEntry$Kind.SUBCATEGORY && sFAbilityEntry2.cezs != SFAbilityEntry$Kind.CRAFTING_SKILL) continue;
                n9 = this.aaa(sFAbilityEntry2, n + 1, n9);
            }
        }
        this.ejf(this.cfgw.size() - 1);
        return n9;
    }

    private static String akx(double d) {
        double d2 = (double)Math.round(d * 10.0) / 10.0;
        return String.valueOf(d2);
    }

    public void vmh() {
        for (Map.Entry entry : this.csur.entrySet()) {
            ((SFComponentText)entry.getValue()).bdx(qjg.akx(((SFAbilityEntry)entry.getKey()).cfaf));
        }
    }

    void aan(SFAbilityEntry sFAbilityEntry) {
        int n = sFAbilityEntry.uxv();
        if (this.cfha.contains(n)) {
            this.cfha.remove(n);
        } else {
            this.cfha.add(n);
            if (qjg.aar(sFAbilityEntry)) {
                this.aas(sFAbilityEntry);
            }
        }
        this.yao();
        if (this.cfhc != null) {
            this.cfhc.observeEvent();
        }
    }

    void yao() {
        ArrayList<SFAbilityEntry> arrayList = new ArrayList<SFAbilityEntry>();
        for (int i = 0; i < this.cfgx.size(); ++i) {
            if (((SFAbilityEntry)this.cfgx.get((int)i)).cfal != null) continue;
            arrayList.add((SFAbilityEntry)this.cfgx.get(i));
        }
        this.acg(arrayList);
    }

    void aak(SFAbilityEntry sFAbilityEntry) {
        this.cfhb = sFAbilityEntry.uxv();
        for (int i = 0; i < this.cfgx.size(); ++i) {
            this.ejf(i);
        }
        if (this.cfes != null) {
            this.cfes.aay(sFAbilityEntry);
        }
    }

    void ejf(int n) {
        if (n < 0 || n >= this.cfgw.size() || n >= this.cfgx.size()) {
            return;
        }
        boolean bl = this.cfhb != null && this.cfhb.intValue() == ((SFAbilityEntry)this.cfgx.get(n)).uxv();
        kvo kvo2 = (kvo)this.cfgw.get(n);
        if (bl) {
            this.aab(kvo2, cfgo);
        } else {
            kvo2.aag(nkh.btxu);
            kvo2.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
        kvo[] kvoArray = (kvo[])this.cfgy.get(n);
        for (int i = 0; i < kvoArray.length; ++i) {
            kvoArray[i].bew(!bl);
        }
    }

    private kvo[] alb(int n, int n2) {
        kvo[] kvoArray = new kvo[]{this.abb(0, 0, n, 1), this.abb(0, n2 - 1, n, 1), this.abb(0, 0, 1, n2), this.abb(n - 1, 0, 1, n2)};
        return kvoArray;
    }

    private kvo abb(int n, int n2, int n3, int n4) {
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), this.lyt().annr.awhl);
        kvo2.abi((float)n3 / 32.0f, (float)n4 / 32.0f);
        kvo2.abw(cfgn);
        kvo2.bew(true);
        return kvo2;
    }

    void aab(kvo kvo2, SFColorRGBA sFColorRGBA) {
        kvo2.aag(this.lyt().annr.awhl);
        kvo2.abi((float)kvo2.ovt() / 32.0f, (float)kvo2.ovu() / 32.0f);
        kvo2.abw(sFColorRGBA);
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    public void lzw() {
        super.lzw();
        this.cfgq.ahm(this.ovt(), this.ovu());
        this.cfgr.ddw(this.ovt() - 25);
        if (this.csus != this.cfgr.ovt() && !this.csut && this.ouu()) {
            this.csut = true;
            this.axfv.axkj.aag(this.csuw);
        }
    }

    @Override
    public boolean cww(int n) {
        return this.cfgq.ddz(n);
    }

    public void abw(Set set2) {
        this.yam();
        HashSet hashSet = this.cstn = set2 == null ? new HashSet() : new HashSet(set2);
        if (this.cstn.isEmpty() || this.csto) {
            return;
        }
        this.csto = true;
        this.axfv.axkj.aag(this.csuy);
    }

    void yap() {
        SFColorRGBA sFColorRGBA = sfh.aac(this.axfv.axkj);
        for (int i = 0; i < this.csuq.size() && i < this.cfgx.size(); ++i) {
            SFComponentText sFComponentText = (SFComponentText)this.csuq.get(i);
            if (sFComponentText == null || !sFComponentText.ouu() || !this.cstn.contains(((SFAbilityEntry)this.cfgx.get(i)).uxv())) continue;
            if (!this.csux.containsKey(sFComponentText)) {
                this.csux.put(sFComponentText, sFComponentText.pof());
            }
            sFComponentText.abw(sFColorRGBA);
        }
    }

    void yam() {
        for (Map.Entry entry : this.csux.entrySet()) {
            if (entry.getKey() == null || !((SFComponentText)entry.getKey()).ouu()) continue;
            ((SFComponentText)entry.getKey()).abw((SFColorRGBA)entry.getValue());
        }
        this.csux.clear();
    }
}

