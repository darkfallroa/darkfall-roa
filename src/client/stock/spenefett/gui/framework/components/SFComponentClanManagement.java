// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentClanManagement
extends kgd {
    private static final int cgaz = 41;
    private static final float cgba = 0.72f;
    private static final int cgbb = 8;
    private static final int cgbc = 240;
    private static final int cgbd = 30;
    public final SFGuiDarkfall anzq;
    private final SFManagerForCharacter azek;
    private final EnumSet fyj;
    private final boolean cgbe;
    private final List cgbf = new ArrayList();
    public final kwy cgbg = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public final kwy azen = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cgbh = new kwz(new kbp("Arial", 11, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cgbi = new kwz(new kbp("Arial", 9, 800, false), sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cgbj = new kwz(new kbp("Arial", 10, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cgbk = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
    public final kwy cgbl = new kxa(new kbp("Arial", 9, 800, false), sjj.cwch, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public final kwy cgbm = new kxa(new kbp("Arial", 9, 800, false), sjj.cwcj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private kkc azas;
    private SFComponentText cfsz;
    private int cfxr = 400;
    private qmw cgbn;
    private lev cfxt;
    private laz cfxu;
    private SFComponentText azaz;
    private kay cfxv;
    private SFComponentText cfxw;
    private kay cfxx;
    private final List cgbo = new ArrayList();
    private List cgbp = new ArrayList();
    private SFGUID cfze;
    private nkj cgbq;
    private final ndk cgbr = new kmq(this);
    private final ndk azfk = new kms(this);
    private final ndk azel = new kmt(this);

    public SFComponentClanManagement(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.azek = sFGuiDarkfall.mfz().aofz;
        this.fyj = this.azek.obg();
        this.cgbe = this.fyj.contains((Object)SFClanRole.PERSONNEL_MANAGER);
        this.aay(sFSize);
        this.aaz(sFSize);
        this.aba(sFSize);
        this.abb(sFSize);
    }

    private void aay(SFSize sFSize) {
        this.azas = new kkc(this.anzq, "applications bar", SFPoint.ZERO, new SFSize(sFSize.W, 41), nfb.cgqj);
        this.aal(this.azas);
        this.cfsz = new SFComponentText(this.anzq, "text", new SFPoint(sFSize.W - 220, 10), new SFSize(220, 24), this.cgbg, "");
        this.azas.aal(this.cfsz);
    }

    private void aaz(SFSize sFSize) {
        this.cgbn = new qmw(this, this.anzq, "applicants header", new SFPoint(0, 41), new SFSize(sFSize.W, 28));
        this.aal(this.cgbn);
        this.cfxt = new lev(this.anzq, "applicants viewport", new SFPoint(0, 69), new SFSize(sFSize.W, sFSize.H - 41 - 28), this.anzq.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cfxt);
        this.cfxu = new laz(this.anzq, "applicants workspace", new SFPoint(1, 1), new SFSize(0, 0), this.anzq.axac);
        this.cfxt.pvk().ouf().aaa(this.cfxu);
        this.azaz = new SFComponentText(this.anzq, "text", new SFPoint(0, 81), new SFSize(sFSize.W, 30), this.anzq.awwd, nfb.cgqd.fjh());
        this.aal(this.azaz);
        this.azaz.bew(true);
    }

    private void aba(SFSize sFSize) {
        this.cfxv = new kay(this.anzq, "applicant detail panel", new SFPoint(0, 0), new SFSize(1, 1));
        this.aal(this.cfxv);
        kvo kvo2 = new kvo((kbr)this.anzq, "background sprite", SFPoint.ZERO, new SFSize(1, 1), this.anzq.annr.awhl);
        this.cfxv.aal(kvo2);
        kvo2.abw(new SFColorRGBA(new Color(0, 0, 0, 90)));
        this.cfxw = new SFComponentText(this.anzq, "text", new SFPoint(10, 20), new SFSize(1, 60), this.cgbk, nfb.cgqe.fjh());
        this.cfxv.aal(this.cfxw);
        this.cfxx = new kay(this.anzq, "applicant detail content", new SFPoint(0, 0), new SFSize(1, 1));
        this.cfxv.aal(this.cfxx);
        this.cfxx.bew(true);
    }

    private void abb(SFSize sFSize) {
        int n = (int)((float)sFSize.W * 0.72f);
        int n2 = Math.max(240, sFSize.W - n - 8);
        this.cfxr = n = sFSize.W - n2 - 8;
        if (this.azas != null) {
            this.azas.ddw(sFSize.W);
        }
        if (this.cfsz != null) {
            this.cfsz.ddu(sFSize.W - 220);
        }
        if (this.cgbn != null) {
            this.cgbn.ejs(n);
        }
        if (this.cfxt != null) {
            this.cfxt.aak(new SFSize(n, sFSize.H - 41 - 28));
        }
        if (this.azaz != null) {
            this.azaz.ddw(n);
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
        this.mxp();
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.anzq.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.anzq.anoz.aorp.axdw.axud.piq());
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H - 34 - 48);
        this.abb(sFSize2);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bfw(true);
        this.pjf();
    }

    @Override
    public void cne() {
        this.bfw(false);
        super.cne();
    }

    private void bfw(boolean bl) {
        this.anzq.axkj.rym().aaa(bl, this.azel);
        if (SFClanAccessLevelType.getValueByOrdinal(this.azek.obd()).canSeeRecruits()) {
            this.azek.oee().aaa(bl, this.cgbr);
        }
        this.azas.pen().aaa(bl, this.azfk);
    }

    public void bgf() {
        if (this.cgbq != null && this.cgbq.aip(this.anzq.axkj.ryj())) {
            this.cgbq = null;
            this.pjf();
        }
    }

    public void vcn() {
        if (this.cgbq == null) {
            this.cgbq = new nkj(this.anzq.axkj.ryj(), 0.5);
        } else {
            this.cgbq.aiq(this.anzq.axkj.ryj());
        }
    }

    public void vck() {
        this.pjf();
    }

    private void pjf() {
        this.azek.bce(this.azas.getText());
    }

    public void vcu() {
        this.cgbp = new ArrayList(this.azek.oaj());
        Collections.sort(this.cgbp);
        this.mxp();
    }

    private void mxp() {
        this.cfsz.bdx(this.cgbp.size() + " " + nfb.brzx.fjh());
        for (qmv qmv2 : this.cgbo) {
            qmv2.bew(true);
        }
        boolean bl = false;
        int n = 0;
        for (int i = 0; i < this.cgbp.size(); ++i) {
            qmv qmv3;
            jjm jjm2 = (jjm)this.cgbp.get(i);
            if (this.cgbo.size() > i) {
                qmv3 = (qmv)this.cgbo.get(i);
            } else {
                qmv3 = new qmv(this, this.anzq, "applicant row " + i, new SFPoint(0, 0), new SFSize(this.cfxr, 30));
                this.cfxu.aal(qmv3);
                this.cgbo.add(qmv3);
            }
            qmv3.ejs(this.cfxr);
            qmv3.ddv(n);
            qmv3.aaa(jjm2);
            qmv3.bew(false);
            n += 30;
            if (this.cfze == null || !this.cfze.equals(jjm2.kul())) continue;
            bl = true;
        }
        this.cfxu.ddx(n + 20);
        this.cfxu.ddw(this.cfxr);
        this.azaz.bew(!this.cgbp.isEmpty());
        if (this.cfze != null && !bl) {
            this.cfze = null;
        }
        this.vcv();
        this.vcl();
    }

    private void vcv() {
        for (qmv qmv2 : this.cgbo) {
            qmv2.aap(qmv2.cgav != null && qmv2.cgav.equals(this.cfze));
        }
    }

    public void bqd(SFGUID sFGUID) {
        this.cfze = sFGUID;
        this.vcv();
        this.vcl();
    }

    private jjm bqg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (jjm jjm2 : this.cgbp) {
            if (!sFGUID.equals(jjm2.kul())) continue;
            return jjm2;
        }
        return null;
    }

    public Integer bqh(SFGUID sFGUID) {
        for (kni kni2 : this.cgbf) {
            if (!kni2.afsw.equals(sFGUID)) continue;
            return kni2.azhe;
        }
        return null;
    }

    private void vcl() {
        Object object;
        Object object2;
        jjm jjm2 = this.bqg(this.cfze);
        for (SFComponent sFComponent : new ArrayList(this.cfxx.oxp())) {
            sFComponent.ous();
        }
        if (jjm2 == null) {
            this.cfxw.bdx(this.cgbp.isEmpty() ? nfb.cgqm.fjh() : nfb.cgql.fjh());
            this.cfxw.bew(false);
            this.cfxx.bew(true);
            return;
        }
        this.cfxw.bew(true);
        this.cfxx.bew(false);
        int n = this.cfxx.ovt();
        int n2 = 10;
        if (jjm2.getRace() >= 1 && jjm2.getGender() >= 1) {
            object2 = new kvo((kbr)this.anzq, "race icon", new SFPoint(10, n2), null, new nkh((jjm2.getRace() - 1) * 32, (jjm2.getGender() - 1) * 32, 32, 32, "gui/clan_window/race_icons.dds"));
            this.cfxx.aal((SFComponent)object2);
            object = new SFComponentText(this.anzq, "text", new SFPoint(48, n2 + 2), new SFSize(n - 58, 26), this.cgbh, jjm2.euy());
            this.cfxx.aal((SFComponent)object);
            n2 += 38;
        } else {
            object2 = new SFComponentText(this.anzq, "text", new SFPoint(10, n2), new SFSize(n - 20, 26), this.cgbh, jjm2.euy());
            this.cfxx.aal((SFComponent)object2);
            n2 += 32;
        }
        n2 = this.aac(n2, n, nfb.cgou);
        n2 = this.aaa(n2, n, nfb.cgox.fjh(), SFDarkfallConstants.aal(jjm2.getRace()));
        object2 = SFDarkfallConstants.aav(jjm2.getGender()) != null ? SFDarkfallConstants.aav(jjm2.getGender()).fjh() : "";
        n2 = this.aaa(n2, n, nfb.cgoy.fjh(), (String)object2);
        n2 = this.aaa(n2, n, nfb.cgoz.fjh(), String.valueOf(jjm2.aqf()));
        n2 += 8;
        n2 = this.aac(n2, n, nfb.cgqi);
        n2 = this.aaa(n2, n, nfb.cgqf.fjh(), SFComponentClanManagement.acx(jjm2.vbk()));
        object = jjm2.vbl() == null || jjm2.vbl().isEmpty() ? nfb.cgqh.fjh() : jjm2.vbl();
        n2 = this.aaa(n2, n, nfb.cgqg.fjh(), (String)object);
        n2 += 14;
        if (this.cgbe) {
            SFComponent sFComponent;
            Object object3;
            Object object4;
            n2 = this.aac(n2, n, nfb.cgqq);
            Integer n3 = this.bqh(this.cfze);
            if (n3 != null) {
                boolean bl = n3.intValue() == SFClanMemberOperations.MemberJoin.ordinal();
                object4 = bl ? this.cgbl : this.cgbm;
                object3 = bl ? nfb.bsah : nfb.bsai;
                sFComponent = new SFComponentText(this.anzq, "text", new SFPoint(10, n2), new SFSize(n - 20, 20), (kwy)object4, nfb.cgqv.aad(new nly(((nlg)object3).fjh())).fjh());
                this.cfxx.aal(sFComponent);
                n2 += 26;
            }
            SFGUID sFGUID = jjm2.kul();
            object4 = new lfp((kbr)this.anzq, "applicant accept", new SFPoint(14, n2), new SFSize(n - 28, 28), SFControlButton$Mode.Click, this.anzq.awyx, nfb.bsah.fjh());
            this.cfxx.aal((SFComponent)object4);
            ((SFControlButton)object4).pti().aaa(true, new kmu(this, sFGUID));
            object3 = new lfp((kbr)this.anzq, "applicant reject", new SFPoint(14, n2 += 34), new SFSize(n - 28, 28), SFControlButton$Mode.Click, this.anzq.awyx, nfb.bsai.fjh());
            this.cfxx.aal((SFComponent)object3);
            ((SFControlButton)object3).pti().aaa(true, new kmv(this, sFGUID));
            sFComponent = new lfp((kbr)this.anzq, "applications apply decision", new SFPoint(14, n2 += 40), new SFSize(n - 28, 30), SFControlButton$Mode.Click, this.anzq.awyx, nfb.cgqr.fjh());
            this.cfxx.aal(sFComponent);
            ((koc)sFComponent).bga(this.cgbf.isEmpty());
            ((SFControlButton)sFComponent).pti().aaa(true, new kmw(this));
        }
    }

    private static String acx(long l) {
        if (l <= 0L) {
            return "";
        }
        long l2 = l / 86400L;
        long l3 = l % 86400L / 3600L;
        long l4 = l % 3600L / 60L;
        return l2 + "d " + l3 + "h " + l4 + "m";
    }

    private int aac(int n, int n2, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 20), this.cgbj, nlg2.fjh());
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
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(10, n), new SFSize(100, 20), this.cgbi, string);
        this.cfxx.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.anzq, "text", new SFPoint(110, n), new SFSize(Math.max(20, n2 - 120), 20), this.anzq.awvu, string2);
        this.cfxx.aal(sFComponentText2);
        return n + 22;
    }

    public void aaa(SFGUID sFGUID, SFClanMemberOperations sFClanMemberOperations) {
        for (kni kni2 : this.cgbf) {
            if (!kni2.afsw.equals(sFGUID)) continue;
            kni2.azhe = sFClanMemberOperations.ordinal();
            this.vcl();
            return;
        }
        kni kni3 = new kni(this);
        kni3.afsw = sFGUID;
        kni3.azhe = sFClanMemberOperations.ordinal();
        this.cgbf.add(kni3);
        this.vcl();
    }

    public void vcw() {
        if (!this.cgbe || this.cgbf.isEmpty()) {
            return;
        }
        this.azek.aee(this.cgbf);
        this.cgbf.clear();
        this.vcl();
    }
}

