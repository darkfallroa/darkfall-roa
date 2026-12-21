// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.framework.IViewport;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qii
extends kay {
    private static final int cfap = 64;
    private static final int cfaq = 18;
    private static final int cfar = 6;
    private static final int cjyx = 74;
    private static final int cfas = 4;
    private static final int citm = 16;
    private static final int citn = Math.max(4, 16);
    private static final int cfat = 22;
    private static final int cfau = 18;
    private static final Set cfav = qii.uxy();
    private final lev ayqx;
    private final laz ayqw;
    private final kwy cfaw;
    private final kwy cfax;
    private static final SFColorRGBA cfay = sjj.cwby;
    private static final SFColorRGBA cfaz = sjj.cwbu;
    private static final int cfba = 16;
    private static final int cken = 8;
    private static final int cfbc = 6;
    private final kwy cfbd;
    private final kvo asjh;
    private static final String cihv = "_32.dds";
    private final Map cihw = new HashMap();
    private final SFComponentText cfbe;
    private lfr cjyy;
    SFAbilityEntry cjyz;
    private final List cssn = new ArrayList();
    private final ndk cjza = new qij(this);
    private final SFComponentText cfbf;
    private final kvo[] cfbg = new kvo[citn];
    private final SFComponentText[] cfbh = new SFComponentText[citn];
    private final kvo cfbi;
    private final SFComponentText cfbj;
    private final SFComponentText cfbk;
    private final SFComponentText cfbl;
    private final SFComponentText cfbm;
    private final iuk ataw;
    private final SFComponentText cfbn;
    private final SFComponentText csso;
    private final SFComponentText cssp;
    private final SFComponentText cssq;
    SFAbilityEntry cssr;
    qjr csss;
    private final SFComponentText cfbo;
    private final SFComponentText cfbp;
    private final SFComponentText cjzb;
    private final SFComponentText cfbq;
    private final SFComponentText cfbr;
    private final SFComponentText cfbs;
    private final SFComponentText cfbt;
    private final SFComponentText cfbu;
    private final SFComponentText cfbv;
    private final SFComponentText cfbw;
    private static final nkh cfbx = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    boolean csst;
    private final ndk cssu = new qxz(this);
    private final ndk cjzc = new rwy(this);

    private static Set uxy() {
        HashSet<String> hashSet = new HashSet<String>();
        hashSet.add("AOE");
        hashSet.add("Bolt");
        hashSet.add("Channel");
        hashSet.add("Field");
        hashSet.add("Ray");
        return hashSet;
    }

    public qii(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lew lew2, kwy kwy2, kwy kwy3) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, sFSize);
        this.cfaw = kwy2;
        this.cfax = kwy3;
        this.ayqx = new lev((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, sFSize, lew2, IViewport.ScrollbarUsage.Never, IViewport.ScrollbarUsage.IfNeeded);
        this.aal((SFComponent)this.ayqx);
        this.ayqw = new qik(this, (kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(sFSize.W, 0), new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.ayqx.pvk().ouf().aaa(this.ayqw);
        this.cfbd = new kxa(this.cfax.bapz, cfay, SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.MIDDLE);
        this.asjh = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(6, 6), new SFSize(64, 64), nkh.btxu);
        this.ayqw.aal((SFComponent)this.asjh);
        int n = 76;
        int n2 = sFSize.W - n - 6;
        this.cjyy = new lfr((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(74, 22), SFControlButton.Mode.Click, sFGuiDarkfall.awyx, nfb.ckiq.fjh());
        this.cjyy.bew(true);
        this.ayqw.aal((SFComponent)this.cjyy);
        this.cfbe = this.aab(sFGuiDarkfall, n, 6, n2, this.cfaw);
        this.cfbf = this.aab(sFGuiDarkfall, n, 24, n2, this.cfax);
        this.cfbq = this.aab(sFGuiDarkfall, n, 42, n2, this.cfax);
        for (int i = 0; i < citn; ++i) {
            this.cfbg[i] = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(18, 18), nkh.btxu);
            this.ayqw.aal((SFComponent)this.cfbg[i]);
            this.cfbh[i] = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(sFSize.W - 12 - 18 - 6, 22), this.cfax, "");
            this.ayqw.aal((SFComponent)this.cfbh[i]);
        }
        this.cfbi = this.aaa(sFGuiDarkfall, sFSize.W);
        this.cfbj = this.aaa(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfbd);
        this.cfbk = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        this.cfbl = this.aaa(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfbd);
        this.cfbm = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        ium ium2 = new ium(cfbx, sjj.cwcx, cfbx, sFGuiDarkfall.annr.amyv);
        this.ataw = new iuk(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W - 12, 6), ium2, 0.0f, 1.0f, 0.0f, (nlg)new nmc("Progress"));
        this.ayqw.aal((SFComponent)this.ataw);
        this.cfbn = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        this.cfbo = this.aaa(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfbd);
        this.cfbp = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        this.cjzb = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        this.cfbr = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        this.cfbs = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        this.cfbt = this.aaa(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfbd);
        this.cfbu = this.aab(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfax);
        this.cfbv = this.aaa(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfbd);
        kwz kwz2 = new kwz(this.cfax.bapz, this.cfax.baqa, SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.TOP, true);
        this.cfbw = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(sFSize.W - 12, 180), (kwy)kwz2, "");
        this.ayqw.aal((SFComponent)this.cfbw);
        this.csso = this.aaa(sFGuiDarkfall, 6, 0, sFSize.W - 12, this.cfbd);
        this.cssp = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(sFSize.W - 12, 72), (kwy)kwz2, "");
        this.ayqw.aal((SFComponent)this.cssp);
        this.cssq = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(sFSize.W - 12, 18), (kwy)kwz2, "");
        this.ayqw.aal((SFComponent)this.cssq);
        this.uya();
    }

    private kvo aaa(SFGuiDarkfall sFGuiDarkfall, int n) {
        kvo kvo2 = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(n - 12, 1), sFGuiDarkfall.annr.awhl);
        kvo2.abi((float)(n - 12) / 32.0f, 0.03125f);
        kvo2.abw(cfaz);
        this.ayqw.aal((SFComponent)kvo2);
        return kvo2;
    }

    private SFComponentText aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, kwy kwy2) {
        SFComponentText sFComponentText = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(n, n2), new SFSize(n3, 18), kwy2, "");
        this.ayqw.aal((SFComponent)sFComponentText);
        return sFComponentText;
    }

    private SFComponentText aab(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, kwy kwy2) {
        return this.aaa(sFGuiDarkfall, n, n2, n3, (kwy)qii.aag(kwy2));
    }

    private static kwz aag(kwy kwy2) {
        if (kwy2 instanceof kxa) {
            kxa kxa2 = (kxa)kwy2;
            return new kwz(kwy2.bapz, kwy2.baqa, kxa2.baqd, kxa2.baqe, true);
        }
        return new kwz(kwy2.bapz, kwy2.baqa, SFComponentText.ALIGNMENT_X.LEFT, SFComponentText.ALIGNMENT_Y.TOP, true);
    }

    private static int aaa(SFComponentText sFComponentText) {
        int n;
        for (n = sFComponentText.pqn(); n > 1 && sFComponentText.dht(n - 1).trim().length() == 0; --n) {
        }
        n = Math.max(1, n);
        return 18 + (n - 1) * sFComponentText.pqq();
    }

    private static int aab(SFComponentText sFComponentText, int n, int n2) {
        sFComponentText.ahl(n, n2);
        int n3 = qii.aaa(sFComponentText);
        sFComponentText.ddx(n3);
        return n2 + n3;
    }

    private int yag() {
        SFComponentText[] sFComponentTextArray;
        int n = 76;
        int n2 = 6;
        for (SFComponentText sFComponentText : sFComponentTextArray = new SFComponentText[]{this.cfbe, this.cfbf, this.cfbq}) {
            if (sFComponentText.pqo() == null || sFComponentText.pqo().length() == 0) {
                sFComponentText.bew(true);
                continue;
            }
            sFComponentText.bew(false);
            n2 = qii.aab(sFComponentText, n, n2);
        }
        return Math.max(70, n2) + 6;
    }

    private int aaa(int n, SFComponentText sFComponentText, String string, SFComponentText ... sFComponentTextArray) {
        boolean bl = false;
        for (SFComponentText sFComponentText2 : sFComponentTextArray) {
            if (sFComponentText2.pqo() == null || sFComponentText2.pqo().length() <= 0) continue;
            bl = true;
        }
        if (!bl) {
            sFComponentText.bew(true);
            for (SFComponentText sFComponentText2 : sFComponentTextArray) {
                sFComponentText2.bew(true);
            }
            return n;
        }
        sFComponentText.bdx(string);
        sFComponentText.bew(false);
        sFComponentText.ahl(6, n);
        n += 16;
        for (SFComponentText sFComponentText2 : sFComponentTextArray) {
            if (sFComponentText2.pqo() == null || sFComponentText2.pqo().length() == 0) {
                sFComponentText2.bew(true);
                continue;
            }
            sFComponentText2.bew(false);
            n = qii.aab(sFComponentText2, 6, n);
        }
        return n + 8;
    }

    public void aac(SFAbilityEntry sFAbilityEntry) {
        String string4;
        if (sFAbilityEntry == null) {
            this.uya();
            return;
        }
        this.cssr = sFAbilityEntry;
        this.csss = null;
        if (sFAbilityEntry.cezr == null) {
            this.aae(sFAbilityEntry);
            return;
        }
        this.cjyz = sFAbilityEntry;
        this.vwx();
        nkh nkh2 = this.aap(sFAbilityEntry.cezv);
        this.asjh.aag(nkh2);
        this.asjh.ahm(64, 64);
        if (nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
            this.asjh.abi(64.0f / (float)nkh2.btxx.W, 64.0f / (float)nkh2.btxx.H);
        }
        this.cfbe.bdx(sFAbilityEntry.cezt);
        String string2 = (sFAbilityEntry.cfae ? nfb.cgml : nfb.cgmm).fjh();
        this.cfbf.bdx((String)(sFAbilityEntry.cezs == SFAbilityEntry.Kind.SCHOOL ? string2 + " . " + nfb.cgmn.fjh() : string2));
        this.cfbm.bdx(qii.aab(sFAbilityEntry, sFAbilityEntry.cfaf));
        this.cfbp.bdx(this.aaf(sFAbilityEntry));
        this.cjzb.bdx(this.aav(sFAbilityEntry));
        String string3 = qii.aaa(sFAbilityEntry.cezw, sFAbilityEntry.cezx, sFAbilityEntry.cezy, sFAbilityEntry.cezz, sFAbilityEntry.cfaa);
        this.cfbq.bdx(string3);
        this.cfbq.bew(string3.length() == 0);
        HashSet<String> hashSet = new HashSet<String>();
        HashSet<String> hashSet2 = new HashSet<String>();
        for (String string4 : sFAbilityEntry.cfab) {
            if (cfav.contains(string4)) {
                hashSet2.add(string4);
                continue;
            }
            hashSet.add(string4);
        }
        this.cfbr.bdx((String)(hashSet.isEmpty() ? "" : nfb.cgms.fjh() + ": " + qii.aaa(hashSet)));
        this.cfbs.bdx((String)(hashSet2.isEmpty() ? "" : nfb.cgmt.fjh() + ": " + qii.aaa(hashSet2)));
        string4 = sFAbilityEntry.cfaj ? " (" + nfb.cgmp.fjh() + ")" : "";
        this.cfbk.bdx((String)(sFAbilityEntry.cfah == null ? "" : sFAbilityEntry.cfah + string4));
        this.cfbu.bdx(!sFAbilityEntry.cfad ? "" : qii.aaa(sFAbilityEntry.cfac));
        this.cfbw.bdx(sFAbilityEntry.cezu == null ? "" : sFAbilityEntry.cezu);
        this.cssp.bdx(rxd.abb((SFAbilityEntry)sFAbilityEntry));
        this.cssq.bdx(rxd.abd((SFAbilityEntry)sFAbilityEntry));
        int n = this.yag();
        int n2 = this.aaa(sFAbilityEntry, n);
        n += n2 * 22;
        if (n2 > 0) {
            n += 8;
        }
        this.cfbi.ahl(6, n);
        this.cfbi.bew(false);
        n += 9;
        n = this.aaa(n, this.cfbj, nfb.cgmz.fjh(), this.cfbk);
        n = this.aaa(n, sFAbilityEntry);
        n = this.fnq(n);
        n = this.aaa(n, this.cfbo, nfb.cgnd.fjh(), this.cfbp, this.cjzb, this.cfbr, this.cfbs);
        n = this.aaa(n, this.cfbt, nfb.cgnb.fjh(), this.cfbu);
        n = this.eje(n);
        this.ayqw.ahm(this.ayqw.ovt(), Math.max(n, this.ovu()));
    }

    private int aaa(int n, SFAbilityEntry sFAbilityEntry) {
        this.cfbl.bdx(nfb.cgna.fjh());
        this.cfbl.bew(false);
        this.cfbl.ahl(6, n);
        n += 16;
        this.cfbm.bew(false);
        n = qii.aab(this.cfbm, 6, n);
        this.ataw.ahl(6, n);
        this.ataw.bew(false);
        this.ataw.abh(0.0f, 1.0f);
        this.ataw.ahn((double)((float)(sFAbilityEntry.cfaf / 100.0)));
        n += 6;
        String string = this.aaa(sFAbilityEntry, sFAbilityEntry.cfaf);
        this.cfbn.bdx(string);
        if (string.length() == 0) {
            this.cfbn.bew(true);
        } else {
            this.cfbn.bew(false);
            n = qii.aab(this.cfbn, 6, n);
        }
        return n + 8;
    }

    private String aaa(SFAbilityEntry sFAbilityEntry, double d) {
        if (sFAbilityEntry.cezs == SFAbilityEntry.Kind.CRAFTING_SKILL && rxd.aba((SFAbilityEntry)sFAbilityEntry)) {
            int n = SFSkillConstants.aad((float)d, false);
            if (d >= 100.0) {
                return nfb.cgni.fjh();
            }
            float f = SFSkillConstants.bxt(n + 1);
            return nfb.cgnh.aad(new nlg[]{new nly(qii.akx(f))}).fjh();
        }
        if (sFAbilityEntry.cezs == SFAbilityEntry.Kind.ABILITY && rxd.abc((SFAbilityEntry)sFAbilityEntry)) {
            float f = SFSkillConstants.akz((float)d);
            if (f >= 100.0f) {
                return nfb.cgng.fjh();
            }
            return nfb.cgnf.aad(new nlg[]{new nly(qii.akx(f + 20.0f))}).fjh();
        }
        return "";
    }

    private int fnq(int n) {
        boolean bl;
        boolean bl2 = this.cssp.pqo() != null && this.cssp.pqo().length() > 0;
        boolean bl3 = bl = this.cssq.pqo() != null && this.cssq.pqo().length() > 0;
        if (!bl2 && !bl) {
            this.yah();
            return n;
        }
        this.csso.bdx(nfb.cxod.fjh());
        this.csso.bew(false);
        this.csso.ahl(6, n);
        n += 16;
        n = qii.aaa(this.cssp, bl2, n);
        n = qii.aaa(this.cssq, bl, n);
        return n + 8;
    }

    private static int aaa(SFComponentText sFComponentText, boolean bl, int n) {
        sFComponentText.bew(!bl);
        if (!bl) {
            return n;
        }
        sFComponentText.ahl(6, n);
        int n2 = qii.aaa(sFComponentText);
        sFComponentText.ddx(n2);
        return n + n2;
    }

    private void yah() {
        this.csso.bew(true);
        this.cssp.bew(true);
        this.cssq.bew(true);
    }

    private int eje(int n) {
        if (this.cfbw.pqo() == null || this.cfbw.pqo().length() == 0) {
            this.cfbv.bew(true);
            this.cfbw.bew(true);
            return n;
        }
        this.cfbv.bdx(nfb.cgnc.fjh());
        this.cfbv.bew(false);
        this.cfbv.ahl(6, n);
        this.cfbw.bew(false);
        this.cfbw.ahl(6, n += 16);
        int n2 = qii.aaa(this.cfbw);
        this.cfbw.ddx(n2);
        return (n += n2) + 6;
    }

    private void aae(SFAbilityEntry sFAbilityEntry) {
        this.cjyz = null;
        this.vwx();
        nkh nkh2 = this.aap(sFAbilityEntry.cezv);
        this.asjh.aag(nkh2);
        this.asjh.ahm(64, 64);
        if (nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
            this.asjh.abi(64.0f / (float)nkh2.btxx.W, 64.0f / (float)nkh2.btxx.H);
        }
        this.cfbe.bdx(sFAbilityEntry.cezt);
        this.cfbf.bdx(nfb.cgmv.fjh());
        this.aaa((SFAbilityEntry)null, 0);
        this.cfbm.bdx("");
        this.cfbn.bdx("");
        this.cfbp.bdx("");
        this.cjzb.bdx("");
        this.cfbq.bdx("");
        this.cfbr.bdx("");
        this.cfbs.bdx("");
        this.cfbk.bdx("");
        this.cfbu.bdx("");
        this.uxz();
        this.cfbw.bdx(nfb.cgmu.aad(new nlg[]{new nly(sFAbilityEntry.cezt)}).fjh());
        int n = this.yag();
        this.cfbi.bew(true);
        n = this.eje(n);
        this.ayqw.ahm(this.ayqw.ovt(), Math.max(n, this.ovu()));
    }

    private void uxz() {
        this.cfbj.bew(true);
        this.cfbk.bew(true);
        this.cfbl.bew(true);
        this.cfbm.bew(true);
        this.ataw.bew(true);
        this.cfbn.bew(true);
        this.cfbo.bew(true);
        this.cfbp.bew(true);
        this.cjzb.bew(true);
        this.cfbq.bew(true);
        this.cfbr.bew(true);
        this.cfbs.bew(true);
        this.cfbt.bew(true);
        this.cfbu.bew(true);
        this.cssp.bdx("");
        this.cssq.bdx("");
        this.yah();
    }

    private int aaa(SFAbilityEntry sFAbilityEntry, int n) {
        boolean bl = sFAbilityEntry != null && (sFAbilityEntry.cezs == SFAbilityEntry.Kind.SCHOOL || sFAbilityEntry.cezs == SFAbilityEntry.Kind.WEAPON_CATEGORY);
        ArrayList<SFAbilityEntry> arrayList = new ArrayList<SFAbilityEntry>();
        if (bl) {
            List list = sFAbilityEntry.getChildren();
            for (int i = 0; i < list.size(); ++i) {
                SFAbilityEntry sFAbilityEntry2 = (SFAbilityEntry)list.get(i);
                if (sFAbilityEntry2.cezs != SFAbilityEntry.Kind.ABILITY || !sFAbilityEntry2.cezw.contains("Mastery")) continue;
                arrayList.add(sFAbilityEntry2);
            }
            Collections.sort(arrayList, new qxy(this));
        }
        this.cssn.clear();
        for (int i = 0; i < citn; ++i) {
            if (i >= arrayList.size() || i >= 4) {
                this.cfbg[i].aag(nkh.btxu);
                this.cfbg[i].bew(true);
                this.cfbh[i].bdx("");
                this.cfbh[i].bew(true);
                continue;
            }
            SFAbilityEntry sFAbilityEntry3 = (SFAbilityEntry)arrayList.get(i);
            int n2 = n + i * 22;
            this.cfbg[i].ahl(6, n2 + 2);
            this.cfbg[i].aag(sFAbilityEntry3.cezv);
            if (sFAbilityEntry3.cezv.btxx.W > 0 && sFAbilityEntry3.cezv.btxx.H > 0) {
                this.cfbg[i].abi(18.0f / (float)sFAbilityEntry3.cezv.btxx.W, 18.0f / (float)sFAbilityEntry3.cezv.btxx.H);
            }
            this.cfbg[i].bew(false);
            this.cfbh[i].ahl(30, n2);
            this.cfbh[i].bdx(qii.aac(sFAbilityEntry3, sFAbilityEntry3.cfaf));
            this.cfbh[i].bew(false);
            this.cssn.add(sFAbilityEntry3);
        }
        return Math.min(arrayList.size(), 4);
    }

    private int aaa(qjr qjr2, int n) {
        qjq[] qjqArray = qjr2 == null ? new qjq[]{} : qjr2.cfiu;
        for (int i = 0; i < citn; ++i) {
            if (i >= qjqArray.length || i >= 16) {
                this.cfbg[i].aag(nkh.btxu);
                this.cfbg[i].bew(true);
                this.cfbh[i].bdx("");
                this.cfbh[i].bew(true);
                continue;
            }
            qjq qjq2 = qjqArray[i];
            int n2 = n + i * 22;
            this.cfbg[i].ahl(6, n2 + 2);
            this.cfbg[i].aag(qjq2.cfil);
            if (qjq2.cfil.btxx.W > 0 && qjq2.cfil.btxx.H > 0) {
                this.cfbg[i].abi(18.0f / (float)qjq2.cfil.btxx.W, 18.0f / (float)qjq2.cfil.btxx.H);
            }
            this.cfbg[i].bew(false);
            this.cfbh[i].ahl(30, n2);
            this.cfbh[i].bdx(qjq2.cfik + " x" + qjq2.cfim);
            this.cfbh[i].bew(false);
        }
        return Math.min(qjqArray.length, 16);
    }

    public void aaa(qjr qjr2) {
        String string;
        if (qjr2 == null) {
            this.uya();
            return;
        }
        this.cssr = null;
        this.csss = qjr2;
        this.asjh.aag(qjr2.cfiq);
        this.asjh.ahm(64, 64);
        if (qjr2.cfiq.btxx.W > 0 && qjr2.cfiq.btxx.H > 0) {
            this.asjh.abi(64.0f / (float)qjr2.cfiq.btxx.W, 64.0f / (float)qjr2.cfiq.btxx.H);
        }
        this.cfbe.bdx(qjr2.cfio);
        this.cfbf.bdx(qjr2.buev);
        this.cfbq.bdx("");
        int n = this.yag();
        this.cfbi.ahl(6, n);
        this.cfbi.bew(false);
        n += 9;
        String string2 = qjr2.cfit ? "" : " (" + nfb.cgmp.fjh() + ")";
        String string3 = string = qjr2.cfir > 0.0 ? " " + qii.akx(qjr2.cfir) : "";
        String string4 = !qjr2.csvb ? "" : " - " + (qjr2.csvc ? nfb.cxnr.fjh() : nfb.cxns.fjh());
        this.cfbk.bdx(qjr2.cfis + string + string2 + string4);
        this.cfbp.bdx("");
        this.cjzb.bdx("");
        this.cfbq.bdx("");
        this.cfbr.bdx("");
        this.cfbs.bdx("");
        this.cfbu.bdx("");
        this.cfbm.bew(true);
        this.cfbl.bew(true);
        this.ataw.bew(true);
        this.cfbn.bew(true);
        this.cfbp.bew(true);
        this.cjzb.bew(true);
        this.cfbq.bew(true);
        this.cfbr.bew(true);
        this.cfbs.bew(true);
        this.cfbt.bew(true);
        this.cfbu.bew(true);
        this.cssp.bdx("");
        this.cssq.bdx("");
        this.yah();
        n = this.aaa(n, this.cfbj, nfb.cgmz.fjh(), this.cfbk);
        boolean bl = qjr2.cfiu.length > 0;
        this.cfbo.bdx(nfb.cgne.fjh());
        this.cfbo.bew(!bl);
        if (bl) {
            this.cfbo.ahl(6, n);
            n += 16;
        }
        int n2 = this.aaa(qjr2, n);
        if (bl) {
            n += n2 * 22 + 8;
        }
        this.cfbw.bdx(qjr2.cfip == null ? "" : qjr2.cfip);
        n = this.eje(n);
        this.ayqw.ahm(this.ayqw.ovt(), Math.max(n, this.ovu()));
    }

    private String aaf(SFAbilityEntry sFAbilityEntry) {
        if (!sFAbilityEntry.cfae) {
            return "";
        }
        hsf hsf2 = this.lyt().mfz().aofz.aag(sFAbilityEntry.cezr);
        if (hsf2 == null) {
            return "";
        }
        dhf dhf2 = hsf2.mkl();
        if (dhf2 == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : sdt.afg((dhf)dhf2).entrySet()) {
            nlg nlg2;
            nlg nlg3 = "Mana".equals(entry.getKey()) ? nfb.cgmq : (nlg2 = "Stamina".equals(entry.getKey()) ? nfb.cgmr : nfb.cxnu);
            if (stringBuilder.length() > 0) {
                stringBuilder.append("   ");
            }
            stringBuilder.append(nlg2.fjh()).append(": ").append(qii.akx(((Float)entry.getValue()).floatValue()));
        }
        return stringBuilder.toString();
    }

    private String aav(SFAbilityEntry sFAbilityEntry) {
        if (!sFAbilityEntry.cfae) {
            return "";
        }
        hsf hsf2 = this.lyt().mfz().aofz.aag(sFAbilityEntry.cezr);
        if (hsf2 == null) {
            return "";
        }
        dhf dhf2 = hsf2.mkl();
        if (!(dhf2 instanceof SFActiveSkill)) {
            return "";
        }
        axn[] axnArray = ((SFActiveSkill)dhf2).ilz();
        if (axnArray == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < axnArray.length; ++i) {
            hry hry2;
            ayp ayp2;
            if (!(axnArray[i] instanceof ayp) || (ayp2 = (ayp)axnArray[i]).cgf() != SFConstraintConstants.LockConfigTypes.LOCK_ITEMS_FOR_CONSUME || ayp2.byd() <= 0 || (hry2 = hry.cxk((int)ayp2.cgd())) == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(hry2.miq().fjh()).append(" x").append(ayp2.byd());
        }
        if (stringBuilder.length() == 0) {
            return "";
        }
        return nfb.ckhz.fjh() + ": " + stringBuilder.toString();
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    private void uya() {
        this.cssr = null;
        this.csss = null;
        this.cjyz = null;
        this.vwx();
        this.asjh.aag(nkh.btxu);
        this.cfbe.bdx("");
        this.cfbf.bdx("");
        this.aaa((SFAbilityEntry)null, 0);
        this.cfbm.bdx("");
        this.cfbn.bdx("");
        this.cfbp.bdx("");
        this.cjzb.bdx("");
        this.cfbq.bdx("");
        this.cfbr.bdx("");
        this.cfbs.bdx("");
        this.cfbk.bdx("");
        this.cfbu.bdx("");
        this.cfbw.bdx("");
        this.cfbi.bew(true);
        this.uxz();
        this.cfbv.bew(true);
        this.cfbw.bew(true);
        this.ayqw.ahm(this.ayqw.ovt(), this.ovu());
    }

    private static String akx(double d) {
        double d2 = (double)Math.round(d * 10.0) / 10.0;
        return String.valueOf(d2);
    }

    private static String aab(SFAbilityEntry sFAbilityEntry, double d) {
        String string = d > 0.0 ? "" : " (" + nfb.cgmo.fjh() + ")";
        return qii.akx(d) + " / " + qii.alr(qii.aay(sFAbilityEntry)) + string;
    }

    private static String aac(SFAbilityEntry sFAbilityEntry, double d) {
        String string = sFAbilityEntry.cfag == null ? "" : "  (Req " + qii.akx(sFAbilityEntry.cfag) + ")";
        return sFAbilityEntry.cezt + ": " + qii.akx(d) + " / " + qii.alr(qii.aay(sFAbilityEntry)) + string;
    }

    public void vmh() {
        if (this.cssr == null || this.cssr.cezr == null) {
            return;
        }
        double d = this.cssr.cfaf;
        this.cfbm.bdx(qii.aab(this.cssr, d));
        this.ataw.ahn((double)((float)(d / 100.0)));
        this.cfbn.bdx(this.aaa(this.cssr, d));
        for (int i = 0; i < this.cssn.size(); ++i) {
            SFAbilityEntry sFAbilityEntry = (SFAbilityEntry)this.cssn.get(i);
            this.cfbh[i].bdx(qii.aac(sFAbilityEntry, sFAbilityEntry.cfaf));
        }
    }

    private static String alr(double d) {
        return d >= 100.0 ? "100" : qii.akx(d);
    }

    private static double aay(SFAbilityEntry sFAbilityEntry) {
        if (sFAbilityEntry.cezs != SFAbilityEntry.Kind.CRAFTING_SKILL || sFAbilityEntry.cezr == null) {
            return 100.0;
        }
        jpv jpv2 = SFGuiManagerDarkfall.aoff.aofu;
        return jpv2 == null ? 100.0 : (double)jpv2.eqx(sFAbilityEntry.cezr.Type);
    }

    private static String aaa(Set ... setArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < setArray.length; ++i) {
            qii.aaa(stringBuilder, setArray[i]);
        }
        return stringBuilder.toString();
    }

    private static void aaa(StringBuilder stringBuilder, Set set) {
        Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" . ");
            }
            stringBuilder.append((String)iterator.next());
        }
    }

    public void lzw() {
        super.lzw();
        this.ayqx.ahm(this.ovt(), this.ovu());
        this.ayqw.ddw(this.ovt() - 25);
        this.cjyy.ahl(this.ayqw.ovt() - 6 - 74, 6);
        int n = 76;
        int n2 = this.ayqw.ovt() - n - 6 - 74 - 6;
        this.cfbe.ddw(n2);
        this.cfbf.ddw(n2);
        this.cfbq.ddw(n2);
        int n3 = this.ayqw.ovt() - 12;
        int n4 = n3 - 18 - 6;
        for (int i = 0; i < this.cfbh.length; ++i) {
            this.cfbh[i].ddw(n4);
        }
        this.cfbm.ddw(n3);
        this.cfbn.ddw(n3);
        this.cfbp.ddw(n3);
        this.cjzb.ddw(n3);
        this.cfbr.ddw(n3);
        this.cfbs.ddw(n3);
        this.cfbk.ddw(n3);
        this.cfbu.ddw(n3);
        this.cfbw.ddw(n3);
        this.cssp.ddw(n3);
        this.cssq.ddw(n3);
        this.csso.ddw(n3);
        this.cfbj.ddw(n3);
        this.cfbl.ddw(n3);
        this.cfbo.ddw(n3);
        this.cfbt.ddw(n3);
        this.cfbv.ddw(n3);
        this.ataw.ddw(n3);
        this.cfbi.ddw(n3);
        this.cfbi.abi((float)n3 / 32.0f, 0.03125f);
        if ((this.cssr != null || this.csss != null) && !this.csst && this.ouu()) {
            this.csst = true;
            this.axfv.axkj.aag(this.cssu);
        }
    }

    public boolean cww(int n) {
        return this.ayqx.ddz(n);
    }

    private nkh aap(nkh nkh2) {
        if (nkh2 == null || nkh2.btxv == null || !nkh2.btxv.endsWith(cihv)) {
            return nkh2;
        }
        nkh nkh3 = (nkh)this.cihw.get(nkh2.btxv);
        if (nkh3 == null) {
            nkh3 = new nkh(64, 64, nkh2.btxv.substring(0, nkh2.btxv.length() - cihv.length()) + ".dds");
            this.cihw.put(nkh2.btxv, nkh3);
        }
        return nkh3;
    }

    static int aaw(SFAbilityEntry sFAbilityEntry) {
        if (sFAbilityEntry == null || !sFAbilityEntry.wbh()) {
            return 0;
        }
        return SFGuiItemClass.cxg((int)sFAbilityEntry.cezr.Type);
    }

    void vwx() {
        if (this.cjyy == null) {
            return;
        }
        int n = qii.aaw(this.cjyz);
        if (n == 0) {
            this.cjyy.bew(true);
            return;
        }
        boolean bl = this.lyt().ceyz.ejb(n);
        this.cjyy.setText(bl ? nfb.ckir.fjh() : nfb.ckiq.fjh());
        this.cjyy.bew(false);
    }

    public void cnd() {
        super.cnd();
        this.cjyy.pti().aaa(true, (ndm)this.cjza);
        this.lyt().ceyz.uxs().aaa(true, (ndm)this.cjzc);
    }

    public void cne() {
        this.cjyy.pti().aaa(false, (ndm)this.cjza);
        this.lyt().ceyz.uxs().aaa(false, (ndm)this.cjzc);
        super.cne();
    }
}

