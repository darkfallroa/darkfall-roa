// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qss
extends jyp {
    private static final int chnj = 8;
    private static final int chnk = 5;
    private static final int chnl = 3;
    private static final int chnm = 2;
    private static final double chnn = 5.0;
    final SFGuiDarkfall chno;
    private final qsp chnp;
    private final Color chnr = new Color(255, 222, 140);
    private final Color chnu = new Color(242, 198, 112);
    private final Color clli = new Color(226, 220, 208);
    private final Color cllj = new Color(198, 190, 174);
    private final Color cllk = new Color(208, 200, 186);
    private final Color clll = new Color(216, 138, 116);
    private final Color chns = new Color(135, 218, 135);
    private final kbp chnv = new kbp("Arial", 11, 800, false);
    private final kbp chnw = new kbp("Arial", 9, 800, false);
    private final kbp chnx = new kbp("Arial", 10, 600, false);
    private final kbp chny = new kbp("Arial", 9, 400, false);
    private final kbp chnz = new kbp("Arial", 9, 400, false);
    private final kwy choa = new kxa(this.chnv, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy chob = new kxa(this.chny, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy choc = new kxa(this.chnw, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy chod = new kxa(this.chny, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    final kwy choe = new kxa(this.chny, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy chof = new kxa(this.chny, sjj.cwcg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    final kwy chog = new kxa(this.chnx, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy choh = new kxa(this.chny, sjj.cwby, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy choi = new kxa(this.chny, sjj.cwcj, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy choj = new kxa(this.chnz, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kbp cllm = new kbp("Arial", 13, 800, false);
    private final kbp clln = new kbp("Arial", 14, 700, false);
    private final kwy cllo = new kxa(this.cllm, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy cllp = new kxa(this.clln, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy cllq = new kxa(this.chny, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy cllr = new kxa(this.chnz, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private SFComponentText audk;
    private SFComponentText chok;
    private SFComponentText cwas;
    private SFComponentText cwat;
    private SFComponentText cwau;
    private SFComponentText cwav;
    private int cwaw = 0;
    private int cwax = 0;
    private SFComponentText chol;
    private SFComponentText atyk;
    private SFComponentText chom;
    private iuk chon;
    private SFComponentText choo;
    private SFComponentText chop;
    private SFComponentText choq;
    private SFComponentText chov;
    private final SFComponentText[] chow = new SFComponentText[5];
    private int chox;
    private SFComponentText choy;
    private final SFComponentText[] choz = new SFComponentText[3];
    private final SFComponentText[] chpa = new SFComponentText[2];
    private int chpb;
    private lfp chpc;
    private qso chpd;
    private final nkq chpe;
    private final ndk chpf = new qst(this);
    private final ndk chpg = new qsu(this);
    private final ndq chph = new qsv(this);
    private final ndq chpi = new qsw(this);
    private sjh cway;
    private sjh cwaz;
    private static final int cwba = 16;
    private static final int cwbb = 18;

    public qss(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "HOLDING_PROSPERITY", 20, null, sFGuiDarkfall.annr.chmq, sFGuiDarkfall.aae(sFGuiDarkfall.annr.chmp, sFGuiDarkfall.annr.chmq), false);
        this.chno = sFGuiDarkfall;
        this.chnp = sFGuiDarkfall.mfz().chmt;
        this.chpe = new nkq(sFGuiDarkfall.mfz().bcam, true);
        this.chpe.aiv(5.0);
    }

    @Override
    public void ora() {
        int n;
        int n2;
        this.mfl().aah(nfb.chqg);
        int n3 = this.ost().ovt();
        int n4 = 12;
        int n5 = 18;
        int n6 = 12;
        int n7 = 8;
        int n8 = 18;
        int n9 = n3 - 24;
        this.audk = new SFComponentText(this.chno, "holding name", new SFPoint(12, 6), new SFSize(n9, 30), this.cllo, "");
        this.aah(this.audk);
        this.chok = new SFComponentText(this.chno, "holding type", new SFPoint(12, 36), new SFSize(n9, 18), this.chob, "");
        this.aah(this.chok);
        int n10 = 66;
        this.cwas = new SFComponentText(this.chno, "holding vulnerability header", new SFPoint(12, n10), new SFSize(n9, 18), this.choc, nfb.cxty.fjh());
        this.aah(this.cwas);
        int n11 = 70;
        this.cwaw = n10 += 20;
        this.cwax = 70;
        this.abd(12, n10, n9, 70);
        this.cwat = new SFComponentText(this.chno, "holding vulnerability state", new SFPoint(20, n10 + 8), new SFSize(n9 - 16, 18), this.chod, "");
        this.aah(this.cwat);
        this.cwau = new SFComponentText(this.chno, "holding vulnerability timer", new SFPoint(20, n10 + 8 + 18), new SFSize(n9 - 16, 18), this.choe, "");
        this.aah(this.cwau);
        this.cwav = new SFComponentText(this.chno, "holding vulnerability schedule", new SFPoint(20, n10 + 8 + 36), new SFSize(n9 - 16, 18), this.choe, "");
        this.aah(this.cwav);
        this.chol = new SFComponentText(this.chno, "holding prosperity header", new SFPoint(12, n10 += 82), new SFSize(n9, 18), this.choc, nfb.chqn.fjh());
        this.aah(this.chol);
        int n12 = 100;
        this.abd(12, n10 += 20, n9, 100);
        int n13 = 20;
        int n14 = n9 - 16;
        int n15 = (n14 - 24) / 2;
        int n16 = 20 + n15 + 24;
        int n17 = n10 + 8;
        SFComponentText sFComponentText = new SFComponentText(this.chno, "holding total caption", new SFPoint(20, n17), new SFSize(n15, 18), this.cllq, nfb.clly.fjh());
        this.aah(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.chno, "holding unspent caption", new SFPoint(n16, n17), new SFSize(n15, 18), this.cllq, nfb.cllz.fjh());
        this.aah(sFComponentText2);
        this.abn(n16 - 12, n17 + 2, 38);
        this.atyk = new SFComponentText(this.chno, "holding total", new SFPoint(20, n17 += 18), new SFSize(n15, 24), this.cllp, "");
        this.aah(this.atyk);
        this.chom = new SFComponentText(this.chno, "holding unspent", new SFPoint(n16, n17), new SFSize(n15, 24), this.cllp, "");
        this.aah(this.chom);
        ium ium2 = new ium(this.chno.annr.amyh, new SFColorRGBA(new Color(87, 87, 87)), this.chno.annr.amyj, sjj.cwby);
        this.chon = new iuk(this.chno, null, new SFPoint(20, n17 += 30), new SFSize(n14, 14), ium2, 0.0f, 1.0f, 0.0f, nfb.chqr);
        this.aah(this.chon);
        this.choo = new SFComponentText(this.chno, "holding bar caption", new SFPoint(20, n17 += 18), new SFSize(n14, 18), this.cllr, "");
        this.aah(this.choo);
        n10 += 112;
        int n18 = 16;
        int n19 = (n9 - 16) / 2;
        int n20 = 76;
        int n21 = 130;
        int n22 = 12;
        int n23 = 12 + n19 + 16;
        int n24 = 180;
        this.abd(12, n10, n19, 180);
        this.abd(n23, n10, n19, 180);
        int n25 = n10 + 8;
        this.chop = new SFComponentText(this.chno, "holding affordable header", new SFPoint(20, n25), new SFSize(n19 - 16, 18), this.choc, nfb.chqw.fjh());
        this.aah(this.chop);
        this.choq = new SFComponentText(this.chno, "holding out of reach header", new SFPoint(n23 + 8, n25), new SFSize(n19 - 16, 18), this.choc, nfb.chqx.fjh());
        this.aah(this.choq);
        int n26 = n25 + 18 + 2;
        int n27 = 20;
        int n28 = n23 + 8;
        int n29 = n19 - 16;
        int n30 = 144;
        this.cway = new sjh(this, 20, n26, n29, 144, 76, this.choh);
        this.cwaz = new sjh(this, n28, n26, n29, 144, 130, this.choi);
        this.chov = new SFComponentText(this.chno, "holding build rules header", new SFPoint(12, n10 += 192), new SFSize(n9, 18), this.choc, nfb.chrf.fjh());
        this.aah(this.chov);
        int n31 = 96;
        this.abd(12, n10 += 20, n9, 96);
        this.chox = n14;
        for (n2 = 0; n2 < 5; ++n2) {
            this.chow[n2] = new SFComponentText(this.chno, "holding build rules " + n2, new SFPoint(20, n10 + 8 + n2 * 16), new SFSize(this.chox, 16), this.cllr, "");
            this.aah(this.chow[n2]);
        }
        this.choy = new SFComponentText(this.chno, "holding declaration header", new SFPoint(12, n10 += 108), new SFSize(n9, 18), this.choc, nfb.chrh.fjh());
        this.aah(this.choy);
        n2 = 180;
        int n32 = 30;
        int n33 = 138;
        this.abd(12, n10 += 20, n9, 138);
        int n34 = n10 + 8;
        this.chpb = n14;
        for (n = 0; n < 3; ++n) {
            this.choz[n] = new SFComponentText(this.chno, "holding declare status " + n, new SFPoint(20, n34 + n * 16), new SFSize(this.chpb, 16), this.cllr, "");
            this.aah(this.choz[n]);
        }
        this.chpc = new lfp((kbr)this.chno, null, new SFPoint(20, n34 += 54), new SFSize(180, 30), SFControlButton$Mode.Click, this.chno.awyx, nfb.chrm.fjh());
        this.chpc.pti().aaa(true, this.chpg);
        this.aah(this.chpc);
        n34 += 36;
        for (n = 0; n < 2; ++n) {
            this.chpa[n] = new SFComponentText(this.chno, "holding declare result " + n, new SFPoint(20, n34 + n * 16), new SFSize(this.chpb, 16), this.choe, "");
            this.aah(this.chpa[n]);
        }
        if (this.chnp.vic() != null) {
            this.aad(this.chnp.vic());
        }
    }

    void aad(qso qso2) {
        if (this.audk == null || qso2 == null) {
            return;
        }
        this.chpd = qso2;
        this.aae(qso2);
        this.aal(qso2);
        this.aaf(qso2);
        this.aag(qso2);
        this.aai(qso2);
        this.aaj(qso2);
    }

    private void aae(qso qso2) {
        String string = qso2.lbi != null && qso2.lbi.length() > 0 ? qso2.lbi : nfb.chqk.fjh();
        this.audk.bdx(string);
        String string2 = this.eki(qso2.chmg);
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(qso2.afsf);
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            this.chok.bdx(nfb.chqm.aad(new nly(string2)).fjh());
        } else {
            this.chok.bdx(nfb.chql.aad(new nly(string2), new nly(sFRaceAlliance.getDisplayUtterance().fjh())).fjh());
        }
    }

    private String eki(int n) {
        if (!SFCityType.isValidOrdinal(n)) {
            return nfb.chqj.fjh();
        }
        SFCityType sFCityType = SFCityType.getValueByOrdinal(n);
        if (sFCityType == SFCityType.FactionCity) {
            return nfb.chqh.fjh();
        }
        if (sFCityType == SFCityType.FactionHamlet) {
            return nfb.chqi.fjh();
        }
        return nfb.chqj.fjh();
    }

    private void aal(qso qso2) {
        int n;
        SFCityType sFCityType = SFCityType.values()[Math.max(0, Math.min(qso2.chmg, SFCityType.values().length - 1))];
        qcv qcv2 = this.chno.mfz().cdri;
        sgs sgs2 = null;
        if (sFCityType.isFaction() && qcv2 != null && qcv2.ymv()) {
            sgs2 = qcv2.fqi(qss.cra(qso2.lbi));
        }
        boolean bl = sFCityType.isFaction() && sgs2 != null;
        this.caf(bl);
        if (!bl) {
            return;
        }
        SFStructureStatus sFStructureStatus = SFStructureStatus.fromOrdinal(sgs2.cvme);
        Object object = qss.aaj(sFStructureStatus);
        if (sgs2.cvmg > 0) {
            object = (String)object + "   " + nfb.cxtw.aad(new nly(Integer.toString(sgs2.cvmh)), new nly(Integer.toString(sgs2.cvmg))).fjh();
        }
        this.cwat.bdx((String)object);
        String string = "";
        if (sgs2.utb() && (n = sgs2.cvmf - qcv2.usy()) > 0) {
            string = qss.aaa(sFStructureStatus, n);
        }
        this.cwau.bdx(string);
        this.cwav.bdx(this.yom());
    }

    private void caf(boolean bl) {
        if (this.cwas != null) {
            this.cwas.bew(!bl);
        }
        if (this.cwat != null) {
            this.cwat.bew(!bl);
        }
        if (this.cwau != null) {
            this.cwau.bew(!bl);
        }
        if (this.cwav != null) {
            this.cwav.bew(!bl);
        }
    }

    private static int cra(String string) {
        if (string == null) {
            return -1;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return -1;
        }
        SFTerritoryHoldingDef sFTerritoryHoldingDef = sFTerritoryMapConfig.getHoldingByName(string);
        if (sFTerritoryHoldingDef == null || sFTerritoryHoldingDef.Tile == null) {
            return -1;
        }
        int[] nArray = SFTerritoryMapConfig.gridFromTileCode(sFTerritoryHoldingDef.Tile);
        if (nArray == null) {
            return -1;
        }
        return qci.akr(nArray[0], nArray[1]);
    }

    private static String aaj(SFStructureStatus sFStructureStatus) {
        switch (sFStructureStatus) {
            case FACTION_BIND_STONE_INVULNERABLE: {
                return nfb.cxtp.fjh();
            }
            case FACTION_BIND_STONE_SHIELDED: {
                return nfb.cxtq.fjh();
            }
            case FACTION_BIND_STONE_COUNTING_DOWN: {
                return nfb.cxtr.fjh();
            }
            case FACTION_BIND_STONE_VULNERABLE: {
                return nfb.cxts.fjh();
            }
            case FACTION_SIEGE_DECLARED: 
            case FACTION_SIEGE_PREPARATION: 
            case FACTION_SIEGE_ACTIVE: {
                return new nmc(rhd.aae(sFStructureStatus)).fjh();
            }
        }
        return "";
    }

    private static String aaa(SFStructureStatus sFStructureStatus, int n) {
        nly nly2 = new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(n));
        switch (sFStructureStatus) {
            case FACTION_BIND_STONE_INVULNERABLE: {
                return nfb.cxtt.aad(nly2).fjh();
            }
            case FACTION_BIND_STONE_SHIELDED: 
            case FACTION_BIND_STONE_VULNERABLE: {
                return nfb.cxtu.aad(nly2).fjh();
            }
            case FACTION_BIND_STONE_COUNTING_DOWN: {
                return nfb.cxtv.aad(nly2).fjh();
            }
            case FACTION_SIEGE_DECLARED: 
            case FACTION_SIEGE_PREPARATION: 
            case FACTION_SIEGE_ACTIVE: {
                return new nhl(rhd.aaf(sFStructureStatus), 1).aad(new nly(rhc.emn(n))).fjh();
            }
        }
        return "";
    }

    private String yom() {
        if (SFGamelogicInfo.sdx() == null) {
            return "";
        }
        List list = SFGamelogicInfo.sdx().buildSortedVulnerableTimeRanges();
        if (list == null || list.isEmpty()) {
            return "";
        }
        TreeSet<CallSite> treeSet = new TreeSet<CallSite>();
        for (Object object : list) {
            treeSet.add((CallSite)((Object)(ntt.aag(((bmw)object).wqs()) + " - " + ntt.aag(((bmw)object).wqt()))));
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : treeSet) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(string);
        }
        return nfb.cxtz.aad(new nly(stringBuilder.toString()), new nly(ntt.ysu())).fjh();
    }

    private void aaf(qso qso2) {
        int n = qss.bcs(qso2.kzu);
        int n2 = qss.bcs(qso2.kzv);
        int n3 = qss.bcs(qso2.chmh);
        int n4 = qss.bcs(qso2.lct);
        if (n4 > 0) {
            this.atyk.bdx(nfb.clma.aad(new nls(n), new nls(n4)).fjh());
        } else {
            this.atyk.bdx(nfb.clmb.aad(new nls(n)).fjh());
        }
        if (n3 <= 0) {
            this.chom.bdx(nfb.clmd.aad(new nls(n2)).fjh());
            this.chon.abh(0.0f, 1.0f);
            this.chon.ahn(0.0);
            this.choo.aab(this.choe);
            this.choo.bdx(nfb.chqv.fjh());
            return;
        }
        this.chom.bdx(nfb.clmc.aad(new nls(n2), new nls(n3)).fjh());
        this.chon.abh(0.0f, n3);
        this.chon.ahn(Math.min(n2, n3));
        if (n2 >= n3) {
            this.choo.aab(this.chof);
            this.choo.bdx(nfb.chqu.fjh());
        } else {
            this.choo.aab(this.choe);
            this.choo.bdx(nfb.chqt.aad(new nls(n3 - n2)).fjh());
        }
    }

    private void aag(qso qso2) {
        String string;
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        ArrayList<String> arrayList3 = new ArrayList<String>();
        ArrayList<String> arrayList4 = new ArrayList<String>();
        int n = this.aah(qso2);
        float f = qso2.kzv;
        for (int i = 0; i < n; ++i) {
            String string2;
            string = qso2.chmk[i] == null ? "" : qso2.chmk[i];
            int n2 = qso2.chmm[i];
            int n3 = qso2.chmn[i];
            float f2 = qso2.chml[i];
            nmc nmc2 = new nmc(string);
            String string3 = string2 = n2 < 0 ? nfb.chrb.aad(nmc2).fjh() : nfb.chrc.aad(nmc2, new nls(n2), new nls(n3)).fjh();
            if (f2 <= f) {
                arrayList.add(string2);
                arrayList2.add(String.valueOf(qss.bcs(f2)));
                continue;
            }
            arrayList3.add(string2);
            arrayList4.add(nfb.chre.aad(new nls(qss.bcs(f2)), new nls(qss.bcs(f2 - f))).fjh());
        }
        String string4 = nfb.chqy.fjh();
        string = nfb.chqz.fjh();
        if (n == 0) {
            string4 = nfb.chra.fjh();
            string = "";
        }
        this.cway.aaa(arrayList, arrayList2, string4);
        this.cwaz.aaa(arrayList3, arrayList4, string);
    }

    private int aah(qso qso2) {
        if (qso2.chmk == null || qso2.chml == null || qso2.chmm == null || qso2.chmn == null) {
            return 0;
        }
        int n = qso2.chmk.length;
        n = Math.min(n, qso2.chml.length);
        n = Math.min(n, qso2.chmm.length);
        n = Math.min(n, qso2.chmn.length);
        return n;
    }

    private void abd(int n, int n2, int n3, int n4) {
        this.aah(new slr(this.chno, null, new SFPoint(n, n2 - 6), n3, false));
    }

    private void abn(int n, int n2, int n3) {
        kvo kvo2 = new kvo((kbr)this.chno, null, new SFPoint(n, n2), new SFSize(1, n3), this.chno.annr.awhl);
        kvo2.abw(sjj.cwbu);
        this.aah(kvo2);
    }

    private void aai(qso qso2) {
        int n = qss.bcs(qso2.chmh);
        int n2 = qss.bcs(SFGamelogicInfo.sdx() == null ? 0.0f : SFGamelogicInfo.sdx().getProsperityLossForGuardTowerDisable());
        this.aaa(this.chow, this.chnz, this.chox, nfb.chrg.aad(new nls(n), new nls(n2)).fjh());
    }

    private void aaj(qso qso2) {
        int n;
        if (qso2.chmi) {
            this.aaa(this.choz, this.chnz, this.chpb, nfb.chri.fjh());
            for (int i = 0; i < 3; ++i) {
                this.choz[i].aab(this.chof);
            }
            this.chpc.bew(true);
            return;
        }
        for (n = 0; n < 3; ++n) {
            this.choz[n].aab(this.choe);
        }
        int n2 = n = qso2.chmj != null && qso2.chmj.length() > 0 ? 1 : 0;
        if (n != 0) {
            this.aaa(this.choz, this.chnz, this.chpb, nfb.chrj.aad(new nly(qso2.chmj)).fjh());
        } else if (qso2.chmo) {
            this.aaa(this.choz, this.chnz, this.chpb, nfb.chrk.fjh());
        } else {
            this.aaa(this.choz, this.chnz, this.chpb, nfb.chrl.fjh());
        }
        this.chpc.bew(false);
    }

    void vck() {
        if (this.chpd == null || this.chpd.chlz == null) {
            return;
        }
        this.chnp.bqv(this.chpd.chlz);
    }

    void vif() {
        if (this.chpd == null || this.chpd.chlz == null) {
            this.aaa(nfb.chrp.fjh(), this.choe);
            return;
        }
        this.aaa(nfb.chrn.fjh(), this.choe);
        this.chnp.bqw(this.chpd.chlz);
    }

    void aac(qsm qsm2) {
        if (this.chpa[0] == null) {
            return;
        }
        if (qsm2.sji) {
            String string = this.chpd != null && this.chpd.lbi != null && this.chpd.lbi.length() > 0 ? this.chpd.lbi : nfb.chqk.fjh();
            this.aaa(nfb.chro.aad(new nly(string)).fjh(), this.chof);
            return;
        }
        String string = this.ekj(qsm2.chmf);
        this.aaa(string, this.chod);
        this.cha(string);
    }

    private void cha(String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        if (this.chno == null || this.chno.anur == null || this.chno.anur.anyj == null) {
            return;
        }
        this.chno.anur.anyj.cgz(string);
    }

    private String ekj(int n) {
        switch (n) {
            case 1: {
                return nfb.chrq.fjh();
            }
            case 2: {
                return nfb.chrr.fjh();
            }
            case 3: {
                return nfb.chrs.fjh();
            }
            case 4: {
                return nfb.chrt.fjh();
            }
        }
        return nfb.chru.aad(new nls(n)).fjh();
    }

    private void aaa(String string, kwy kwy2) {
        for (int i = 0; i < 2; ++i) {
            this.chpa[i].aab(kwy2);
        }
        this.aaa(this.chpa, this.chpa[0].pqp().bapz, this.chpb, string);
    }

    private void uzz() {
        if (this.chpa[0] == null) {
            return;
        }
        for (int i = 0; i < 2; ++i) {
            this.chpa[i].bdx("");
        }
    }

    private void aaa(SFComponentText[] sFComponentTextArray, kbp kbp2, int n, String string) {
        List list = this.chno.aab(kbp2, string, true, n, true);
        for (int i = 0; i < sFComponentTextArray.length; ++i) {
            sFComponentTextArray[i].bdx(i < list.size() ? (String)list.get(i) : "");
        }
    }

    private static int bcs(float f) {
        return Math.round(f);
    }

    @Override
    protected void beu(boolean bl) {
        super.beu(bl);
        this.chnp.umj().aaa(bl, this.chph);
        this.chnp.vid().aaa(bl, this.chpi);
        this.chpe.slb().aaa(bl, this.chpf);
        if (bl) {
            this.uzz();
            if (!this.chpe.sla()) {
                this.chpe.aiw(5.0);
            }
        } else {
            if (this.chpe.sla()) {
                this.chpe.slc();
            }
            this.chnp.vie();
        }
    }
}

