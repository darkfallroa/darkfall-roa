// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.IObserverTableHeaderButton$SortOrder;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentClanHoldingsTab
extends kgd {
    private static final int cfyp = 41;
    private static final int cfyq = 28;
    private static final int cfyr = 34;
    private static final float cfys = 0.72f;
    private static final int cfyt = 8;
    private static final int cfyu = 260;
    public final SFGuiDarkfall anzq;
    private final SFManagerForCharacter azbz;
    private jyy azbx;
    private jyt azby;
    private kgb ayuy;
    private SFComponentText cfyv;
    private lev cfyw;
    private laz cfyx;
    private qmt cfyy;
    private SFComponentText atgl;
    private jdz axwt;
    private final List cfyz = new ArrayList();
    private int cfza = 400;
    private int cfzb = 400;
    private boolean cfzc = false;
    private kay cfxv;
    private SFComponentText cfxw;
    private kay cfxx;
    private List cfzd = new ArrayList();
    private SFGUID cfze;
    private lfi cfzf;
    private lfi cfzg;
    private lfp cfzh;
    private SFGUID cfzi;
    private int cfzj;
    private int cfzk;
    private nkj axwm;
    private final ndk azca = new klx(this);
    public final kwy azcb = new kwz(new kbp("Arial", 9, 400, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cfzl = new kwz(new kbp("Arial", 9, 400, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cfzm = new kwz(new kbp("Arial", 9, 400, false), new SFColorRGBA(new Color(190, 165, 110)), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cfzn = new kwz(new kbp("Arial", 10, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cfzo = new kwz(new kbp("Arial", 9, 400, false), sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cfzp = new kwz(new kbp("Arial", 12, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cfzq = new kxa(new kbp("Arial", 9, 400, false), sjj.cwch, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    final kwy cfzr = new kxa(new kbp("Arial", 9, 400, false), sjj.cwcj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public final kwy cfzs = new kxa(new kbp("Arial", 9, 400, false), sjj.cwch, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public final kwy cfzt = new kxa(new kbp("Arial", 9, 400, false), sjj.cwcj, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private static final int cfzu = 130;
    private static final int cfzv = 14;
    private boolean cwww;
    private double cwwx;
    private final ndk cfzw = new kmc(this);
    private final ndq azcx = new kmd(this);
    private final lfk cfzx = new kmg(this);
    private final ndk cfzy = new kmh(this);
    private final ndk cfzz = new kmi(this);
    private static final int cgaa = 100;
    private final ndq awgn = new kmj(this);
    private final ndk azcy = new kly(this);

    public SFComponentClanHoldingsTab(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.azbz = sFGuiDarkfall.mfz().aofz;
        this.azbx = new jyy(sFGuiDarkfall, "mayor management", "MayorManagementWindow", 1220, null, new SFSize(420, 420), this.ovm(), this.azbz);
        this.azbx.aae(this.azcy);
        this.azby = new jyt(sFGuiDarkfall, "bindstone management", "BindstoneManagementWindow", 1220, null, new SFSize(560, 420), this.ovm(), this.azbz);
        this.aay(sFSize);
        this.abc(sFSize);
        this.aba(sFSize);
        this.abb(sFSize);
        this.axwt = kfa.aaj(sFGuiDarkfall);
        this.aal(this.axwt);
        this.aaa(nfb.cgru, true);
    }

    private void aay(SFSize sFSize) {
        this.ayuy = new kgb(this.anzq, "holdings search", new SFPoint(0, 5), new SFSize(200, 30));
        this.ayuy.aaj(nfb.cgrh);
        this.aal(this.ayuy);
        this.cfyv = new SFComponentText(this.anzq, "text", new SFPoint(sFSize.W - 130 - 14, 5), new SFSize(130, 30), this.cfzm, "");
        this.aal(this.cfyv);
    }

    private void abc(SFSize sFSize) {
        this.cfyy = new qmt(this, this.anzq, "holdings header", new SFPoint(0, 41), new SFSize(sFSize.W, 28));
        this.aal(this.cfyy);
        this.cfyw = new lev(this.anzq, "holdings viewport", new SFPoint(0, 69), new SFSize(sFSize.W, sFSize.H - 41 - 28), this.anzq.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cfyw);
        this.cfyx = new laz(this.anzq, "holdings workspace", new SFPoint(1, 1), new SFSize(0, 0), this.anzq.axac);
        this.cfyw.pvk().ouf().aaa(this.cfyx);
        this.atgl = new SFComponentText(this.anzq, "text", new SFPoint(0, 81), new SFSize(sFSize.W, 30), this.anzq.awwd, "");
        this.aal(this.atgl);
        this.atgl.bew(true);
    }

    private void aba(SFSize sFSize) {
        this.cfxv = new kay(this.anzq, "holdings detail panel", new SFPoint(0, 0), new SFSize(1, 1));
        this.aal(this.cfxv);
        kvo kvo2 = new kvo((kbr)this.anzq, "background sprite", SFPoint.ZERO, new SFSize(1, 1), this.anzq.annr.awhl);
        this.cfxv.aal(kvo2);
        kvo2.abw(new SFColorRGBA(new Color(0, 0, 0, 90)));
        this.cfxw = new SFComponentText(this.anzq, "text", new SFPoint(10, 20), new SFSize(1, 60), this.anzq.awvu, nfb.cgrt.fjh());
        this.cfxv.aal(this.cfxw);
        this.cfxx = new kay(this.anzq, "holdings detail content", new SFPoint(0, 0), new SFSize(1, 1));
        this.cfxv.aal(this.cfxx);
        this.cfxx.bew(true);
    }

    private void abb(SFSize sFSize) {
        int n = (int)((float)sFSize.W * 0.72f);
        int n2 = Math.max(260, sFSize.W - n - 8);
        this.cfza = n = sFSize.W - n2 - 8;
        this.cfzb = sFSize.H;
        if (this.cfyy != null) {
            this.cfyy.ejs(n);
        }
        if (this.cfyw != null) {
            this.cfyw.aak(new SFSize(n, sFSize.H - 41 - 28));
        }
        if (this.atgl != null) {
            this.atgl.ddw(n);
        }
        if (this.cfxv != null) {
            this.cfxv.ahl(n + 8, 41);
            this.cfxv.aak(new SFSize(n2, sFSize.H - 41));
            for (SFComponent sFComponent : this.cfxv.oxp()) {
                if (!(sFComponent instanceof kvo)) continue;
                ((kvo)sFComponent).aak(this.cfxv.ovl());
            }
            if (this.cfxw != null) {
                this.cfxw.ddw(n2 - 20);
            }
            if (this.cfxx != null) {
                this.cfxx.aak(new SFSize(n2, this.cfxv.ovu()));
            }
        }
        this.cfzc = true;
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.anzq.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.anzq.anoz.aorp.axdw.axud.piq());
        this.abb(sFSize);
        if (this.axwt != null) {
            this.axwt.abk(new SFPoint(sFSize.W / 2 - 16, sFSize.H / 2 - 16));
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bfw(true);
        this.pjd();
    }

    @Override
    public void cne() {
        this.bfw(false);
        this.azby.mfk();
        this.azby = null;
        this.azbx.mfk();
        this.azbx = null;
        super.cne();
    }

    private void bfw(boolean bl) {
        this.azbz.oav().aaa(bl, this.azcx);
        this.azbz.oax().aaa(bl, this.awgn);
        this.azbz.vbq().aaa(bl, this.cfzz);
        this.anzq.axkj.rym().aaa(bl, this.azca);
        this.ayuy.pen().aaa(bl, this.cfzw);
    }

    public void pjd() {
        this.aaa(nfb.cgru, true);
        this.cwww = !this.azbz.aai(this.ayuy.getText(), IObserverTableHeaderButton$SortOrder.Ascending.toString(), SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal());
        this.cwwx = this.anzq.axkj.ryj() + 1.0;
    }

    public void vcn() {
        if (this.axwm == null) {
            this.axwm = new nkj(this.anzq.axkj.ryj(), 0.5);
        } else {
            this.axwm.aiq(this.anzq.axkj.ryj());
        }
    }

    public void bgf() {
        if (this.cwww && this.anzq.axkj.ryj() >= this.cwwx) {
            this.pjd();
        }
        if (this.axwm != null && this.axwm.aip(this.anzq.axkj.ryj())) {
            this.axwm = null;
            this.pjd();
        }
        if (this.cfzc) {
            this.cfzc = false;
            if (this.cfyy != null) {
                this.cfyy.ejs(this.cfza);
            }
            if (this.cfyw != null) {
                this.cfyw.aak(new SFSize(this.cfza, this.cfzb - 41 - 28));
            }
            this.vco();
            if (this.cfyv != null) {
                this.cfyv.ddu(this.ovt() - 130 - 14);
            }
            if (this.cfze != null) {
                this.vcl();
            }
        }
    }

    private void vco() {
        int n = this.cfza;
        for (qmu qmu2 : this.cfyz) {
            qmu2.ejs(n);
        }
    }

    private void aaa(nlg nlg2, boolean bl) {
        if (this.atgl == null) {
            return;
        }
        this.atgl.bdx(nlg2 == null ? "" : nlg2.fjh());
        this.atgl.bew(nlg2 == null);
        this.cfyw.bew(nlg2 != null);
        this.cfyy.bew(nlg2 != null);
        if (this.axwt != null) {
            if (bl) {
                this.axwt.bmb();
            } else {
                this.axwt.stop();
            }
        }
    }

    public void aae(ewm ewm2) {
        boolean bl;
        for (Object object : this.cfyz) {
            ((SFComponent)object).ous();
        }
        this.cfyz.clear();
        this.cfzd.clear();
        if (ewm2.aghc != null && ewm2.aghe != null && ewm2.aghd != null && ewm2.aghh != null && ewm2.aghn != null && ewm2.aghj != null) {
            for (int i = 0; i < ewm2.aghc.length; ++i) {
                Object object;
                object = new qms();
                ((qms)object).awgi = ewm2.aghe[i];
                ((qms)object).amo = ewm2.aghc[i];
                ((qms)object).cgad = ewm2.aghd[i];
                ((qms)object).cgae = ewm2.aghl != null && i < ewm2.aghl.length ? ewm2.aghl[i] : -1;
                ((qms)object).cgaf = ewm2.aghh[i];
                ((qms)object).cftb = ewm2.aghi != null && i < ewm2.aghi.length ? ewm2.aghi[i] : 0;
                ((qms)object).cgag = ewm2.aghn[i];
                ((qms)object).cgah = ewm2.aghj[i];
                ((qms)object).cgai = ewm2.agho != null && i < ewm2.agho.length ? ewm2.agho[i] : 0.0;
                ((qms)object).cgaj = ewm2.balm != null && i < ewm2.balm.length ? ewm2.balm[i] : SFClanBankAccessPolicy.AccessToAll.ordinal();
                ((qms)object).cgak = ewm2.balp != null && i < ewm2.balp.length ? ewm2.balp[i] : SFGuardTowerKOSPolicy.KillOnlyEnemies.ordinal();
                this.cfzd.add(object);
            }
        }
        int n = this.cfza;
        for (qms qms2 : this.cfzd) {
            qmu qmu2 = new qmu(this, this.anzq, "holding row", new SFPoint(0, this.cfyz.size() * 34), new SFSize(n, 34));
            qmu2.aab(qms2);
            qmu2.aap(qms2.awgi != null && qms2.awgi.equals(this.cfze));
            this.cfyx.aal(qmu2);
            this.cfyz.add(qmu2);
        }
        this.cfyx.ddw(n);
        this.cfyx.ddx(Math.max(this.cfyz.size() * 34, this.cfyw.ovu()));
        this.cfyv.bdx(nfb.cgri.fjh() + " " + this.cfzd.size());
        boolean bl2 = bl = this.ayuy.getText() != null && !this.ayuy.getText().isEmpty();
        if (this.cfzd.isEmpty() && !bl) {
            this.aaa(nfb.cgrr, false);
        } else if (this.cfzd.isEmpty()) {
            this.aaa(nfb.cgrs, false);
        } else {
            this.aaa((nlg)null, false);
        }
        if (this.cfze != null && this.bqc(this.cfze) == null) {
            this.cfze = null;
        }
        this.vcl();
    }

    private qms bqc(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (qms qms2 : this.cfzd) {
            if (!sFGUID.equals(qms2.awgi)) continue;
            return qms2;
        }
        return null;
    }

    public void bqd(SFGUID sFGUID) {
        this.cfze = sFGUID;
        for (qmu qmu2 : this.cfyz) {
            qmu2.aap(qmu2.cgav != null && qmu2.cgav.equals(sFGUID));
        }
        this.vcl();
    }

    private void vcl() {
        Object object;
        qms qms2 = this.bqc(this.cfze);
        for (SFComponent sFComponent : new ArrayList(this.cfxx.oxp())) {
            sFComponent.ous();
        }
        this.cfzf = null;
        this.cfzg = null;
        this.cfzh = null;
        this.cfzi = null;
        if (qms2 == null) {
            this.cfxw.bdx(this.cfzd.isEmpty() ? "" : nfb.cgrt.fjh());
            this.cfxw.bew(this.cfzd.isEmpty());
            this.cfxx.bew(true);
            return;
        }
        this.cfxw.bew(true);
        this.cfxx.bew(false);
        int n = this.cfxx.ovt();
        int n2 = 10;
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(10, n2), new SFSize(n - 20, 26), this.cfzp, qms2.amo);
        this.cfxx.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.anzq, "text", new SFPoint(10, n2 += 26), new SFSize(n - 20, 20), this.cfzo, qms2.vct() + " - " + qms2.cgad);
        this.cfxx.aal(sFComponentText2);
        n2 += 30;
        n2 = this.aac(n2, n, nfb.cgrv);
        SFComponentText sFComponentText3 = new SFComponentText(this.anzq, "text", new SFPoint(10, n2), new SFSize(n - 20, 20), qms2.cgah ? this.cfzr : this.cfzq, qms2.cgah ? nfb.cgrq.fjh() : nfb.cgrp.fjh());
        this.cfxx.aal(sFComponentText3);
        n2 += 22;
        String string = this.aaa(qms2);
        if (!"-".equals(string)) {
            object = new SFComponentText(this.anzq, "text", new SFPoint(10, n2), new SFSize(n - 20, 20), this.cfzo, string);
            this.cfxx.aal((SFComponent)object);
            n2 += 22;
        }
        n2 += 8;
        n2 = this.aac(n2, n, nfb.cgrw);
        n2 = this.aaa(n2, n, nfb.cgrz.fjh(), qms2.cgag != null && !qms2.cgag.isEmpty() ? qms2.cgag : nfb.cgsa.fjh());
        object = qms2.awgi;
        lfp lfp2 = new lfp((kbr)this.anzq, "holdings change mayor", new SFPoint(14, n2), new SFSize(n - 28, 28), SFControlButton$Mode.Click, this.anzq.awyx, nfb.cgsb.fjh());
        this.cfxx.aal(lfp2);
        lfp2.pti().aaa(true, new kme(this, (SFGUID)object));
        n2 += 42;
        n2 = this.aac(n2, n, nfb.cgrx);
        n2 = this.aaa(n2, n, "", this.ejt(qms2.cgaf));
        boolean bl = this.azbz.obg().contains((Object)SFClanRole.DIRECTOR);
        SFGUID sFGUID = qms2.awgi;
        lfp lfp3 = new lfp((kbr)this.anzq, "holdings manage binds", new SFPoint(14, n2), new SFSize(n - 28, 28), SFControlButton$Mode.Click, this.anzq.awyx, bl ? nfb.cgse.fjh() : nfb.cgsf.fjh());
        this.cfxx.aal(lfp3);
        lfp3.pti().aaa(true, new kmf(this, sFGUID));
        n2 += 42;
        n2 = this.aaa(n2, n, qms2);
    }

    private String ejt(int n) {
        return (n == 1 ? nfb.cgsd : nfb.cgsc).aad(new nls(n)).fjh();
    }

    private String aaa(qms qms2) {
        if (qms2.cgah) {
            return "-";
        }
        if (qms2.cgai <= 0.0) {
            return "-";
        }
        long l = (long)qms2.cgai / 1000L - System.currentTimeMillis() / 1000L;
        if (l <= 0L) {
            return nfb.bsbp.fjh();
        }
        int n = (int)(l / 604800L);
        int n2 = (int)((l %= 604800L) / 86400L);
        int n3 = (int)((l %= 86400L) / 3600L);
        int n4 = (int)((l %= 3600L) / 60L);
        if (n > 0) {
            return nfb.bsrt.aad(new nls(n)).fjh() + " " + nfb.bsrs.aad(new nls(n2)).fjh();
        }
        if (n2 > 0) {
            return nfb.bsrs.aad(new nls(n2)).fjh() + " " + nfb.bsrr.aad(new nls(n3)).fjh();
        }
        if (n3 > 0) {
            return nfb.bsrr.aad(new nls(n3)).fjh() + " " + nfb.bsrq.aad(new nls(n4)).fjh();
        }
        return nfb.bsrq.aad(new nls(n4)).fjh();
    }

    private int aaa(int n, int n2, qms qms2) {
        Object object;
        Object object2;
        n = this.aac(n, n2, nfb.cgry);
        boolean bl = this.azbz.obg().contains((Object)SFClanRole.DIPLOMAT);
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 20), this.cfzo, nfb.cgsg.fjh());
        this.cfxx.aal(sFComponentText);
        n += 22;
        if (bl) {
            this.cfzf = new lfi(this.anzq, "holdings bank policy", new SFPoint(14, n), new SFSize(n2 - 28, 22), jze.awkw);
            this.cfzf.cdr(nfb.bsek.fjh());
            this.cfzf.cdr(nfb.bsel.fjh());
            this.cfzf.cdr(nfb.bsem.fjh());
            this.cfzf.cdr(nfb.bsen.fjh());
            this.cfxx.aal(this.cfzf);
            this.cfzf.dga(qms2.cgaj);
            this.cfzf.pvq().aaa(true, this.cfzx);
            n += this.cfzf.ovu() + 10;
        } else {
            object2 = SFClanBankAccessPolicy.isSafeOrdinal(qms2.cgaj) ? SFClanBankAccessPolicy.getValueByOrdinal(qms2.cgaj).toString() : "";
            object = new SFComponentText(this.anzq, "text", new SFPoint(14, n), new SFSize(n2 - 28, 20), this.anzq.awvu, (String)object2);
            this.cfxx.aal((SFComponent)object);
            n += 26;
        }
        object2 = new SFComponentText(this.anzq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 20), this.cfzo, nfb.cgsh.fjh());
        this.cfxx.aal((SFComponent)object2);
        n += 22;
        if (bl) {
            this.cfzg = new lfi(this.anzq, "holdings guard policy", new SFPoint(14, n), new SFSize(n2 - 28, 22), jze.awkw);
            this.cfzg.cdr(nfb.bsep.fjh());
            this.cfzg.cdr(nfb.bseq.fjh());
            this.cfzg.cdr(nfb.bser.fjh());
            this.cfxx.aal(this.cfzg);
            this.cfzg.dga(qms2.cgak);
            this.cfzg.pvq().aaa(true, this.cfzx);
            this.cfzi = qms2.awgi;
            this.cfzj = qms2.cgaj;
            this.cfzk = qms2.cgak;
            this.cfzh = new lfp((kbr)this.anzq, "holdings save policies", new SFPoint(14, n += this.cfzg.ovu() + 14), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.anzq.awyx, nfb.cgsi.fjh());
            this.cfxx.aal(this.cfzh);
            this.cfzh.bga(true);
            this.cfzh.pti().aaa(true, this.cfzy);
            n += 34;
        } else {
            object = SFGuardTowerKOSPolicy.isSafeOrdinal(qms2.cgak) ? SFGuardTowerKOSPolicy.getValueByOrdinal(qms2.cgak).toString() : "";
            SFComponentText sFComponentText2 = new SFComponentText(this.anzq, "text", new SFPoint(14, n), new SFSize(n2 - 28, 20), this.anzq.awvu, (String)object);
            this.cfxx.aal(sFComponentText2);
            n += 26;
        }
        return n;
    }

    public void vcp() {
        if (this.cfzh == null || this.cfzf == null || this.cfzg == null) {
            return;
        }
        int[] nArray = this.cfzf.pvr();
        int[] nArray2 = this.cfzg.pvr();
        boolean bl = nArray.length == 1 && nArray2.length == 1 && (nArray[0] != this.cfzj || nArray2[0] != this.cfzk);
        this.cfzh.bga(!bl);
    }

    public void vcq() {
        if (this.cfzi == null || this.cfzf == null || this.cfzg == null) {
            return;
        }
        int[] nArray = this.cfzf.pvr();
        int[] nArray2 = this.cfzg.pvr();
        if (nArray.length != 1 || nArray2.length != 1) {
            return;
        }
        this.azbz.aam(this.cfzi, nArray[0], nArray2[0]);
    }

    public void vcr() {
        SFGUID sFGUID = this.azbz.vbr();
        if (sFGUID == null) {
            return;
        }
        int n = this.azbz.vbu();
        qms qms2 = this.bqc(sFGUID);
        if (qms2 != null) {
            qms2.cgaj = this.azbz.vbs();
            qms2.cgak = this.azbz.vbt();
        }
        if (sFGUID.equals(this.cfze)) {
            this.vcl();
        }
        if (n != SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()) {
            this.anzq.mfz().aaa(new nlg[]{nfb.cgsk}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        } else {
            this.anzq.mfz().aaa(new nlg[]{nfb.cgsj.aad(qms2 != null ? new nly(qms2.amo) : new nly(""))}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
    }

    private int aac(int n, int n2, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 20), this.cfzn, nlg2.fjh());
        this.cfxx.aal(sFComponentText);
        kvo kvo2 = new kvo((kbr)this.anzq, "background sprite", new SFPoint(10, n + 20), new SFSize(n2 - 20, 1), this.anzq.annr.awhl);
        this.cfxx.aal(kvo2);
        kvo2.abw(sjj.cwbu);
        return n + 26;
    }

    private int aaa(int n, int n2, String string, String string2) {
        if (string2 == null || string2.isEmpty()) {
            return n;
        }
        if (string != null && !string.isEmpty()) {
            SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(10, n), new SFSize(100, 20), this.cfzo, string);
            this.cfxx.aal(sFComponentText);
            SFComponentText sFComponentText2 = new SFComponentText(this.anzq, "text", new SFPoint(110, n), new SFSize(Math.max(20, n2 - 20 - 100), 20), this.anzq.awvu, string2);
            this.cfxx.aal(sFComponentText2);
        } else {
            SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 20), this.anzq.awvu, string2);
            this.cfxx.aal(sFComponentText);
        }
        return n + 22;
    }

    public void bqe(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        qms qms2 = this.bqc(sFGUID);
        boolean bl = this.azbx.mfm();
        this.azbx.abm(sFGUID, qms2 != null ? qms2.amo : null);
        if (bl) {
            return;
        }
        this.aab(this.azbx.mfl());
    }

    public void bqf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        qms qms2 = this.bqc(sFGUID);
        boolean bl = this.azby.mfm();
        this.azby.aaa(sFGUID, qms2 != null ? qms2.amo : null, qms2 != null ? qms2.cftb : 0);
        if (bl) {
            return;
        }
        this.aab(this.azby.mfl());
    }

    private void aab(hus hus2) {
        boolean bl;
        SFPoint sFPoint = this.anzq.anrq.mfl().ovm().newAdded(this.anzq.anrq.mfl().ovt(), 0);
        hus2.abk(sFPoint);
        SFSize sFSize = this.axfv.axln.ovl();
        boolean bl2 = bl = sFPoint.X + hus2.ovt() > sFSize.W;
        if (bl) {
            hus2.ddu(sFSize.W - hus2.ovt());
        }
    }
}

