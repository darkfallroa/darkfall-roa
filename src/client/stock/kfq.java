// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentClanCreationForm$alignmentIcons;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.charactereffects.SFComponentClanOverview$alignmentIcons;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kfq
extends kuh {
    static final kuw axyf = new kuw(nfb.bqla);
    static final kuw axyg = new kuw(nfb.bqlb);
    kdw axyh;
    private static final int cfvv = 20;
    private static final int cfvw = 130;
    private static final int cfvx = 20;
    private static final int cfvy = 26;
    private static final int cfvz = 18;
    private static final int cfwa = 22;
    private static final int cfwb = 4;
    private static final int cfwc = 14;
    private static final int cfwd = 16;
    private static final int cfwe = 90;
    private static final int cfwf = 8;
    private static final int cfwg = 20;
    private static final int cfwh = 12;
    private static final int cfwi = 20;
    private static final int cfwj = 4;
    private static final int cfwk = 140;
    private static final int cfwl = 16;
    private static final int cfwm = 36;
    private static final int cfwn = 32;
    private static final int cfwo = 150;
    private static final int cfwp = 30;
    private static final double cfwq = 0.36;
    private static final String cfwt = " \u00b7 ";
    private final ndk axyi = new kfr(this);
    private final ndk axyj = new kft(this);
    private static final long clhh = 5000L;
    lfp aqde;
    long clhi;
    private final ndk clhj = new kfu(this);
    private final ndk axyk = new kfv(this);
    final ndk axyl = new kfw(this);
    private final ndk axym = new kfx(this);
    private final ndk axyn = new kfy(this);
    private final ndk axyo = new kfz(this);
    private int auun = -1;
    private int autq = -1;
    SFGuiDarkfall anzq;
    private SFComponentText axyp;
    private SFComponentText axyr;
    private SFComponentText cfwv;
    private SFComponentText axyq;
    private SFComponentText axyu;
    private kvp axys;
    private SFComponentText cfww;
    private kuz axxr;
    private SFComponentText chpz;
    private SFComponentText axyt;
    private sjm cwge;
    jlt axvx;
    ldc axyv;
    private SFComponentText axyw;
    lfp axyx;
    private SFComponentText cwgf;
    private lfp axyy;
    private lfp axyz;
    private lfp axza;
    public static final String axzc = "gui/clan_window/alignment_icons.dds";
    private final ndk cwgg = new rcj(this);

    private void wfm() {
        if (this.aqde == null) {
            return;
        }
        this.clhi = 0L;
        boolean bl = this.axvx != null && this.anzq.mfz().aofz.bte(this.axvx.autk);
        this.aqde.setText(bl ? nfb.clip.fjh() : nfb.cgpy.fjh());
        this.aqde.bga(false);
        this.aqde.bew(SFComponentBrowseClans.umg());
    }

    void wfn() {
        if (this.clhi == 0L || System.currentTimeMillis() < this.clhi) {
            return;
        }
        this.clhi = 0L;
        if (this.aqde != null) {
            this.aqde.bga(false);
        }
    }

    void aab(boolean bl, SFRaceAlliance sFRaceAlliance) {
        Set set2;
        if (!bl || sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            set2 = SFRaceAlliance.UNKNOWN.getEligibleRaceTypesForClan(false);
            if (this.chpz != null) {
                this.chpz.bdx(nfb.chqf.fjh());
            }
        } else {
            set2 = sFRaceAlliance.getEligibleRaceTypesForClan(true);
            if (this.chpz != null) {
                this.chpz.bdx(sFRaceAlliance.getDisplayUtterance().fjh());
            }
        }
        Set set3 = this.axvx != null && this.axvx.anz != null && !this.axvx.anz.isEmpty() ? this.axvx.anz : set2;
        this.axxr.ddw(kuz.ekm(set2.size()));
        this.axxr.aax(set2);
        this.axxr.aay(set3);
        this.axxr.bew(false);
    }

    void deo(int n) {
        if (this.axvx == null) {
            return;
        }
        this.anzq.mfz().aofz.aab(this.axvx.autk, n, this.axvx.amo);
        this.anzq.mfz().aofz.bki(this.axvx.autk);
    }

    private void yov() {
        if (this.axyx == null) {
            return;
        }
        boolean bl = this.anzq.mfz().aofz.obg().contains((Object)SFClanRole.DIPLOMAT);
        this.axyx.bga(!bl);
        if (this.cwgf != null) {
            this.cwgf.bew(bl);
        }
    }

    private void bfo(boolean bl) {
        int n = 0;
        if (bl && this.axvx != null) {
            n = this.anzq.mfz().aofz.bkj(this.axvx.autk);
        }
        if (this.axyy != null) {
            this.axyy.bew(!bl || n != 0);
        }
        if (this.axyz != null) {
            this.axyz.bew(!bl || n != 1);
        }
        if (this.axza != null) {
            this.axza.bew(!bl || n != 2);
        }
    }

    void bfp(boolean bl) {
        SFComponentClanCreationForm$alignmentIcons sFComponentClanCreationForm$alignmentIcons = bl ? SFComponentClanCreationForm$alignmentIcons.Lawful : SFComponentClanCreationForm$alignmentIcons.Lawless;
        this.axys.bdq(sFComponentClanCreationForm$alignmentIcons.name());
        this.axys.aag(new nkh(32 * sFComponentClanCreationForm$alignmentIcons.ordinal(), 0, 32, 32, axzc));
        this.axys.bew(false);
        this.cfww.bdx(sFComponentClanCreationForm$alignmentIcons.name());
    }

    public kfq(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        int n;
        this.anzq = sFGuiDarkfall;
        kwz kwz2 = new kwz(new kbp("Arial", 13, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        kwz kwz3 = new kwz(new kbp("Arial", 10, 800, false), sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        kwz kwz4 = new kwz(new kbp("Arial", 10, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        kwz kwz5 = new kwz(new kbp("Arial", 11, 800, false), new SFColorRGBA(new Color(198, 178, 132)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        kwz kwz6 = new kwz(new kbp("Arial", 9, 800, false), sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        kwz kwz7 = new kwz(new kbp("Arial", 10, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        int n2 = sFSize.W - 40;
        int n3 = 30;
        int n4 = (int)Math.round((double)n2 * 0.36) - n3 / 2;
        int n5 = n2 - n3 - n4;
        int n6 = 20;
        int n7 = 20 + n4 + n3;
        boolean bl = sFGuiDarkfall.mfz().aofz.oal();
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, new nkh(SFPoint.ZERO, new SFSize(512, 512), "gui/background/background2.dds", true, true));
        this.aal(kvo2);
        kvo kvo3 = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(20, 2), new SFSize(n2, 1), sFGuiDarkfall.annr.awhl);
        this.aal(kvo3);
        kvo3.abw(sjj.cwbu);
        int n8 = 10;
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(20, n8), new SFSize(130, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cgpx.fjh());
        this.aal(lfp2);
        lfp2.pti().aaa(true, new kga(this));
        this.axyp = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, n8 += 26), new SFSize(n2, 26), kwz2, "");
        this.aal(this.axyp);
        this.axyr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, n8 += 30), new SFSize(n2, 18), kwz3, "");
        this.aal(this.axyr);
        this.cfwv = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, n8 += 22), new SFSize(n2, 22), kwz4, "");
        this.aal(this.cfwv);
        kvo kvo4 = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(20, n8 += 36), new SFSize(n2, 1), sFGuiDarkfall.annr.awhl);
        this.aal(kvo4);
        kvo4.abw(sjj.cwbu);
        int n9 = n = (n8 += 21);
        n9 = this.aaa(n6, n9, kwz5, nfb.cgpu);
        this.axyq = this.aaa(n6, n9, kwz6, kwz7, nfb.bsgr);
        this.axyu = this.aaa(n6, n9 += 24, kwz6, kwz7, nfb.cgpz);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n9 += 24), new SFSize(140, 32), kwz6, nfb.brzr.fjh() + ":");
        this.aal(sFComponentText);
        this.axys = new kvp(sFGuiDarkfall, "alignment icon", new SFPoint(n6 + 140, n9), null, new nkh(64, 0, 32, 32, axzc), SFComponentClanOverview$alignmentIcons.Unknown.name(), sFGuiDarkfall.axba);
        this.axys.bew(true);
        this.aal(this.axys);
        this.cfww = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6 + 140 + 32 + 8, n9), new SFSize(n4 - 140 - 32 - 8, 32), kwz7, "");
        this.aal(this.cfww);
        SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n9 += 36), new SFSize(140, 32), kwz6, nfb.bsgx.fjh() + ":");
        this.aal(sFComponentText2);
        this.axxr = new kuz(sFGuiDarkfall, n4 - 140, new SFPoint(n6 + 140, n9), new HashSet(), true);
        this.axxr.bew(true);
        this.aal(this.axxr);
        this.chpz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6 + 140, n9 + 32), new SFSize(n4 - 140, 16), kwz7, "");
        this.aal(this.chpz);
        n9 += 36;
        n9 += 12;
        n9 = this.aaa(n6, n9, kwz5, nfb.cgpw);
        SFComponentText sFComponentText3 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n9), new SFSize(n4, 16), kwz6, nfb.brzq.fjh());
        this.aal(sFComponentText3);
        this.axyt = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n9 += 18), new SFSize(n4, 36), kwz7, "");
        this.aal(this.axyt);
        n9 += 48;
        int n10 = n;
        n10 = this.aaa(n7, n10, kwz5, nfb.cxwv);
        this.cwge = new sjm(sFGuiDarkfall, "clan activity schedule", new SFPoint(n7, n10), n5, true);
        this.aal(this.cwge);
        n10 += this.cwge.ovu() + 12;
        this.aqde = null;
        this.clhi = 0L;
        if (!bl) {
            this.aqde = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n6, n9), new SFSize(150, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cgpy.fjh());
            this.aal(this.aqde);
            this.clhi = 0L;
            this.aqde.pti().aaa(true, new kfs(this, sFGuiDarkfall));
            n9 += 34;
        }
        if (bl) {
            boolean bl2;
            boolean bl3 = sFGuiDarkfall.mfz().aofz.obg().contains((Object)SFClanRole.DIPLOMAT);
            lda lda2 = new lda(sFGuiDarkfall.awyn, sFGuiDarkfall.awyr, sFGuiDarkfall.awut, new kxa(sFGuiDarkfall.awtk.awin, sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), sFGuiDarkfall.awtk.awsk, sFGuiDarkfall.axcd, sFGuiDarkfall.axad, sFGuiDarkfall.awtk.awki);
            int n11 = n9;
            n11 = this.aaa(n6, n11, kwz5, nfb.bsgw);
            this.axyw = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n11), new SFSize(n4, 22), kwz7, "");
            this.aal(this.axyw);
            SFComponentText sFComponentText4 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n11 += 30), new SFSize(n4, 16), kwz6, nfb.bsgy.fjh());
            this.aal(sFComponentText4);
            int n12 = Math.min(200, n4);
            this.axyv = new ldc(sFGuiDarkfall, null, new SFPoint(n6, n11 += sFComponentText4.ovu() + 8), new SFSize(n12, 30), lda2, sFGuiDarkfall.axcj, n12, new qmm(this));
            this.axyv.bbll.bef(SFClanPoliticsTypes.ENEMY.getDisplayName());
            this.axyv.bbll.bef(SFClanPoliticsTypes.WARY.getDisplayName());
            this.axyv.bbll.bef(SFClanPoliticsTypes.NEUTRAL.getDisplayName());
            this.axyv.bbll.bef(SFClanPoliticsTypes.FRIEND.getDisplayName());
            this.axyv.bbll.bef(SFClanPoliticsTypes.ALLIED.getDisplayName());
            this.axyv.bbks.dem(SFClanPoliticsTypes.NEUTRAL.ordinal());
            this.aal(this.axyv);
            int n13 = 110;
            boolean bl4 = bl2 = n12 + 10 + n13 <= n4;
            if (!bl2) {
                n11 += this.axyv.ovu() + 8;
            }
            this.axyx = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(bl2 ? n6 + n12 + 10 : n6, n11), new SFSize(n13, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsgz.fjh());
            this.aal(this.axyx);
            this.axyx.pti().aaa(true, this.axyk);
            this.cwgf = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n11 + 30 + 6), new SFSize(n4, 18), kwz6, nfb.bsho.fjh());
            this.aal(this.cwgf);
            this.yov();
            if (bl3) {
                int n14 = n11 + 30 + 10;
                int n15 = 130;
                int n16 = 30;
                this.axyy = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n6, n14), new SFSize(n15, n16), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bshe.fjh());
                this.aal(this.axyy);
                this.axyy.pti().aaa(true, this.axym);
                this.axyy.bew(true);
                this.axyz = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n6, n14), new SFSize(n15, n16), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bshg.fjh());
                this.aal(this.axyz);
                this.axyz.pti().aaa(true, this.axyn);
                this.axyz.bew(true);
                this.axza = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n6, n14), new SFSize(n15, n16), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bshf.fjh());
                this.aal(this.axza);
                this.axza.pti().aaa(true, this.axyo);
                this.axza.bew(true);
            }
        }
    }

    private int aaa(int n, int n2, kwy kwy2, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.anzq, null, new SFPoint(n, n2), new SFSize(220, 16), kwy2, nlg2.fjh());
        this.aal(sFComponentText);
        int n3 = n2 + 16 + 3;
        kvo kvo2 = new kvo((kbr)this.anzq, "background sprite", new SFPoint(n, n3), new SFSize(90, 1), this.anzq.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(sjj.cwbu);
        return n3 + 1 + 8;
    }

    private SFComponentText aaa(int n, int n2, kwy kwy2, kwy kwy3, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.anzq, null, new SFPoint(n, n2), new SFSize(140, 20), kwy2, nlg2.fjh() + ":");
        this.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.anzq, null, new SFPoint(n + 140, n2), new SFSize(260, 20), kwy3, "");
        this.aal(sFComponentText2);
        return sFComponentText2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.beu(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.beu(false);
    }

    void close() {
        this.axyp.bdx("");
        this.axyq.bdx("");
        this.axyr.bdx("");
        this.axyt.bdx("");
        this.cfwv.bdx("");
        this.axyu.bdx("");
        this.cwge.ary(-1, -1);
        this.cfww.bdx("");
        this.axvx = null;
        this.auun = -1;
        this.autq = -1;
        this.axxr.bew(true);
        this.axxr.reset();
        if (this.chpz != null) {
            this.chpz.bdx("");
        }
        this.bew(true);
        this.axys.bew(true);
    }

    void pec() {
        int n;
        int n2;
        if (this.axvx != null) {
            this.axyp.bdx(this.axvx.amo);
        }
        if (this.axyv == null) {
            return;
        }
        fcf fcf2 = this.anzq.mfz().aofz.ocw();
        int n3 = SFClanPoliticsTypes.NEUTRAL.ordinal();
        if (fcf2 != null && fcf2.agqv > 0 && fcf2.agqs != null && fcf2.agqs.length > 0 && (n2 = fcf2.agqs[0]) >= SFClanPoliticsTypes.ENEMY.ordinal() && n2 <= SFClanPoliticsTypes.ALLIED.ordinal()) {
            n3 = n2;
        }
        this.axyv.bbks.dem(n3);
        String string = SFClanPoliticsTypes.NEUTRAL.getDisplayName();
        if (fcf2 != null && fcf2.agqv > 0 && fcf2.agqs != null && fcf2.agqs.length > 0 && (n = fcf2.agqs[0]) >= SFClanPoliticsTypes.ENEMY.ordinal() && n <= SFClanPoliticsTypes.ALLIED.ordinal()) {
            string = SFClanPoliticsTypes.values()[n].getDisplayName();
        }
        if (this.axyw != null) {
            this.axyw.bdx(nfb.bshb.aad(new nly(string)).fjh());
        }
        n = fcf2 != null && fcf2.agqv > 0 && fcf2.agqs != null && fcf2.agqs.length > 0 && fcf2.agqs[0] == SFClanPoliticsTypes.ENEMY.ordinal() ? 1 : 0;
        this.bfo(n != 0);
        this.yov();
    }

    void aaa(jlw jlw2) {
        this.auun = jlw2.ofm();
        this.autq = jlw2.efk();
        this.vci();
    }

    private void vci() {
        this.cwge.ary(this.auun, this.auun == -1 ? -1 : this.autq);
    }

    public void aab(jlt jlt2) {
        StringBuilder stringBuilder;
        this.axvx = jlt2;
        this.wfm();
        this.axyp.bdx(this.axvx.amo);
        this.axyq.bdx(this.axvx.autx);
        this.axyr.bdx(this.axvx.agoc == null || this.axvx.agoc.isEmpty() ? nfb.cgqa.fjh() : this.axvx.agoc);
        if (this.axvx.agrm == null || this.axvx.agrm.length == 0) {
            this.axyt.bdx(nfb.cgqb.fjh());
        } else {
            stringBuilder = new StringBuilder();
            for (int i = 0; i < this.axvx.agrm.length; ++i) {
                stringBuilder.append(this.axvx.agrm[i]);
                if (i >= this.axvx.agrm.length - 1) continue;
                stringBuilder.append(cfwt);
            }
            this.axyt.bdx(stringBuilder.toString());
        }
        this.axyu.bdx("" + this.axvx.autw);
        if (this.axvx.cfrt == null || this.axvx.cfrt.isEmpty()) {
            this.cfwv.bdx(nfb.cgpo.fjh());
        } else {
            stringBuilder = new StringBuilder();
            for (SFClanTag sFClanTag : this.axvx.cfrt) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(cfwt);
                }
                stringBuilder.append(sFClanTag.displayName().fjh());
            }
            this.cfwv.bdx(stringBuilder.toString());
        }
        this.auun = -1;
        this.autq = -1;
        this.vci();
        this.axys.bew(true);
        this.cfww.bdx("");
        this.axxr.bew(true);
        if (this.axyy != null) {
            this.axyy.bew(true);
        }
        if (this.axyz != null) {
            this.axyz.bew(true);
        }
        if (this.axza != null) {
            this.axza.bew(true);
        }
        if (this.anzq.mfz().aofz.oal()) {
            this.anzq.mfz().aofz.bki(this.axvx.autk);
            this.anzq.mfz().aofz.ocx();
        }
        this.anzq.mfz().aofz.bkh(this.axvx.autk);
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    private void beu(boolean bl) {
        this.anzq.mfz().aofz.oek().aaa(bl, this.axyi);
        this.anzq.mfz().aofz.oeg().aaa(bl, this.axyj);
        this.anzq.mfz().aofz.ocy().aaa(bl, this.axyi);
        this.anzq.mfz().aofz.wfh().aaa(bl, this.clhj);
        this.anzq.axkj.rym().aaa(bl, this.cwgg);
    }
}

