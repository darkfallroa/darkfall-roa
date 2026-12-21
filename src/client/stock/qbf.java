// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;
import spenefett.gui.darkfall.windowfactories.SFMaintenanceCapitalColumn;
import spenefett.gui.darkfall.windowfactories.SFMaintenanceCapitalColumn$Action;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qbf
extends jyp {
    private static final int ccym = 10;
    private static final long ccyn = 86400000L;
    private final SFGuiDarkfall ccyo;
    private final qaw ccyp;
    private final Color ccyq = new Color(235, 191, 92);
    private final Color ccyr = new Color(255, 215, 110);
    private final Color ccys = new Color(120, 205, 120);
    private final Color ccyt = new Color(165, 155, 135);
    private final Color ccyu = new Color(245, 215, 140);
    private final kbp ccyv = new kbp("Arial", 11, 800, false);
    private final kbp ccyw = new kbp("Arial", 9, 800, false);
    private final kbp ccyx = new kbp("Arial", 10, 800, false);
    private final kbp ccyy = new kbp("Arial", 9, 800, false);
    private final kbp ccyz = new kbp("Arial", 9, 800, false);
    private final kwy ccza = new kwz(this.ccyy, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy cczb = new kwz(this.ccyv, new SFColorRGBA(this.ccyr), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczc = new kwz(this.ccyz, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczd = new kwz(this.ccyw, new SFColorRGBA(this.ccyu), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ccze = new kwz(this.ccyx, new SFColorRGBA(this.ccyu), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczf = new kwz(this.ccyy, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczg = new kwz(this.ccyy, new SFColorRGBA(this.ccyr), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczh = new kwz(this.ccyy, new SFColorRGBA(this.ccys), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczi = new kwz(this.ccyy, new SFColorRGBA(this.ccyq), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczj = new kwz(this.ccyy, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczk = new kwz(this.ccyy, new SFColorRGBA(this.ccyq), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczl = new kwz(this.ccyz, new SFColorRGBA(this.ccys), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczm = new kwz(this.ccyz, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cczn = new kwz(this.ccyz, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cczo = new kwz(this.ccyy, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final SFColorRGBA cczp = new SFColorRGBA(new Color(120, 120, 120));
    private static final int ceep = 3;
    private static final int ceer = 4;
    private final kwy cevw = new kxa(this.ccyy, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final kwy cevx = new kxa(this.ccyz, new SFColorRGBA(this.ccyt), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final SFComponentText[] cevy = new SFComponentText[3];
    private final SFComponentText[] cevz = new SFComponentText[4];
    private int cewa;
    private int cewb;
    private SFComponentText ccxv;
    private SFComponentText cczq;
    private SFComponentText cczr;
    private final SFComponentText[] cczs = new SFComponentText[10];
    private final SFComponentText[] cczt = new SFComponentText[10];
    private final SFComponentText[] cczu = new SFComponentText[10];
    private final SFComponentText[] cczv = new SFComponentText[10];
    private final SFComponentText[] cczw = new SFComponentText[10];
    private final lfp[] cczx = new lfp[10];
    private final lfp[] cczy = new lfp[10];
    private final lfr[] cwbm = new lfr[10];
    private SFComponentText cczz;
    private SFComponentText cdaa;
    private lfp cdab;
    private final SFGUID[] cdac = new SFGUID[10];
    private final boolean[] cdad = new boolean[10];
    private final List cdae = new ArrayList();
    private int cdaf = 0;
    final ArrayDeque cdag = new ArrayDeque();
    final SFMaintenanceCapitalColumn cwbn = new SFMaintenanceCapitalColumn();
    boolean cwbo = false;
    private final ndk cdah = new qbg(this);
    private final ndq cdai = new qbh(this);
    private final nkq cdaj;
    private final ndk cdak = new qbi(this);
    qae cdal;

    public qbf(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "HOLDING_MAINTENANCE", 20, null, sFGuiDarkfall.annr.cctl, sFGuiDarkfall.aae(sFGuiDarkfall.annr.cctk, sFGuiDarkfall.annr.cctl), false);
        this.ccyo = sFGuiDarkfall;
        this.ccyp = sFGuiDarkfall.mfz().cctr;
        this.cdaj = new nkq(sFGuiDarkfall.mfz().bcam, true);
        this.cdaj.aiv(1.0);
    }

    void efp(int n) {
        if (n < 0 || n >= 10 || !this.cdad[n]) {
            return;
        }
        this.ccyp.bpc(this.cdac[n]);
        this.cdad[n] = false;
        this.cczx[n].bga(true);
        this.cczx[n].acc(this.cczp);
        this.cdab.bga(true);
        this.cdab.acc(this.cczp);
    }

    void efz(int n) {
        if (n < 0 || n >= 10 || this.cdac[n] == null) {
            return;
        }
        qae qae2 = this.ccyp.uml();
        boolean bl = qae2 != null && qae2.ccrq != null && n < qae2.ccrq.length && qae2.ccrq[n];
        this.ccyp.abr(this.cdac[n], !bl);
    }

    void fqx(int n) {
        if (n < 0 || n >= 10 || this.cdac[n] == null || this.cdal == null || this.cwbo) {
            return;
        }
        long l = System.currentTimeMillis();
        sjf sjf2 = SFMaintenanceCapitalColumn.aaa(this.cdac[n], this.cdal.ccrb, this.cdal.cqrj, this.cdal.cqrk, this.cdal.cqrl, l, false);
        if (!sjf2.cwam || !sjf2.cwan) {
            return;
        }
        if (this.cwbn.aan(n, l)) {
            this.ccyp.bxy(sjf2.cwap == SFMaintenanceCapitalColumn$Action.CLEAR ? null : this.cdac[n]);
            this.cwbo = true;
        }
        this.aac(this.cdal);
    }

    void umo() {
        this.cdag.clear();
        this.cdag.addAll(this.cdae);
        if (this.cdag.isEmpty()) {
            return;
        }
        this.cdab.bga(true);
        this.cdab.acc(this.cczp);
        for (SFGUID sFGUID : this.cdag) {
            int n = this.bpd(sFGUID);
            if (n < 0) continue;
            this.cdad[n] = false;
            this.cczx[n].bga(true);
            this.cczx[n].acc(this.cczp);
        }
        this.ump();
    }

    void ump() {
        while (!this.cdag.isEmpty()) {
            SFGUID sFGUID = (SFGUID)this.cdag.poll();
            if (!this.cdae.contains(sFGUID)) continue;
            this.ccyp.bpc(sFGUID);
            return;
        }
    }

    private int bpd(SFGUID sFGUID) {
        for (int i = 0; i < 10; ++i) {
            if (this.cdac[i] == null || !this.cdac[i].equals(sFGUID)) continue;
            return i;
        }
        return -1;
    }

    private String ega(int n) {
        if (!SFCityType.isValidOrdinal(n)) {
            return "";
        }
        SFCityType sFCityType = SFCityType.getValueByOrdinal(n);
        return sFCityType == SFCityType.ClanHamlet ? nfb.cddn.fjh() : nfb.cddm.fjh();
    }

    private String acr(long l) {
        if (l <= 0L) {
            return nfb.cddr.fjh();
        }
        long l2 = l / 60000L;
        long l3 = l2 / 1440L;
        long l4 = l2 % 1440L / 60L;
        long l5 = l2 % 60L;
        StringBuilder stringBuilder = new StringBuilder();
        if (l3 > 0L) {
            stringBuilder.append(l3).append('d').append(' ').append(l4).append('h');
        } else if (l4 > 0L) {
            stringBuilder.append(l4).append('h').append(' ').append(l5).append('m');
        } else {
            stringBuilder.append(l5).append('m');
        }
        return stringBuilder.toString();
    }

    @Override
    public void ora() {
        int n;
        int n2;
        int n3;
        int n4;
        this.mfl().aah(nfb.cddc);
        int n5 = this.ost().ovt();
        int n6 = this.ost().ovu();
        int n7 = 8;
        int n8 = 64;
        int n9 = 18;
        int n10 = 86;
        int n11 = 22;
        int n12 = 112;
        int n13 = 340;
        this.cewa = Math.max(200, n5 - 16 - 340 - 10);
        int n14 = 14;
        for (n4 = 0; n4 < 3; ++n4) {
            this.cevy[n4] = new SFComponentText(this.ccyo, "maint subtitle " + n4, new SFPoint(8, 2 + n4 * 14), new SFSize(this.cewa, 14), this.cevw, "");
            this.aah(this.cevy[n4]);
        }
        this.ccxv = new SFComponentText(this.ccyo, "maint points", new SFPoint(n5 - 8 - 340, 2), new SFSize(340, 22), this.cczb, "");
        this.aah(this.ccxv);
        this.cczq = new SFComponentText(this.ccyo, "maint points caption", new SFPoint(n5 - 8 - 340, 24), new SFSize(340, 16), this.cczc, nfb.cddf.fjh());
        this.aah(this.cczq);
        n4 = 8;
        int n15 = 210;
        int n16 = 226;
        int n17 = 64;
        int n18 = 298;
        int n19 = 130;
        int n20 = 436;
        int n21 = 90;
        int n22 = 534;
        int n23 = 100;
        int n24 = 642;
        int n25 = 110;
        int n26 = 760;
        int n27 = 150;
        int n28 = n5 - 8 - 760 - 8 - 150;
        int n29 = 760 + n28 + 8;
        int n30 = 66;
        this.aah(new SFComponentText(this.ccyo, "maint col holding", new SFPoint(8, n30), new SFSize(210, 18), this.cczd, nfb.cddg.fjh()));
        this.aah(new SFComponentText(this.ccyo, "maint col type", new SFPoint(226, n30), new SFSize(64, 18), this.cczd, nfb.cddh.fjh()));
        this.aah(new SFComponentText(this.ccyo, "maint col cost", new SFPoint(298, n30), new SFSize(130, 18), this.cczd, nfb.cddi.fjh()));
        this.aah(new SFComponentText(this.ccyo, "maint col status", new SFPoint(436, n30), new SFSize(90, 18), this.cczd, nfb.cddj.fjh()));
        this.aah(new SFComponentText(this.ccyo, "maint col due", new SFPoint(534, n30), new SFSize(100, 18), this.cczd, nfb.cddk.fjh()));
        this.aah(new SFComponentText(this.ccyo, "maint col actions", new SFPoint(642, n30), new SFSize(110 + n28, 18), this.cczd, nfb.cddl.fjh()));
        this.aah(new SFComponentText(this.ccyo, "maint col capital", new SFPoint(n29, n30), new SFSize(150, 18), this.cczd, nfb.cxwl.fjh()));
        for (n3 = 0; n3 < 10; ++n3) {
            n2 = 86 + n3 * 22;
            this.cczs[n3] = new SFComponentText(this.ccyo, "maint name " + n3, new SFPoint(8, n2), new SFSize(210, 22), this.ccze, "");
            this.aah(this.cczs[n3]);
            this.cczt[n3] = new SFComponentText(this.ccyo, "maint type " + n3, new SFPoint(226, n2), new SFSize(64, 22), this.cczf, "");
            this.aah(this.cczt[n3]);
            this.cczu[n3] = new SFComponentText(this.ccyo, "maint cost " + n3, new SFPoint(298, n2), new SFSize(130, 22), this.cczg, "");
            this.aah(this.cczu[n3]);
            this.cczv[n3] = new SFComponentText(this.ccyo, "maint status " + n3, new SFPoint(436, n2), new SFSize(90, 22), this.cczh, "");
            this.aah(this.cczv[n3]);
            this.cczw[n3] = new SFComponentText(this.ccyo, "maint due " + n3, new SFPoint(534, n2), new SFSize(100, 22), this.cczj, "");
            this.aah(this.cczw[n3]);
            this.cczx[n3] = new lfp((kbr)this.ccyo, null, new SFPoint(642, n2 + 1), new SFSize(110, 20), SFControlButton$Mode.Click, this.ccyo.awyx, nfb.cdds.fjh());
            this.cczx[n3].pti().aaa(true, new qbk(this, n3));
            this.aah(this.cczx[n3]);
            this.cczy[n3] = new lfp((kbr)this.ccyo, null, new SFPoint(760, n2 + 1), new SFSize(n28, 20), SFControlButton$Mode.Click, this.ccyo.awyx, "");
            this.cczy[n3].pti().aaa(true, new qbj(this, n3));
            this.aah(this.cczy[n3]);
            this.cwbm[n3] = new lfr((kbr)this.ccyo, null, new SFPoint(n29, n2 + 1), new SFSize(150, 20), SFControlButton$Mode.Click, this.ccyo.awyx, "");
            this.cwbm[n3].pti().aaa(true, new sji(this, n3));
            this.aah(this.cwbm[n3]);
        }
        this.cczr = new SFComponentText(this.ccyo, "maint no holdings", new SFPoint(8, 86), new SFSize(n5 - 16, 22), this.cczo, nfb.cddz.fjh());
        this.aah(this.cczr);
        n3 = n6 - 112;
        n2 = 190;
        int n31 = 30;
        this.cdab = new lfp((kbr)this.ccyo, null, new SFPoint(n5 - 190 - 8, n3), new SFSize(190, 30), SFControlButton$Mode.Click, this.ccyo.awyx, "");
        this.cdab.pti().aaa(true, this.cdah);
        this.aah(this.cdab);
        this.cczz = new SFComponentText(this.ccyo, "maint pay all hint", new SFPoint(8, n3 + 2), new SFSize(n5 - 190 - 16 - 10, 16), this.cczn, nfb.cddw.fjh());
        this.aah(this.cczz);
        this.cdaa = new SFComponentText(this.ccyo, "maint rights hint", new SFPoint(8, n3 + 18), new SFSize(n5 - 190 - 16 - 10, 16), this.cczn, nfb.cddx.fjh());
        this.aah(this.cdaa);
        this.cewb = n5 - 16;
        int n32 = 12;
        for (n = 0; n < 4; ++n) {
            this.cevz[n] = new SFComponentText(this.ccyo, "maint info footer " + n, new SFPoint(8, n3 + 38 + n * 12), new SFSize(this.cewb, 12), this.cevx, "");
            this.aah(this.cevz[n]);
        }
        for (n = 0; n < 10; ++n) {
            this.acf(n, false);
        }
        this.cczr.bew(true);
        this.cdab.bga(true);
        if (this.ccyp.uml() != null) {
            this.aac(this.ccyp.uml());
        }
    }

    private void aaa(SFComponentText[] sFComponentTextArray, kbp kbp2, int n, String string) {
        List list = this.ccyo.aab(kbp2, string, true, n, true);
        for (int i = 0; i < sFComponentTextArray.length; ++i) {
            sFComponentTextArray[i].bdx(i < list.size() ? (String)list.get(i) : "");
        }
    }

    void aac(qae qae2) {
        int n;
        if (this.cevy[0] == null) {
            return;
        }
        this.aaa(this.cevy, this.ccyy, this.cewa, nfb.cddd.fjh());
        this.aaa(this.cevz, this.ccyz, this.cewb, nfb.cddy.fjh());
        this.cdal = qae2;
        this.ccxv.bdx(nfb.cdde.aad(new nls((int)qae2.ccra)).fjh());
        int n2 = qae2.rif != null ? qae2.rif.length : 0;
        this.cczr.bew(n2 > 0);
        this.cdae.clear();
        this.cdaf = 0;
        long l = System.currentTimeMillis();
        for (n = 0; n < 10; ++n) {
            boolean bl;
            boolean bl2;
            if (n >= n2) {
                this.cdac[n] = null;
                this.cdad[n] = false;
                this.acf(n, false);
                continue;
            }
            this.acf(n, true);
            SFGUID sFGUID = qae2.rif[n];
            String string = qae2.lur != null && n < qae2.lur.length ? qae2.lur[n] : "";
            int n3 = qae2.aghl != null && n < qae2.aghl.length ? qae2.aghl[n] : -1;
            int n4 = qae2.ccrc != null && n < qae2.ccrc.length ? qae2.ccrc[n] : 0;
            double d = qae2.ccrp != null && n < qae2.ccrp.length ? qae2.ccrp[n] : 0.0;
            boolean bl3 = qae2.ccrq != null && n < qae2.ccrq.length && qae2.ccrq[n];
            this.cdac[n] = sFGUID;
            boolean bl4 = SFMaintenanceCapitalColumn.aea(sFGUID, qae2.cqrk);
            this.cczs[n].bdx((string != null ? string : "") + (String)(bl4 ? " (" + nfb.cxwm.fjh() + ")" : ""));
            this.cczt[n].bdx(this.ega(n3));
            this.cczu[n].bdx(nfb.cddo.aad(new nls(n4)).fjh());
            long l2 = (long)(d - (double)l);
            boolean bl5 = bl2 = l2 <= 86400000L;
            if (bl2) {
                this.cczv[n].aab(this.cczi);
                this.cczv[n].bdx(nfb.cddq.fjh());
                this.cczw[n].aab(this.cczk);
            } else {
                this.cczv[n].aab(this.cczh);
                this.cczv[n].bdx(nfb.cddp.fjh());
                this.cczw[n].aab(this.cczj);
            }
            this.cczw[n].bdx(this.acr(l2));
            boolean bl6 = qae2.ccra >= (long)n4;
            this.cdad[n] = bl = qae2.ccrb && bl6;
            this.cczx[n].bga(!bl);
            this.cczx[n].acc(!bl ? this.cczp : (bl2 ? new SFColorRGBA(this.ccyq) : SFColorRGBA.COLORSHIFT_NEUTRAL));
            if (bl3) {
                this.cczy[n].aad(this.cczl);
                this.cczy[n].setText(nfb.cddt.fjh());
            } else {
                this.cczy[n].aad(this.cczm);
                this.cczy[n].setText(nfb.cddu.fjh());
            }
            this.cczy[n].bga(!qae2.ccrb);
            this.aaa(n, SFMaintenanceCapitalColumn.aaa(sFGUID, qae2.ccrb, qae2.cqrj, qae2.cqrk, qae2.cqrl, l, this.cwbn.aga(l) == n));
            if (!bl2 || sFGUID == null) continue;
            this.cdae.add(sFGUID);
            this.cdaf += n4;
        }
        this.cdab.setText(nfb.cddv.aad(new nls(this.cdaf)).fjh());
        n = qae2.ccrb && !this.cdae.isEmpty() && qae2.ccra >= (long)this.cdaf ? 1 : 0;
        this.cdab.bga(n == 0);
        this.cdab.acc(n != 0 ? SFColorRGBA.COLORSHIFT_NEUTRAL : this.cczp);
    }

    private void acf(int n, boolean bl) {
        this.cczs[n].bew(!bl);
        this.cczt[n].bew(!bl);
        this.cczu[n].bew(!bl);
        this.cczv[n].bew(!bl);
        this.cczw[n].bew(!bl);
        this.cczx[n].bew(!bl);
        this.cczy[n].bew(!bl);
        this.cwbm[n].bew(!bl);
    }

    private void aaa(int n, sjf sjf2) {
        this.cwbm[n].bew(!sjf2.cwam);
        if (!sjf2.cwam) {
            return;
        }
        this.cwbm[n].bga(!sjf2.cwan || this.cwbo);
        this.cwbm[n].acc(!sjf2.cwan || this.cwbo ? this.cczp : (sjf2.aycl ? new SFColorRGBA(this.ccyq) : SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.cwbm[n].setText(sjf2.aycl ? nfb.cxwp.fjh() : (sjf2.cwap == SFMaintenanceCapitalColumn$Action.CLEAR ? nfb.cxwo.fjh() : nfb.cxwn.fjh()));
        String string = !sjf2.cwan ? nfb.cxwt.aad(new nls(sjf2.cwaq), new nls(sjf2.cwar)).fjh() : (sjf2.aycl ? nfb.cxws.fjh() : (sjf2.cwap == SFMaintenanceCapitalColumn$Action.CLEAR ? nfb.cxwr.fjh() : nfb.cxwq.fjh()));
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.ccyo.axbq, string));
        this.cwbm[n].aeq(arrayList);
    }

    @Override
    protected void beu(boolean bl) {
        super.beu(bl);
        this.ccyp.umj().aaa(bl, this.cdai);
        this.cdaj.slb().aaa(bl, this.cdak);
        if (bl) {
            if (!this.cdaj.sla()) {
                this.cdaj.aiw(1.0);
            }
        } else {
            if (this.cdaj.sla()) {
                this.cdaj.slc();
            }
            this.cdag.clear();
            this.cwbn.reset();
            this.cwbo = false;
            SFManagerForCitybuilding sFManagerForCitybuilding = this.ccyo.mfz().aogm;
            if (sFManagerForCitybuilding.ofv() != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
                sFManagerForCitybuilding.ogc();
            }
        }
    }
}

