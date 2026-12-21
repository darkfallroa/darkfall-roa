// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.darkfall.ActionObservers;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentEmotePanel;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iqt
extends kay {
    private final ndk arnk = new iqu(this);
    private final ActionObservers arnl = new iqv(this);
    private final ndk arnm = new iqw(this);
    private final ndk ctpc = new iqx(this);
    private final ndk ctpd = new iqy(this);
    private final ndk ctpe = new iqz(this);
    private final lft arno;
    private kvo arnp;
    private kvo aloe;
    private kvo arnq;
    private boolean apuf = true;
    private final ArrayList arnr;
    private ArrayList arns = ner.rzj();
    private final SFPoint arnt = new SFPoint(2, 0);
    private lmr armt;
    ira ctpf = null;
    boolean ctpg = false;
    private ira ctph = null;
    private boolean ctpi = false;
    private ira ctpj = null;
    private boolean ctpk = false;
    ira ctpl = null;
    private ira ctpm = null;
    jte ctpn = null;
    static final kuw ctpo = new kuw(nfb.bqlc);
    private static final kuw ctpp = new kuw(nfb.bqlh);
    boolean ctpq = false;
    private static final long ctpr = 250L;
    private static final long ctps = 90L;
    private ira ctpt;
    private long ctpu;
    private ira ctpv;
    private ira ctpw;
    private kqg ctpx;
    private long ctpy;
    private final ndk ctpz = new sac(this);
    private final ndk ctqa = new sad(this);
    SFColorRGBA arnu = new SFColorRGBA(new Color(179, 179, 179));
    private SFColorRGBA arnv = new SFColorRGBA(new Color(255, 210, 67));
    private kvo arnw;
    private kvo arnx;
    private final ndk arny = new sae(this);
    private kvo ctqb;
    private kvo ctqc;
    private SFComponentText ctqd;
    private final ndk ctqe = new rzz(this);

    void yej() {
        boolean bl;
        SFGuiDarkfall sFGuiDarkfall = this.nhl();
        if (this.ctpx != null && sFGuiDarkfall.yot() != this.ctpx) {
            this.ctpv = this.ctpw;
            this.ctpw = null;
            this.ctpx = null;
        }
        ira ira2 = null;
        if (sFGuiDarkfall.mgd() && this.nhm()) {
            for (ira ira3 : this.arnr) {
                if (ira3.arol == null || !ira3.arol.ovs() || !ira3.arol.ovz()) continue;
                ira2 = ira3;
                break;
            }
        }
        long l = System.currentTimeMillis();
        ira ira4 = ira2;
        if (ira2 != this.ctpv) {
            this.ctpv = null;
        } else {
            ira2 = null;
        }
        if (ira2 != this.ctpt) {
            this.ctpt = ira2;
            this.ctpu = l;
        }
        if (ira2 != null && ira2 != this.ctpw) {
            boolean bl2 = bl = this.ctpx != null;
            if ((bl || sFGuiDarkfall.yot() == null) && (bl || l - this.ctpu >= 90L)) {
                this.aaa(ira2, ira2.arol);
                this.ctpy = 0L;
            }
            if (bl || sFGuiDarkfall.yot() == null) {
                return;
            }
        }
        if (this.ctpx == null) {
            return;
        }
        boolean bl3 = bl = ira4 != null && ira4 == this.ctpw || this.ctpx.ovz();
        if (bl) {
            this.ctpy = 0L;
            return;
        }
        if (this.ctpy == 0L) {
            this.ctpy = l;
        } else if (l - this.ctpy >= 250L) {
            sFGuiDarkfall.ozv();
            this.ctpw = null;
            this.ctpx = null;
            this.ctpy = 0L;
        }
    }

    static int aaa(kqg kqg2, String string) {
        String[] stringArray = kqg2.qhp();
        if (stringArray == null || string == null) {
            return -1;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            if (!string.equals(stringArray[i])) continue;
            return i;
        }
        return -1;
    }

    void yek() {
        if (this.ctph == null || this.ctph.arol == null) {
            return;
        }
        boolean bl = this.nhl().crie.xwo();
        if (bl) {
            this.ctph.arol.arop.abn(sfh.aac((nde)this.axfv.axkj));
            this.ctpi = true;
        } else if (this.ctpi) {
            this.ctph.arol.arop.abn(this.arnu);
            this.ctpi = false;
        }
    }

    void yel() {
        if (this.ctpj == null || this.ctpj.arol == null) {
            return;
        }
        boolean bl = this.nhl().crie.xwp();
        if (bl) {
            this.ctpj.arol.arop.abn(sfh.aac((nde)this.axfv.axkj));
            this.ctpk = true;
        } else if (this.ctpk) {
            this.ctpj.arol.arop.abn(this.arnu);
            this.ctpk = false;
        }
    }

    public iqt(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, ndk ndk2) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, SFSize.btwg);
        ira ira2;
        ira ira3;
        ira ira4;
        SFGuiManagerDarkfall sFGuiManagerDarkfall = sFGuiDarkfall.mfz();
        this.arnr = new ArrayList();
        hpj hpj2 = this.nhl().annr;
        ira ira5 = new ira(nfb.bqxu, this.arnk, hpj2.amnt, null);
        ira5.abnr = new ArrayList();
        ira5.abnr.add(new ira(nfb.bqvs, sFGuiDarkfall.anst.amma, hpj2.amnt, (lmi)lll.bddc));
        ira5.abnr.add(new ira(nfb.bqvz, sFGuiManagerDarkfall.aofz.aumr.aome, hpj2.amnd, (lmi)lll.bdck));
        ira5.abnr.add(new ira(nfb.bqvw, sFGuiDarkfall.antb.amma, hpj2.amny, (lmi)lll.bddg));
        ira5.abnr.add(new ira(nfb.bqxv, sFGuiDarkfall.antl.amma, null, (lmi)lll.bddj));
        ira5.abnr.add(new ira(nfb.cxpt, sFGuiDarkfall.crhz.amma, null, (lmi)lll.cxda));
        this.arnr.add(ira5);
        this.ctph = ira5;
        nki nki2 = new nki(28, 28, "gui/main_menu/crafting.dds", "gui/main_menu/crafting.dds", true, true);
        this.ctpf = ira4 = new ira(nfb.bqxw, this.arnk, nki2, null);
        ira4.abnr = new ArrayList();
        ira4.abnr.add(new ira(nfb.bqxw, sFGuiDarkfall.anum.anzf, null, (lmi)lll.bdcr));
        ira4.abnr.add(new ira(nfb.bqxx, sFGuiDarkfall.anub.amma, null, (lmi)lll.bddk));
        this.arnr.add(ira4);
        this.ctpl = ira3 = new ira(nfb.cgnm, sFGuiDarkfall.ceyy.amma, hpj2.amnw, (lmi)lll.cgli);
        this.arnr.add(ira3);
        this.ctpj = new ira(nfb.cipy, sFGuiDarkfall.ciht.amma, hpj2.cihs, (lmi)lll.cipr);
        this.arnr.add(this.ctpj);
        ira ira6 = new ira(nfb.bqxz, this.arnk, hpj2.amnl, null);
        ira6.abnr = new ArrayList();
        ira6.abnr.add(new ira(nfb.bqwg, sFGuiDarkfall.anrr.amma, hpj2.amnl, (lmi)lll.bdct));
        ira6.abnr.add(new ira(nfb.bqwi, sFGuiDarkfall.anrq.amma, hpj2.amng, (lmi)lll.bdcn));
        ira6.abnr.add(new ira(nfb.bqwj, sFGuiDarkfall.anrx.amma, hpj2.amnh, (lmi)lll.bdco));
        ira6.abnr.add(new ira(nfb.bqvy, sFGuiDarkfall.anur.anym, hpj2.amnf, (lmi)lll.bdcm));
        this.arnr.add(ira6);
        this.arnr.add(new ira(nfb.bqyf, sFGuiDarkfall.antu.amks, hpj2.amnm, (lmi)lll.bdcu));
        ira ira7 = new ira(nfb.bqya, this.arnk, hpj2.amnz, null);
        ira7.abnr = new ArrayList();
        ira7.abnr.add(new ira(nfb.bqvv, sFGuiDarkfall.ante.amma, hpj2.amnz, (lmi)lll.bddi));
        ira7.abnr.add(new ira(nfb.bqvx, sFGuiDarkfall.ansl.amma, hpj2.amnr, (lmi)lll.bdcy));
        this.arnr.add(ira7);
        this.arnr.add(new ira(nfb.chiv, sFGuiDarkfall.cgyl.amma, hpj2.cgxv, (lmi)lll.chiu));
        this.arnr.add(new ira(nfb.bqwd, sFGuiDarkfall.anse.amma, hpj2.amnk, (lmi)lll.bdcs));
        this.arnr.add(new ira(nfb.bqwh, sFGuiDarkfall.ansm.amma, hpj2.amns, (lmi)lll.bdcz));
        this.arnr.add(new ira(nfb.bqwa, sFGuiDarkfall.anry.amma, hpj2.amni, (lmi)lll.bdcq));
        ira ira8 = new ira(nfb.bqyb, this.arnk, hpj2.amnj, null);
        ira8.abnr = new ArrayList();
        ira8.abnr.add(new ira(nfb.bqyc, sFGuiDarkfall.anrs.amma, null, (lmi)lll.bddr));
        ira8.abnr.add(new ira(nfb.bqyd, sFGuiDarkfall.anrs.aad(SFComponentEmotePanel.Tab.SKINS), null, (lmi)lll.bddl));
        ira8.abnr.add(new ira(nfb.bqvt, sFGuiDarkfall.anrs.aad(SFComponentEmotePanel.Tab.TITLES), null, (lmi)lll.bddd));
        ira8.abnr.add(new ira(nfb.bqye, sFGuiDarkfall.anrs.aad(SFComponentEmotePanel.Tab.EFFECTS), null, (lmi)lll.bddm));
        this.arnr.add(ira8);
        this.arnr.add(new ira(nfb.bqyg, sFGuiDarkfall.antw.amma, hpj2.amnn, (lmi)lll.bdcv));
        this.arnr.add(new ira(nfb.bqyh, sFGuiDarkfall.antx.amma, hpj2.amnp, (lmi)lll.bdcw));
        if (SFDarkfallConfig.dep.isAdmin()) {
            ira2 = new ira(nfb.bqyi, this.arnk, new nki(28, 28, "gui/main_menu/mainmenu_button_admin.dds", "gui/main_menu/mainmenu_button_admin.dds", true, true), null);
            ira2.abnr = new ArrayList();
            ira2.abnr.add(new ira(nfb.cxpv, this.ctpd, null, (lmi)lll.bddq));
            ira2.abnr.add(new ira(nfb.cxpw, this.ctpe, null, null));
            this.arnr.add(ira2);
        }
        this.arnr.add(new ira(nfb.bqwk, this.arnm, hpj2.amnv, null));
        this.ctpm = new ira(nfb.cxpl, this.ctpc, hpj2.crgl, null);
        this.arnr.add(this.ctpm);
        ira2 = this.nhl().awyr;
        hpj hpj3 = this.nhl().annr;
        int n = this.arnt.X + 40;
        int n2 = this.arnt.Y;
        this.arnp = new kvo((kbr)((Object)this.nhl()), null, new SFPoint(n, n2), new SFSize(4, 36), nkh.btxu);
        this.aal(this.arnp);
        this.aloe = new kvo((kbr)((Object)this.nhl()), null, new SFPoint(n, n2), new SFSize(4, 36), nkh.btxu);
        this.aal(this.aloe);
        this.arnq = new kvo((kbr)((Object)this.nhl()), null, new SFPoint(n, n2), new SFSize(4, 36), nkh.btxu);
        this.aal(this.arnq);
        n = this.arnt.X;
        n2 = this.arnt.Y + 4;
        this.arno = new lft(this.axfv, null, new SFPoint(n, n2), hpj3.amnb.btyc, SFControlButton.Mode.Click, (lcp)ira2, hpj3.amnb);
        this.arno.pti().aaa(true, (ndm)ndk2);
        this.aal((SFComponent)this.arno);
        if (this.apuf) {
            this.nhi();
        } else {
            this.nhj();
        }
        this.armt = new lmr(sFGuiDarkfall.mfz().aohh);
        this.bal(true);
    }

    public void nhh() {
        if (this.apuf) {
            this.nhj();
        } else {
            this.nhi();
        }
    }

    private void nhi() {
        this.apuf = true;
        int n = this.arnr.size();
        int n2 = 1;
        int n3 = 0;
        for (ira ira2 : this.arnr) {
            if (ira2 == this.ctpm && !this.yen()) continue;
            n3 += ira2.aroj.btyc.W + 12;
        }
        SFSize sFSize = new SFSize(28, 28);
        this.aak(new SFSize(50 + n3, 36));
        this.aloe.ahm(n3, 36);
        int n4 = this.arnp.ovn() + 4;
        if (!this.arns.isEmpty()) {
            assert (this.aloe != null);
            this.arnp.aag(this.nhl().annr.ammy);
            this.aloe.aag(this.nhl().annr.ammz);
            this.aloe.ddu(n4);
            this.arnq.aag(this.nhl().annr.amna);
            this.arnq.ddu(n4 + this.aloe.ovt());
            for (lft lft2 : this.arns) {
                lft2.bew(false);
            }
            this.yeo();
            this.nhk();
            this.yeq();
            return;
        }
        this.arnp.aag(this.nhl().annr.ammy);
        this.aloe.aag(this.nhl().annr.ammz);
        this.aloe.ddu(n4);
        this.arnq.aag(this.nhl().annr.amna);
        this.arnq.ddu(n4 + this.aloe.ovt());
        lcp lcp2 = this.nhl().awyr;
        int n5 = 0;
        n5 = 0;
        int n6 = this.arnt.Y + 3;
        for (int i = 0; i < n2; ++i) {
            int n7 = this.arnt.X + 47;
            for (int j = 0; j < n; ++j) {
                ira ira3 = (ira)this.arnr.get(n5);
                if (n5 >= this.arnr.size()) break;
                irb irb2 = new irb(this.axfv, null, new SFPoint(n7, n6), sFSize, SFControlButton.Mode.Click, lcp2, ira3.aroj);
                if (ira3.isGroup()) {
                    ira ira4 = ira3;
                    irb irb3 = irb2;
                    irb2.pti().aaa(true, (ndm)new saa(this, ira4, irb3));
                } else {
                    irb2.pti().aaa(true, (ndm)ira3.aroi);
                }
                this.arns.add(irb2);
                irb2.aak(irb2.pvw().btyc);
                ira3.arol = irb2;
                ira3.arom = irb2.ovm();
                ira3.aron = irb2.ovl();
                irb2.aab(true, irb2.arop);
                irb2.arop.abn(this.arnu);
                this.aal((SFComponent)irb2);
                n7 += irb2.pvw().btyc.W + 12;
                ++n5;
            }
            n6 += sFSize.H + 1;
        }
        nkh nkh2 = new nkh(SFPoint.ZERO, new SFSize(36, 36), "gui/village/circle_center.dds", true, true);
        this.arnx = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(12, 12), nkh2);
        this.arnx.abw(new SFColorRGBA(new Color(255, 210, 67)));
        this.arnx.bew(true);
        this.aal(this.arnx);
        this.arnw = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(8, 8), nkh2);
        this.arnw.abw(new SFColorRGBA(new Color(220, 60, 60)));
        this.arnw.bew(true);
        this.aal(this.arnw);
        this.ctqc = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(14, 14), nkh2);
        this.ctqc.abw(new SFColorRGBA(new Color(255, 210, 67)));
        this.ctqc.bew(true);
        this.aal(this.ctqc);
        this.ctqb = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(12, 12), nkh2);
        this.ctqb.abw(new SFColorRGBA(new Color(220, 60, 60)));
        this.ctqb.bew(true);
        this.aal(this.ctqb);
        this.ctqd = new SFComponentText(this.axfv, null, SFPoint.ZERO, new SFSize(12, 12), (kwy)new kxa(this.nhl().awtk.awim, new SFColorRGBA(new Color(255, 255, 255)), SFComponentText.ALIGNMENT_X.CENTER, SFComponentText.ALIGNMENT_Y.MIDDLE), "!");
        this.ctqd.bew(true);
        this.aal(this.ctqd);
        this.yeo();
        this.nhk();
        this.yeq();
    }

    public void yem() {
        if (this.apuf) {
            this.nhi();
        }
        if (!this.yen() && this.ctpn != null && this.ctpn.mfc()) {
            this.ctpn.mff();
        }
    }

    boolean yen() {
        sgq sgq2 = this.nhl().mfz() == null ? null : this.nhl().mfz().crkm;
        return sgq2 != null && sgq2.yms();
    }

    private void yeo() {
        if (this.ctpm != null && this.ctpm.arol != null) {
            this.ctpm.arol.bew(!this.yen());
        }
    }

    void yep() {
        if (!this.yen()) {
            return;
        }
        if (this.ctpn != null && this.ctpn.mfc()) {
            this.ctpn.mfd();
            return;
        }
        this.ctpn = new jte(this.nhl(), "SURVEY", nfb.cxpm, nfb.cxpn, new kuw[]{ctpo, ctpp}, ctpp, (ndk)new sab(this));
        this.ctpn.mfe();
    }

    private void nhj() {
        this.apuf = false;
        if (!this.arns.isEmpty()) {
            this.arnp.aag(nkh.btxu);
            this.aloe.aag(nkh.btxu);
            this.arnq.aag(nkh.btxu);
            for (lft lft2 : this.arns) {
                lft2.bew(true);
            }
        }
        if (this.arnw != null) {
            this.arnw.bew(true);
        }
        if (this.arnx != null) {
            this.arnx.bew(true);
        }
        this.bze(false);
        this.aak(new SFSize(28, 30));
    }

    void yeq() {
        boolean bl;
        ira ira22;
        if (this.ctqb == null || this.ctqc == null || this.ctqd == null) {
            return;
        }
        ira ira3 = null;
        for (ira ira22 : this.arnr) {
            if (ira22.arok == null || !ira22.arok.equals(lll.chiu)) continue;
            ira3 = ira22;
            break;
        }
        boolean bl2 = bl = !this.nhl().mfz().aogl.ylr().isEmpty();
        if (!this.apuf || !bl || ira3 == null || ira3.arol == null || ira3.arol.ovr()) {
            this.bze(false);
            return;
        }
        ira22 = ira3.arol.ovm();
        SFSize sFSize = ira3.arol.ovl();
        int n = this.ctqc.ovt();
        int n2 = this.ctqc.ovu();
        int n3 = ira22.X + sFSize.W - n + 2;
        int n4 = ira22.Y + sFSize.H - n2 + 2;
        this.ctqc.abk(new SFPoint(n3, n4));
        int n5 = n3 + (n - this.ctqb.ovt()) / 2;
        int n6 = n4 + (n2 - this.ctqb.ovu()) / 2;
        this.ctqb.abk(new SFPoint(n5, n6));
        this.ctqd.abk(new SFPoint(n5, n6));
        this.bze(true);
    }

    private void bze(boolean bl) {
        if (this.ctqc != null) {
            this.ctqc.bew(!bl);
        }
        if (this.ctqb != null) {
            this.ctqb.bew(!bl);
        }
        if (this.ctqd != null) {
            this.ctqd.bew(!bl);
        }
    }

    void nhk() {
        ira ira2 = null;
        for (ira ira3 : this.arnr) {
            if (ira3.arok == null || !ira3.arok.equals(lll.bdcv)) continue;
            ira2 = ira3;
            break;
        }
        if (ira2 == null || ira2.arol == null) {
            return;
        }
        List list = this.nhl().mfz().aogp.onh();
        boolean bl = list != null && !list.isEmpty();
        hpj hpj2 = this.nhl().annr;
        ira2.arol.aaa(bl ? hpj2.amno : hpj2.amnn);
        if (this.arnw == null || this.arnx == null) {
            return;
        }
        if (!this.apuf || !bl) {
            this.arnw.bew(true);
            this.arnx.bew(true);
            return;
        }
        SFPoint sFPoint = ira2.arol.ovm();
        SFSize sFSize = ira2.arol.ovl();
        int n = this.arnx.ovt();
        int n2 = this.arnx.ovu();
        int n3 = this.arnw.ovt();
        int n4 = this.arnw.ovu();
        int n5 = sFPoint.X + sFSize.W - n + 2;
        int n6 = sFPoint.Y + sFSize.H - n2 + 2;
        this.arnx.abk(new SFPoint(n5, n6));
        this.arnw.abk(new SFPoint(n5 + (n - n3) / 2, n6 + (n2 - n4) / 2));
        this.arnx.bew(false);
        this.arnw.bew(false);
    }

    void aaa(ira ira2, irb irb2) {
        List<ira> list = ira2.isGroup() ? ira2.abnr : Collections.singletonList(ira2);
        String[] stringArray = new String[list.size()];
        ndk[] ndkArray = new ndk[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            ira ira3 = list.get(i);
            stringArray[i] = ira3.aroh.fjh();
            ndkArray[i] = ira3.aroi;
        }
        this.nhl().aaa((SFComponent)irb2, stringArray, ndkArray);
        this.ctpw = ira2;
        this.ctpx = this.nhl().yot();
        this.ctpy = 0L;
    }

    void aaf(lmi lmi2) {
        if (lmi2 == null) {
            return;
        }
        for (ira ira2 : this.arnr) {
            if (ira2.arol == null || ira2.isGroup() || ira2.arok == null || !ira2.arok.equals(lmi2)) continue;
            boolean bl = this.aag(lmi2);
            SFColorRGBA sFColorRGBA = bl ? this.arnv : this.arnu;
            ira2.arol.arop.abn(sFColorRGBA);
            SFSize sFSize = new SFSize(ira2.aron.W + 4, ira2.aron.H + 4);
            SFPoint sFPoint = new SFPoint(ira2.arom.X - 2, ira2.arom.Y - 2);
            ira2.arol.abk(bl ? sFPoint : ira2.arom);
            ira2.arol.aak(bl ? sFSize : ira2.aron);
        }
    }

    private boolean aag(lmi lmi2) {
        if (lmi2.equals(lll.bdck)) {
            return !this.nhl().anru.mfm();
        }
        if (lmi2.equals(lll.bddc)) {
            return this.nhl().anst.mfm();
        }
        if (lmi2.equals(lll.bddg)) {
            return this.nhl().antb.mfm();
        }
        if (lmi2.equals(lll.bdde)) {
            return this.nhl().ansx.mfm();
        }
        if (lmi2.equals(lll.bddf)) {
            return this.nhl().ansy.mfm();
        }
        if (lmi2.equals(lll.cgli)) {
            return this.nhl().ceyy.mfm();
        }
        if (lmi2.equals(lll.bdct)) {
            return this.nhl().anrr.mfm();
        }
        if (lmi2.equals(lll.bdcu)) {
            return this.nhl().antu.mfc();
        }
        if (lmi2.equals(lll.bdcv)) {
            return this.nhl().antw.mfm();
        }
        if (lmi2.equals(lll.bdcw)) {
            return this.nhl().antx.mfm();
        }
        if (lmi2.equals(lll.chiu)) {
            return this.nhl().cgyl.mfm();
        }
        if (lmi2.equals(lll.bdda)) {
            return this.nhl().ansu.mfm();
        }
        if (lmi2.equals(lll.bdcn)) {
            return this.nhl().anrq.mfm();
        }
        if (lmi2.equals(lll.bdco)) {
            return this.nhl().anrx.mfm();
        }
        if (lmi2.equals(lll.bddi)) {
            return this.nhl().ante.mfm();
        }
        if (lmi2.equals(lll.bdcy)) {
            return this.nhl().ansl.mfm();
        }
        if (lmi2.equals(lll.bdcm)) {
            return this.nhl().anur.bii();
        }
        if (lmi2.equals(lll.bdcs)) {
            return this.nhl().anse.mfm();
        }
        if (lmi2.equals(lll.bdcu)) {
            return this.nhl().antu.mfc();
        }
        if (lmi2.equals(lll.bdcz)) {
            return this.nhl().ansm.mfm();
        }
        if (lmi2.equals(lll.bdcq)) {
            return this.nhl().anry.mfm();
        }
        if (lmi2.equals(lll.bddr) || lmi2.equals(lll.bddl) || lmi2.equals(lll.bddd) || lmi2.equals(lll.bddm)) {
            return this.nhl().anrs.mfm();
        }
        if (lmi2.equals(lll.bdcr)) {
            return this.nhl().ansa.mfm();
        }
        if (lmi2.equals(lll.bddq)) {
            return this.nhl().antm.mfm();
        }
        return false;
    }

    protected final SFGuiDarkfall nhl() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    public boolean nhm() {
        return this.apuf;
    }

    public void lzu() {
        SFPoint sFPoint = this.ovk();
        if (this.aab((SFComponent)this.arno, sFPoint)) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.nhl().axba, nfb.bqwm.fjh()));
            this.axfv.aaa(null, linkedList);
            return;
        }
        int n = this.arns.size();
        for (int i = 0; i < n; ++i) {
            lft lft2 = (lft)this.arns.get(i);
            if (!this.aab((SFComponent)lft2, sFPoint)) continue;
            if (i < this.arnr.size()) {
                return;
            }
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(new kdu(this.nhl().axba, ((ira)this.arnr.get((int)i)).aroh.fjh()));
            this.axfv.aaa(null, linkedList);
            return;
        }
        super.lzu();
    }

    public void cne() {
        super.cne();
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.axfv.axkj.rym().aaa(bl, (ndm)this.ctqa);
        this.axfv.axkj.rym().aaa(bl, (ndm)this.ctpz);
        this.axfv.oyv().aaa(bl, (ndm)this.ctpz);
        ActionObservers.EVENT.BACKPACK.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.PAPERDOLL.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.VITALSTATS.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.SKILLS.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.SPELLS.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.JOURNAL.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.CLANS.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.CONQUEST.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.WORLDMAP.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.MINIMAP.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.HOTBAR.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.OPTIONS.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.PARTY.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.HELP.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.CHAT.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.TASKS.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.DELIVERIES.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.CRAFTING.registerObserver(bl, (ndk)this.arnl);
        ActionObservers.EVENT.ANNOUNCEMENTS.registerObserver(bl, (ndk)this.arnl);
        if (SFDarkfallConfig.dep.isAdmin()) {
            ActionObservers.EVENT.ADMIN.registerObserver(bl, (ndk)this.arnl);
        }
        this.nhl().mfz().aogp.ong().aaa(bl, (ndm)this.arny);
        this.nhl().mfz().aogl.omt().aaa(bl, (ndm)this.ctqe);
    }
}

