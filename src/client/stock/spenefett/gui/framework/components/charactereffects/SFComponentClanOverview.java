// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.charactereffects;

import java.awt.Color;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gamelogic.framework.object.clan.SFClanTag$Category;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.charactereffects.SFComponentClanOverview$alignmentIcons;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentClanOverview
extends kgd {
    private ndk ayuc = new lbv(this);
    private ndk bbgb = new lbw(this);
    private ndk bbgc = new lbx(this);
    public SFGuiDarkfall anzq;
    private jls auqw;
    private EnumSet fyj;
    private SFComponentText bbge;
    private let bbgf;
    private lfp bbgg;
    public lfp clic;
    public static final kuw clid = new kuw(nfb.bqla);
    private static final kuw clie = new kuw(nfb.bqlb);
    private final ndk clif = new lby(this);
    private final ndk clig = new lbz(this);
    private final ndk bbgh = new qoo(this);
    private SFComponentText cfww;
    private SFComponentText chqa;
    private boolean chqb = false;
    private SFComponentText bbgk;
    private lfp bbgl;
    private lez bbgm;
    private kvo axxs;
    private final SFSize bbgn;
    private final SFColorRGBA bbgo = new SFColorRGBA(new Color(110, 110, 110));
    private SFClanAccessLevelType bbgp;
    public static final String bbgq = "gui/clan_window/alignment_icons.dds";
    private static final int chqc = 36;
    private static final int chqd = 24;
    private kvo cgkp;
    private SFComponentText axyp;
    private SFComponentText cgkq;
    private SFComponentText cgkr;
    private SFComponentText cgks;
    private SFComponentText cgkt;
    private SFComponentText cgku;
    private SFComponentText cxbl;
    private SFComponentText cxbm;
    private lfp cxbn;
    private final ndq cxbo = new qop(this);
    private final ndk cxbp = new rcl(this);
    private boolean cgkw = false;
    private SFComponentText cgkx;
    private SFComponentText cgky;
    private lfp cgkz;
    private final Map cgla = new EnumMap(SFClanTag.class);
    private final EnumSet cglb = EnumSet.noneOf(SFClanTag.class);
    private final ndk cglc = new rcm(this);
    private final ndk cgld = new rck(this);
    private boolean bbgr = false;

    public SFComponentClanOverview(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.bbgn = sFSize;
        this.anzq.mfz().aofz.oct();
        this.anzq.mfz().aofz.ocz();
        this.fyj = this.anzq.mfz().aofz.obg();
        this.aac(this.anzq.mfz().aofz.oam());
    }

    void aac(jls jls2) {
        int n = 15;
        int n2 = 300;
        int n3 = 5;
        String string = "gui/clan_window/race_icons.dds";
        String string2 = bbgq;
        SFComponentText sFComponentText = new SFComponentText(this.anzq, null, new SFPoint(0, 40), new SFSize(this.ovt(), 20), this.anzq.awwd, "You are not in a clan");
        if (!this.anzq.mfz().aofz.oal() || !this.fyj.contains((Object)SFClanRole.MEMBER)) {
            this.aal(sFComponentText);
            return;
        }
        this.bbgr = true;
        this.bbgp = SFClanAccessLevelType.getValueByOrdinal(this.anzq.mfz().aofz.obd());
        kxa kxa2 = new kxa(new kbp("Hansg", 40, 400, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cgkp = new kvo((kbr)this.anzq, "background sprite", new SFPoint(0, 5), this.bbgn, this.anzq.annr.awhl);
        this.aal(this.cgkp);
        this.cgkp.abw(sjj.cwcx);
        this.axyp = new SFComponentText(this.anzq, null, new SFPoint(n2, n), new SFSize(this.ovt(), 70), kxa2, jls2.getName());
        this.aal(this.axyp);
        this.cgkq = new SFComponentText(this.anzq, null, new SFPoint(n2, n += this.axyp.ovu() + n3 + 5), new SFSize(this.bbgn.W, 30), this.anzq.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), this.bbgp.getAccessLevelNameUtterance().fjh());
        this.aal(this.cgkq);
        this.cgkp.ddx(n += this.cgkq.ovu() + n3 + 5);
        nkh nkh2 = new nkh(288, 260, "gui/clan_window/motto_overview.dds");
        kvo kvo2 = new kvo((kbr)this.anzq, "background sprite", new SFPoint(0, 0), null, nkh2);
        this.aal(kvo2);
        kwz kwz2 = new kwz(this.anzq.awtk.awin, sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.bbge = new SFComponentText(this.anzq, null, new SFPoint(50, 0), new SFSize(125, 200), kwz2, "");
        this.bbge.bdx(jls2.oex());
        this.aal(this.bbge);
        if (this.anzq.mfz().aofz.odf()) {
            this.bbgf = new let(this.anzq, "motto edit", new SFPoint(20, 230), new SFSize(190, 28), this.anzq.axag, 100);
            this.bbgf.pvj().bao(jls2.oex());
            this.aal(this.bbgf);
            this.bbgg = new lfp((kbr)this.anzq, "motto save", new SFPoint(214, 230), new SFSize(66, 28), SFControlButton$Mode.Click, this.anzq.awyx, nfb.brzv.fjh());
            this.aal(this.bbgg);
        }
        int n4 = this.bbgf != null ? 266 : 230;
        this.clic = new lfp((kbr)this.anzq, "leave clan", new SFPoint(20, n4), new SFSize(190, 28), SFControlButton$Mode.Click, this.anzq.awyx, nfb.cgpg.fjh());
        this.aal(this.clic);
        this.wfo();
        SFComponentText sFComponentText2 = new SFComponentText(this.anzq, null, new SFPoint(n2, n += 40), new SFSize(150, 20), this.anzq.awvu, "");
        sFComponentText2.bdx(nfb.brzk.fjh());
        this.aal(sFComponentText2);
        SFComponentText sFComponentText3 = new SFComponentText(this.anzq, null, new SFPoint(sFComponentText2.ovn() + sFComponentText2.ovt(), n), new SFSize(50, 20), this.anzq.awwc, "" + jls2.aqf());
        this.aal(sFComponentText3);
        this.axxs = new kvo((kbr)this.anzq, null, new SFPoint(sFComponentText3.ovn() + sFComponentText3.ovt() + 12, n - 6), null, new nkh(32 * SFComponentClanOverview$alignmentIcons.Unknown.ordinal(), 0, 32, 32, string2));
        this.aal(this.axxs);
        this.cfww = new SFComponentText(this.anzq, null, new SFPoint(this.axxs.ovn() + 38, n), new SFSize(110, 20), this.anzq.awvu, "");
        this.aal(this.cfww);
        this.cgkr = new SFComponentText(this.anzq, null, new SFPoint(this.ovt() - 220, n), new SFSize(100, 20), this.anzq.awvu, "");
        this.cgkr.bdx(nfb.brzl.fjh());
        this.aal(this.cgkr);
        this.cgks = new SFComponentText(this.anzq, null, new SFPoint(this.cgkr.ovn() + this.cgkr.ovt(), n), new SFSize(50, 20), this.anzq.awwc, "" + jls2.oev());
        this.aal(this.cgks);
        this.cgkt = new SFComponentText(this.anzq, null, new SFPoint(this.ovt() - 220, n += this.cgks.ovu() + n3), new SFSize(100, 20), this.anzq.awvu, "");
        this.cgkt.bdx(nfb.brzm.fjh());
        this.aal(this.cgkt);
        this.cgku = new SFComponentText(this.anzq, null, new SFPoint(this.cgkt.ovn() + this.cgkt.ovt(), n), new SFSize(50, 20), this.anzq.awwc, "" + jls2.oew());
        this.aal(this.cgku);
        int n5 = n + this.cgku.ovu() + n3;
        this.cxbl = new SFComponentText(this.anzq, null, new SFPoint(this.ovt() - 220, n5), new SFSize(150, 20), this.anzq.awvu, nfb.cxwf.fjh());
        this.aal(this.cxbl);
        this.cxbm = new SFComponentText(this.anzq, null, new SFPoint(this.cxbl.ovn() + this.cxbl.ovt(), n5), new SFSize(60, 20), this.anzq.awwc, "-");
        this.aal(this.cxbm);
        this.cxbn = new lfp((kbr)this.anzq, null, new SFPoint(this.ovt() - 220, n5 += 20 + n3), new SFSize(210, 26), SFControlButton$Mode.Click, this.anzq.awyx, nfb.cxwg.fjh());
        this.aal(this.cxbn);
        n5 += 26 + n3 + 10;
        this.yqw();
        SFComponentText sFComponentText4 = new SFComponentText(this.anzq, null, new SFPoint(n2, n), new SFSize(150, 20), this.anzq.awvu, "");
        sFComponentText4.bdx(nfb.brzn.fjh());
        this.aal(sFComponentText4);
        SFComponentText sFComponentText5 = new SFComponentText(this.anzq, null, new SFPoint(sFComponentText4.ovn() + sFComponentText4.ovt(), n), new SFSize(50, 20), this.anzq.awwc, "" + jls2.oey());
        this.aal(sFComponentText5);
        SFComponentText sFComponentText6 = new SFComponentText(this.anzq, "races", new SFPoint(n2, n += sFComponentText5.ovu() + n3), new SFSize(200, 20), this.anzq.awvu, nfb.brzq.fjh());
        this.aal(sFComponentText6);
        n += 30;
        int n6 = 0;
        for (Integer n7 : jls2.ofc()) {
            if (n7 == null) continue;
            kvb kvb2 = kvb.aaa(this.anzq, new SFPoint(n6 * 37 + n2, n), null, n7);
            this.aal(kvb2);
            ++n6;
        }
        this.chqa = new SFComponentText(this.anzq, null, new SFPoint(n6 * 37 + n2 + 10, n + 8), new SFSize(260, 20), this.anzq.awvu, "");
        this.aal(this.chqa);
        n += 20;
        if (this.fyj.contains((Object)SFClanRole.AUDITOR)) {
            this.aaa(n5, this.ovt() - 220, jls2);
        }
        n += 30;
        n = this.ald(n, n2);
        if (this.cxbn != null) {
            this.cxbn.ovx();
        }
        if (this.bbgk != null) {
            this.bbgk.ovx();
        }
        if (this.bbgm != null) {
            this.bbgm.ovx();
        }
        if (this.bbgl != null) {
            this.bbgl.ovx();
        }
        if (this.ouu()) {
            this.btx(true);
        }
    }

    private int aaa(int n, int n2, jls jls2) {
        this.bbgk = new SFComponentText(this.anzq, null, new SFPoint(n2, n), new SFSize(240, 30), this.anzq.aab(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), nfb.brzs.fjh());
        this.aal(this.bbgk);
        this.bbgm = new lez((kbr)this.anzq, "ck", new SFPoint(n2, this.bbgk.ovo() + this.bbgk.ovu() + 6), new SFSize(80, 16), this.anzq.awyt, nfb.brzt.fjh());
        this.bbgm.bgn(true);
        this.aal(this.bbgm);
        this.bbgl = new lfp((kbr)this.anzq, null, new SFPoint(n2, this.bbgm.ovo() + this.bbgm.ovu() + 10), new SFSize(120, 30), SFControlButton$Mode.Click, this.anzq.awyx, nfb.brzu.fjh());
        this.aal(this.bbgl);
        this.bbgl.bga(true);
        this.bbgl.bew(true);
        return n + this.bbgk.ovu() + 24;
    }

    public void eeq() {
        this.auqw = this.anzq.mfz().aofz.oam().ofd();
        if (!this.bbgr) {
            this.aac(this.auqw);
        }
        if (this.bbge != null) {
            this.bbge.bdx(this.auqw.oex());
        }
        int n = SFComponentClanOverview$alignmentIcons.Unknown.ordinal();
        SFComponentClanOverview$alignmentIcons sFComponentClanOverview$alignmentIcons = null;
        if (this.auqw != null) {
            sFComponentClanOverview$alignmentIcons = this.auqw.isLawful() ? SFComponentClanOverview$alignmentIcons.Lawful : SFComponentClanOverview$alignmentIcons.Lawless;
            n = sFComponentClanOverview$alignmentIcons.ordinal();
        }
        if (this.axxs != null) {
            this.axxs.aag(new nkh(32 * n, 0, 32, 32, bbgq));
            this.axxs.bew(false);
        }
        if (this.cfww != null) {
            this.cfww.bdx(sFComponentClanOverview$alignmentIcons != null ? sFComponentClanOverview$alignmentIcons.name() : "");
        }
        if (this.chqa != null) {
            SFRaceAlliance sFRaceAlliance = this.auqw.bbc();
            this.chqa.bdx(sFRaceAlliance != null && sFRaceAlliance != SFRaceAlliance.UNKNOWN ? sFRaceAlliance.getDisplayUtterance().fjh() : "");
        }
        if (this.bbgm != null) {
            this.bbgm.bgn(this.auqw.ofb() == 1);
        }
    }

    public void pta() {
        this.bbgm.bgn(!this.bbgm.ptk());
        this.auqw.dcg(this.bbgm.ptk() ? 1 : 2);
        this.ptb();
    }

    private void ptb() {
        if (!this.fyj.contains((Object)SFClanRole.PERSONNEL_MANAGER)) {
            this.bbgl.bga(true);
            return;
        }
        boolean bl = this.auqw.aab(this.anzq.mfz().aofz.oam());
        this.bbgl.bga(bl);
        this.bbgl.bew(bl);
    }

    public void ptc() {
        this.anzq.mfz().aofz.aaa(this.auqw);
    }

    @Override
    public void lzu() {
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.cgkp != null) {
            this.cgkp.ddw(this.ovt());
        }
        if (this.axyp != null) {
            this.axyp.ddw(this.ovt());
        }
        if (this.cgkq != null) {
            this.cgkq.ddw(this.ovt());
        }
        if (this.cgkr != null) {
            this.cgkr.ddu(this.ovt() - 220);
        }
        if (this.cgks != null && this.cgkr != null) {
            this.cgks.ddu(this.cgkr.ovn() + this.cgkr.ovt());
        }
        if (this.cgkt != null) {
            this.cgkt.ddu(this.ovt() - 220);
        }
        if (this.cgku != null && this.cgkt != null) {
            this.cgku.ddu(this.cgkt.ovn() + this.cgkt.ovt());
        }
        if (this.cxbl != null) {
            this.cxbl.ddu(this.ovt() - 220);
        }
        if (this.cxbm != null && this.cxbl != null) {
            this.cxbm.ddu(this.cxbl.ovn() + this.cxbl.ovt());
        }
        if (this.cxbn != null) {
            this.cxbn.ddu(this.ovt() - 220);
        }
        if (this.bbgk != null) {
            this.bbgk.ddu(this.ovt() - 220);
        }
        if (this.bbgm != null) {
            this.bbgm.ddu(this.ovt() - 220);
        }
        if (this.bbgl != null) {
            this.bbgl.ddu(this.ovt() - 220);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.beu(true);
        if (this.bbgr) {
            this.anzq.mfz().aofz.vbv();
        }
    }

    @Override
    public void cne() {
        this.beu(false);
        super.cne();
    }

    private void beu(boolean bl) {
        this.anzq.mfz().aofz.oef().aaa(bl, this.ayuc);
        this.btx(bl);
        this.anzq.mfz().aofz.vbw().aaa(bl, this.cglc);
        this.axfv.axkj.rym().aaa(bl, this.clif);
        this.anzq.mfz().cctq.umj().aaa(bl, this.cxbo);
    }

    public void yqw() {
        if (this.cxbm == null) {
            return;
        }
        qah qah2 = this.anzq.mfz().cctq.umk();
        this.cxbm.bdx(qah2 == null ? "-" : String.valueOf(qah2.ccra));
    }

    private void btx(boolean bl) {
        if (bl == this.chqb) {
            return;
        }
        this.chqb = bl;
        if (this.bbgl != null) {
            this.bbgl.pti().aaa(bl, this.bbgc);
        }
        if (this.bbgm != null) {
            this.bbgm.pti().aaa(bl, this.bbgb);
        }
        if (this.clic != null) {
            this.clic.pti().aaa(bl, this.clig);
        }
        if (this.cxbn != null) {
            this.cxbn.pti().aaa(bl, this.cxbp);
        }
        if (this.bbgg != null) {
            this.bbgg.pti().aaa(bl, this.bbgh);
        }
        if (this.cgkz != null) {
            this.cgkz.pti().aaa(bl, this.cgld);
        }
    }

    public void wfo() {
        if (this.clic == null) {
            return;
        }
        SFManagerForCharacter sFManagerForCharacter = this.anzq.mfz().aofz;
        if (!sFManagerForCharacter.wfi()) {
            this.clic.setText(nfb.cgpg.fjh());
            this.clic.bga(false);
            return;
        }
        long l = (sFManagerForCharacter.wfj() + 999L) / 1000L;
        String string = String.format("%d:%02d", l / 60L, l % 60L);
        this.clic.setText(nfb.cliq.aad(new nly(string)).fjh());
        this.clic.bga(true);
    }

    public void vdj() {
        kdw[] kdwArray;
        String string = nfb.cgpg.fjh();
        String string2 = nfb.cgqu.fjh();
        kdwArray = new kdw[]{this.anzq.aaa(string, string2, new kuw[]{clid, clie}, null, clid, clie, new smc(this, kdwArray))};
    }

    public void ptd() {
        if (this.bbgf == null) {
            return;
        }
        this.anzq.mfz().aofz.bcf(this.bbgf.pvj().mvl());
    }

    private int ald(int n, int n2) {
        this.cgkw = this.bbgp == SFClanAccessLevelType.SupremeGeneral;
        SFComponentText sFComponentText = new SFComponentText(this.anzq, null, new SFPoint(n2, n), new SFSize(this.bbgn.W - n2 - 130, 30), this.anzq.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), nfb.cgpl.fjh());
        this.aal(sFComponentText);
        if (this.cgkw) {
            this.cgkx = new SFComponentText(this.anzq, null, new SFPoint(this.ovt() - 120, n), new SFSize(100, 30), this.anzq.awwc, "0 / 5");
            this.aal(this.cgkx);
        }
        n += 34;
        if (!this.cgkw) {
            kwz kwz2 = new kwz(this.anzq.awtk.awin, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
            this.cgky = new SFComponentText(this.anzq, null, new SFPoint(n2, n), new SFSize(this.bbgn.W - n2 - 20, 60), kwz2, nfb.cgpo.fjh());
            this.aal(this.cgky);
            return n + 60;
        }
        SFComponentText sFComponentText2 = new SFComponentText(this.anzq, null, new SFPoint(n2, n), new SFSize(this.bbgn.W - n2 - 20, 20), this.anzq.awvu, nfb.cgpm.fjh());
        this.aal(sFComponentText2);
        int n3 = (this.bbgn.W - n2) / 3;
        int n4 = n += 26;
        int n5 = 0;
        for (SFClanTag$Category sFClanTag$Category : SFClanTag$Category.values()) {
            int n6 = n2 + n3 * sFClanTag$Category.ordinal();
            int n7 = n4;
            SFComponentText sFComponentText3 = new SFComponentText(this.anzq, null, new SFPoint(n6, n7), new SFSize(n3 - 10, 18), this.anzq.aab(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), sFClanTag$Category.label().fjh());
            this.aal(sFComponentText3);
            n7 += 22;
            int n8 = 0;
            for (SFClanTag sFClanTag : SFClanTag.Values) {
                if (sFClanTag.category() != sFClanTag$Category) continue;
                lez lez2 = new lez((kbr)this.anzq, null, new SFPoint(n6, n7), new SFSize(n3 - 10, 18), this.anzq.awyt, sFClanTag.displayName().fjh());
                this.aal(lez2);
                this.cgla.put(sFClanTag, lez2);
                lez2.pti().aaa(true, new smd(this, sFClanTag));
                n7 += 20;
                ++n8;
            }
            n5 = Math.max(n5, n8);
        }
        n = n4 + 22 + n5 * 20 + 10;
        this.cgkz = new lfp((kbr)this.anzq, null, new SFPoint(this.ovt() - 150, n), new SFSize(120, 28), SFControlButton$Mode.Click, this.anzq.awyx, nfb.cgpn.fjh());
        this.aal(this.cgkz);
        return n + 38;
    }

    public void aaa(SFClanTag sFClanTag) {
        lez lez2 = (lez)this.cgla.get((Object)sFClanTag);
        if (lez2 == null) {
            return;
        }
        if (this.cglb.contains((Object)sFClanTag)) {
            this.cglb.remove((Object)sFClanTag);
            lez2.bgn(false);
        } else {
            if (this.cglb.size() >= 5) {
                lez2.bgn(false);
                return;
            }
            this.cglb.add(sFClanTag);
            lez2.bgn(true);
        }
        this.vdz();
    }

    private void vdz() {
        if (this.cgkx != null) {
            this.cgkx.bdx(this.cglb.size() + " / 5");
        }
        boolean bl = this.cglb.size() >= 5;
        for (Map.Entry entry : this.cgla.entrySet()) {
            ((lez)entry.getValue()).bga(bl && !this.cglb.contains(entry.getKey()));
        }
    }

    public void vea() {
        EnumSet enumSet = this.anzq.mfz().aofz.vbx();
        if (enumSet == null) {
            return;
        }
        if (this.cgkw) {
            this.cglb.clear();
            this.cglb.addAll(enumSet);
            for (Map.Entry entry : this.cgla.entrySet()) {
                ((lez)entry.getValue()).bgn(this.cglb.contains(entry.getKey()));
            }
            this.vdz();
        } else if (this.cgky != null) {
            if (enumSet.isEmpty()) {
                this.cgky.bdx(nfb.cgpo.fjh());
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                for (SFClanTag sFClanTag : enumSet) {
                    if (stringBuilder.length() > 0) {
                        stringBuilder.append("   ");
                    }
                    stringBuilder.append(sFClanTag.displayName().fjh());
                }
                this.cgky.bdx(stringBuilder.toString());
            }
        }
    }

    public void veb() {
        int[] nArray = new int[this.cglb.size()];
        int n = 0;
        for (SFClanTag sFClanTag : this.cglb) {
            nArray[n++] = sFClanTag.ordinal();
        }
        this.anzq.mfz().aofz.adq(nArray);
    }
}

