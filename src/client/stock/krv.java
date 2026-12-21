// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFTutorialTopics;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.colors.SFColorFactory;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class krv
extends kay
implements jpa {
    final SFGuiDarkfall azvv;
    private final htr azvw;
    private final kvt azvx;
    private lev azvy;
    private laz azvz;
    private lev azwa;
    private laz azwb;
    private krm azwc;
    private kay azwd;
    private kay azwe;
    private SFComponentText azwf;
    private kay azwg;
    private kay azwh;
    private ktq azwi;
    private ktq azwj;
    private kwa azwk;
    private kwa azwl;
    private kwa azwm;
    private kwa azwn;
    private kwa azwo;
    private kvo azwp;
    private kyo azwq;
    jos azuh;
    ktk azwr;
    kta azws;
    ksx azwt;
    private ktp azwu;
    private SFComponentText azwv;
    private SFComponentText azww;
    private SFComponentText azwx;
    private SFComponentText azwy;
    private SFComponentText azwz;
    private final List azxa = new ArrayList();
    private final List azxb = new ArrayList();
    private final Set azxc = new HashSet();
    private int azxd = 0;
    private static final int azxe = 28;
    private static final int azxf = 130;
    private static final int azxg = 28;
    private static final int azxh = 24;
    private static final int azxi = 4;
    private static final int azxj = 4;
    private static final int azxk = 24;
    private static final int azxl = 20;
    private static final int azxm = 40;
    private static final int azxn = 30;
    private static final int azxo = 20;
    float azxp = 0.22f;
    float azxq = 0.48f;
    private static final int azxr = 120;
    private static final int azxs = 55;
    private static final int azxt = 68;
    private static final int azxu = 6;
    private static final int azxv = 150;
    private static final int azxw = 22;
    private static final int azxx = 36;
    private static final int azxy = 260;
    private static final int azxz = 62;
    private static final int azya = 480;
    private static final int azyb = 500;
    private static final int azyc = 500;
    private static final int azyd = 240;
    private static final int azye = 170;
    static final SFColorRGBA cerf = new SFColorRGBA(48, 48, 60, 255);
    static final SFColorRGBA cerg = new SFColorRGBA(38, 38, 44, 255);
    static final SFColorRGBA cerh = new SFColorRGBA(255, 184, 0, 255);
    private static final int[] azyf = new int[]{SFResourceConstants.ugv, SFResourceConstants.ugi, SFResourceConstants.ugd, SFResourceConstants.ugg, SFResourceConstants.ugf, SFResourceConstants.ugh, SFResourceConstants.ugm, SFResourceConstants.ugt, SFResourceConstants.ugu, SFResourceConstants.uge, SFResourceConstants.ugn, SFResourceConstants.ujb, SFResourceConstants.uka, SFResourceConstants.ulo, SFResourceConstants.urq, SFResourceConstants.urr};
    private static final int[] azyg = new int[]{SFResourceConstants.ugd, SFResourceConstants.uge, SFResourceConstants.ugf, SFResourceConstants.ugg, SFResourceConstants.ugh, SFResourceConstants.ugi, SFResourceConstants.ugm, SFResourceConstants.ugn, SFResourceConstants.ugt, SFResourceConstants.ugu, SFResourceConstants.ugv, SFResourceConstants.ugw};

    public krv(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, htr htr2, kvt kvt2) {
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.azvv = sFGuiDarkfall;
        this.azvw = htr2;
        this.azvx = kvt2;
        this.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aan(sFSize);
    }

    private int pme() {
        return (int)((float)this.ovt() * this.azxp);
    }

    private int pmf() {
        return (int)((float)this.ovt() * this.azxq);
    }

    private int pmg() {
        return this.ovt() - this.pme() - this.pmf();
    }

    private int pmh() {
        return this.pme();
    }

    private int pmi() {
        return this.pme() + this.pmf();
    }

    private int pmj() {
        return 50;
    }

    private int pmk() {
        return this.ovu() - 30 - 20 - 40;
    }

    private int dgt(int n) {
        int n2 = n - 22 - 4;
        return Math.min(195, n2 - 55 - 68 - 50 - 10);
    }

    private int dgu(int n) {
        int n2 = n - 22 - 4;
        return (n2 - this.dgt(n) - 55 - 68 - 14) / 2;
    }

    private void aan(SFSize sFSize) {
        int n = (int)((float)sFSize.W * this.azxp);
        int n2 = (int)((float)sFSize.W * this.azxq);
        int n3 = n;
        int n4 = sFSize.H;
        this.azwd = new kay(this.azvv, null, SFPoint.ZERO, new SFSize(n, 30));
        this.azwd.aaa(this.azvv.awyn);
        this.azwd.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aal(this.azwd);
        SFComponentText sFComponentText = new SFComponentText(this.azvv, null, new SFPoint(10, 3), new SFSize(n - 20, 24), this.azvv.awvu, nfb.bsme.fjh());
        this.azwd.aal(sFComponentText);
        int n5 = n4 - 30;
        this.azwa = new lev((kbr)this.azvv, null, new SFPoint(0, 30), new SFSize(n, n5), this.azvv.axad);
        this.aal(this.azwa);
        this.azwb = new laz(this.azvv, null, SFPoint.ZERO, new SFSize(n - 24, n5 - 8), this.azvv.axac);
        this.azwa.pvk().ouf().aaa(this.azwb);
        this.azwe = new kay(this.azvv, null, new SFPoint(n3, 0), new SFSize(n2, 30));
        this.azwe.aaa(this.azvv.awyn);
        this.azwe.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aal(this.azwe);
        int n6 = 250;
        this.azwf = new SFComponentText(this.azvv, null, new SFPoint(10, 3), new SFSize(Math.max(20, n2 - n6 - 20), 24), this.azvv.awvu, nfb.bsmf.fjh());
        this.azwe.aal(this.azwf);
        int n7 = n2 - 5;
        this.azwo = new kwa(this.azvv, null, 0, new SFPoint(n7 - 120, 1), new SFSize(120, 28), this.azvv.awvu, nfb.bsmh.fjh());
        this.azwe.aal(this.azwo);
        this.azwn = new kwa(this.azvv, null, 0, new SFPoint(n7 - 240 - 5, 1), new SFSize(120, 28), this.azvv.awvu, nfb.bsmj.fjh());
        this.azwe.aal(this.azwn);
        this.azwg = new kay(this.azvv, null, new SFPoint(n3, 30), new SFSize(n2, 20));
        this.azwg.aaa(this.azvv.awyn);
        this.azwg.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aal(this.azwg);
        this.dgv(n2);
        int n8 = this.pmj();
        int n9 = this.pmk();
        this.azvy = new lev((kbr)this.azvv, null, new SFPoint(n3, n8), new SFSize(n2, n9), this.azvv.axad);
        this.aal(this.azvy);
        this.azvz = new laz(this.azvv, null, SFPoint.ZERO, new SFSize(n2 - 24, n9 - 8), this.azvv.axac);
        this.azvy.pvk().ouf().aaa(this.azvz);
        this.azwh = new kay(this.azvv, null, new SFPoint(n3, n4 - 40), new SFSize(n2, 40));
        this.azwh.aaa(this.azvv.awyn);
        this.azwh.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aal(this.azwh);
        kay kay2 = this.azwh;
        int n10 = 5;
        this.azwk = new kwa(this.azvv, null, 0, new SFPoint(n10, 6), new SFSize(130, 28), this.azvv.awvu, nfb.bsmk.fjh());
        kay2.aal(this.azwk);
        this.azwl = new kwa(this.azvv, null, 0, new SFPoint(n10 += 135, 6), new SFSize(130, 28), this.azvv.awvu, nfb.bsml.fjh());
        kay2.aal(this.azwl);
        this.azwm = new kwa(this.azvv, null, 0, new SFPoint(n10 += 135, 6), new SFSize(130, 28), this.azvv.awvu, nfb.bsmm.fjh());
        kay2.aal(this.azwm);
        int n11 = n - 3;
        int n12 = n + n2 - 3;
        this.azwi = new ktq(this, this.azvv, 0, new SFPoint(n11, 0), new SFSize(6, n4));
        this.aal(this.azwi);
        this.azwj = new ktq(this, this.azvv, 1, new SFPoint(n12, 0), new SFSize(6, n4));
        this.aal(this.azwj);
    }

    private void dgv(int n) {
        int n2 = n - 20;
        int n3 = this.dgt(n2);
        int n4 = this.dgu(n2);
        int n5 = 16;
        int n6 = 4;
        int n7 = n6 + n3;
        int n8 = n7 + 55 + 6;
        int n9 = n8 + n4 + 4;
        int n10 = n9 + n4 + 4;
        if (this.azwv == null) {
            this.azwv = new SFComponentText(this.azvv, null, new SFPoint(n6, 2), new SFSize(n3, n5), this.azvv.awvu, nfb.bsmn.fjh());
            this.azwg.aal(this.azwv);
            this.azww = new SFComponentText(this.azvv, null, new SFPoint(n7, 2), new SFSize(55, n5), this.azvv.awvu, nfb.bsmo.fjh());
            this.azwg.aal(this.azww);
            this.azwx = new SFComponentText(this.azvv, null, new SFPoint(n8, 2), new SFSize(n4, n5), this.azvv.awvu, nfb.bsmp.fjh());
            this.azwg.aal(this.azwx);
            this.azwy = new SFComponentText(this.azvv, null, new SFPoint(n9, 2), new SFSize(n4, n5), this.azvv.awvu, nfb.bsmq.fjh());
            this.azwg.aal(this.azwy);
            this.azwz = new SFComponentText(this.azvv, null, new SFPoint(n10, 2), new SFSize(68, n5), this.azvv.awvu, nfb.bsmr.fjh());
            this.azwg.aal(this.azwz);
        } else {
            this.azwv.abk(new SFPoint(n6, 2));
            this.azwv.ahm(n3, n5);
            this.azww.abk(new SFPoint(n7, 2));
            this.azwx.abk(new SFPoint(n8, 2));
            this.azwx.ahm(n4, n5);
            this.azwy.abk(new SFPoint(n9, 2));
            this.azwy.ahm(n4, n5);
            this.azwz.abk(new SFPoint(n10, 2));
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.azwa == null) {
            return;
        }
        int n = this.pme();
        int n2 = this.pmf();
        int n3 = this.pmg();
        int n4 = this.pmh();
        int n5 = this.pmi();
        int n6 = this.ovu();
        this.azwd.ahm(n, 30);
        int n7 = n6 - 30;
        this.azwa.abk(new SFPoint(0, 30));
        this.azwa.ahm(n, n7);
        this.azwb.ahm(n - 24, n7 - 8);
        this.azwe.abk(new SFPoint(n4, 0));
        this.azwe.ahm(n2, 30);
        this.dgw(n2);
        this.azwg.abk(new SFPoint(n4, 30));
        this.azwg.ahm(n2, 20);
        this.dgv(n2);
        int n8 = this.pmj();
        int n9 = this.pmk();
        this.azvy.abk(new SFPoint(n4, n8));
        this.azvy.ahm(n2, n9);
        this.azvz.ahm(n2 - 24, n9 - 8);
        this.azwh.abk(new SFPoint(n4, n6 - 40));
        this.azwh.ahm(n2, 40);
        if (this.azwc != null) {
            this.azwc.abk(new SFPoint(n5, 0));
            this.azwc.ahm(n3, n6);
        }
        if (this.azwi != null) {
            this.azwi.abk(new SFPoint(n - 3, 0));
            this.azwi.ahm(6, n6);
            this.azwi.ovx();
        }
        if (this.azwj != null) {
            this.azwj.abk(new SFPoint(n + n2 - 3, 0));
            this.azwj.ahm(6, n6);
            this.azwj.ovx();
        }
        this.pmn();
        this.pmm();
        if (this.azwp != null) {
            this.azwp.ahm(this.ovt(), this.ovu());
            this.pml();
        }
    }

    private void dgw(int n) {
        int n2 = 250;
        if (this.azwf != null) {
            this.azwf.ahm(Math.max(20, n - n2 - 20), 24);
        }
        int n3 = n - 5;
        if (this.azwo != null) {
            this.azwo.abk(new SFPoint(n3 - 120, 1));
        }
        if (this.azwn != null) {
            this.azwn.abk(new SFPoint(n3 - 240 - 5, 1));
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.azuh = this.azvv.mfz().aohg;
        if (this.azuh != null) {
            this.azuh.aaa(this);
            int n = this.pmi();
            int n2 = this.pmg();
            int n3 = this.ovu();
            this.azwc = new krm(this.azvv, new SFPoint(n, 0), new SFSize(n2, n3), this.azuh);
            this.aal(this.azwc);
            kyp kyp2 = new kyp(this.azvv.awtk.awiu, SFColorFactory$Color.ALERT.getColor(), jze.awkw.newShiftedBy(this.azvv.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.azvv.awtk.awni);
            this.azwp = new kvo((kbr)this.azvv, null, SFPoint.ZERO, this.ovl(), this.azvv.annr.awhl);
            this.azwp.abw(SFColorFactory.aab(0.2f, 0.2f, 0.2f, 0.8f));
            this.aal(this.azwp);
            this.azwq = new kyo(this.azvv, null, SFPoint.ZERO, new SFSize(420, 100), kyp2, nfb.bsms.fjh());
            this.azwq.aaa(new SFColorRGBA(25, 25, 25, 255), this.azvv.annr.awhl);
            this.aal(this.azwq);
            this.pmn();
            this.pmm();
            this.pml();
        }
        this.azwk.ppt().aaa(true, new krw(this));
        this.azwl.ppt().aaa(true, new ksh(this));
        this.azwm.ppt().aaa(true, new ksq(this));
        this.azwn.ppt().aaa(true, new ksr(this));
        this.azwo.ppt().aaa(true, new kss(this));
        this.azvv.aaa(SFTutorialTopics.LOADOUT);
    }

    private void pml() {
        if (this.azwp == null || this.azwq == null || this.azuh == null) {
            return;
        }
        boolean bl = this.azuh.okr();
        this.azwp.bew(!bl);
        this.azwq.bew(!bl);
        if (bl) {
            this.azwp.ovx();
            this.azwq.ovx();
            SFPoint sFPoint = this.getClientRect().getPointToCenter(this.azwq.ovl());
            this.azwq.abk(sFPoint);
        }
    }

    @Override
    public void lzj() {
        boolean bl;
        super.lzj();
        if (this.azuh == null) {
            return;
        }
        if (this.azuh.okr()) {
            return;
        }
        SFPoint sFPoint = this.ovk();
        int n = this.pme();
        int n2 = this.pmh();
        int n3 = this.pmf();
        int n4 = 30;
        int n5 = 50;
        int n6 = this.ovu() - 40;
        int n7 = sFPoint.X;
        int n8 = sFPoint.Y;
        boolean bl2 = sFPoint.X >= 0 && sFPoint.X < n;
        boolean bl3 = bl = sFPoint.X >= n2 && sFPoint.X < n2 + n3;
        if (!bl2 && !bl) {
            return;
        }
        if (bl2 && sFPoint.Y >= n4) {
            String string = this.dgx(sFPoint.Y - n4);
            ljb ljb2 = new ljb(this.azvv);
            if (this.azuh.oks()) {
                ljb2.aaa(nfb.bsmt.fjh(), new kst(this, n7, n8));
            } else {
                int n9 = this.azuh.okq();
                String string2 = n9 == 1 ? nfb.bsmu.fjh() : nfb.bsmv.aad(new nls(n9), new nls(n9)).fjh();
                ljb2.aaa(string2, new ksu(this));
            }
            if (string != null) {
                ljb2.aaa(nfb.bsmw.aad(new nly(string)).fjh(), new ksv(this, string));
                ljb2.aaa(nfb.bsmx.aad(new nly(string)).fjh(), new ksw(this, string, n7, n8));
                if (this.azuh.oks()) {
                    ljb2.aaa(nfb.cesg.aad(new nly(string)).fjh(), new krx(this, string));
                }
                ljb2.aaa(nfb.bsmy.aad(new nly(string)).fjh(), new kry(this, string));
            }
            ljb2.pzv();
        } else if (bl && sFPoint.Y >= n5 && sFPoint.Y < n6) {
            int n10 = sFPoint.Y - n5;
            int n11 = -this.azvz.ovm().Y;
            int n12 = n10 + n11;
            int n13 = this.dhb(n12);
            List list = this.azuh.okt().fst();
            if (n13 < 0 || n13 >= list.size()) {
                return;
            }
            cet cet2 = (cet)list.get(n13);
            ljb ljb3 = new ljb(this.azvv);
            if (SFResourceConstants.brh(cet2.getResourceType())) {
                ljb3.aaa(nfb.bsmz.fjh(), new krz(this, n13, cet2));
                if (krv.dhc(cet2.getResourceType())) {
                    ljb3.aaa(nfb.bsna.fjh(), new ksa(this, n13, cet2));
                }
            }
            if (this.dgy(cet2.getResourceType())) {
                ljb3.aaa(nfb.bsnb.fjh(), new ksb(this, n13, cet2));
            }
            if (this.dgz(cet2.getResourceType())) {
                boolean bl4 = cet2.ftk();
                String string = bl4 ? nfb.bsnc.fjh() : nfb.bsnd.fjh();
                ljb3.aaa(string, new ksc(this, n13, bl4));
            }
            ljb3.aaa(nfb.bsne.fjh(), new ksd(this, n13));
            ljb3.pzv();
        }
    }

    private String dgx(int n) {
        if (this.azuh == null) {
            return null;
        }
        int n2 = n - 20;
        if (n2 < 0) {
            return null;
        }
        int n3 = n2 / 24;
        List list = this.azuh.oku();
        if (n3 >= 0 && n3 < list.size()) {
            return ((fzw)list.get((int)n3)).Name;
        }
        return null;
    }

    @Override
    public void cne() {
        if (this.azuh != null) {
            this.azuh.aab(this);
        }
        super.cne();
    }

    @Override
    public boolean cww(int n) {
        if (this.azuh != null && this.azuh.okr()) {
            return true;
        }
        if (this.azwa != null) {
            this.azwa.ddz(n);
        }
        if (this.azvy != null) {
            this.azvy.ddz(n);
        }
        if (this.azwc != null) {
            this.azwc.ddz(n);
        }
        return true;
    }

    private boolean dgy(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return false;
        }
        for (int n2 : azyf) {
            if (!sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    private boolean dgz(int n) {
        if (n <= 0) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return false;
        }
        boolean bl = false;
        for (int n2 : azyg) {
            if (!sFListItemTree.adz(n, n2)) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return false;
        }
        float f = SFResourceConstants.bsk(n);
        return !(Math.abs(f - 65.0f) < 0.5f);
    }

    private String ain(int n) {
        String string;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return nfb.bsnj.aad(new nls(n)).fjh();
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        if (ngx2 == null) {
            return nfb.bsnj.aad(new nls(n)).fjh();
        }
        nlg nlg2 = ngx2.getNameUtterance();
        if (nlg2 != null && (string = nlg2.fjh()) != null && string.length() > 0) {
            return string;
        }
        return SFResourceConstants.aam(n, sFListItemTree.dww(n));
    }

    public void pmm() {
        int n;
        List list;
        Object object2;
        if (this.azuh == null) {
            return;
        }
        for (Object object2 : this.azxa) {
            ((SFComponent)object2).ous();
        }
        this.azxa.clear();
        String string = this.azuh.okv();
        object2 = this.azuh.okt();
        List list2 = list = string != null ? ((cer)object2).fst() : new ArrayList();
        if (this.azwf != null) {
            this.azwf.bdx(string != null ? nfb.bsnk.aad(new nly(string)).fjh() : nfb.bsnl.fjh());
        }
        if (list.size() != this.azxd) {
            this.azxc.clear();
        }
        this.azxd = list.size();
        int n2 = this.azvy.ovl().W - 24;
        int n3 = this.dgt(n2);
        int n4 = this.dgu(n2);
        int n5 = 0;
        for (n = 0; n < list.size(); ++n) {
            n5 += 28 + (this.azxc.contains(n) ? 36 : 0);
        }
        n = Math.max(n5, this.azvy.ovl().H - 8);
        this.azvz.ahm(n2, n);
        int n6 = 0;
        for (int i = 0; i < list.size(); ++i) {
            int n7 = i;
            cet cet2 = (cet)list.get(i);
            boolean bl = this.azxc.contains(n7);
            int n8 = 28 + (bl ? 36 : 0);
            String string2 = this.ain(cet2.getResourceType());
            boolean bl2 = SFResourceConstants.brh(cet2.getResourceType());
            boolean bl3 = this.dgy(cet2.getResourceType());
            boolean bl4 = krv.dhc(cet2.getResourceType());
            String string3 = this.aaa(cet2, bl2);
            String string4 = this.aaa(cet2, bl2, bl4);
            String string5 = this.aab(cet2, bl3);
            ktj ktj2 = new ktj(this, this.azvv, n7, new SFPoint(0, n6), new SFSize(n2, n8));
            if (i % 2 == 0) {
                ktj2.abo(SFColorFactory$Color.OFF_BLACK.getColor());
            }
            int n9 = 4;
            kvo kvo2 = this.aay(cet2.getResourceType(), n9, 2);
            int n10 = 4;
            int n11 = n3;
            if (kvo2 != null) {
                ktj2.aal(kvo2);
                n10 = n9 + 24 + 4;
                n11 = Math.max(20, n3 - (n10 - 4));
            }
            kwa kwa2 = new kwa(this.azvv, null, 0, new SFPoint(n10, 2), new SFSize(n11, 24), this.azvv.awvu, string2);
            kwa2.ppt().aaa(true, new kse(this, n7));
            ktj2.aal(kwa2);
            int n12 = n3 + 4;
            leg leg2 = new leg(this.azvv, null, new SFPoint(n12, 0), new SFSize(55, 28), this.azvv.axbz, 1.0, 100000.0, cet2.byd(), 0, 1.0);
            leg2.pvh().oua().aaa(true, new ksf(this, leg2, n7));
            ktj2.aal(leg2);
            int n13 = n12 + 55 + 6;
            int n14 = n13 + n4 + 4;
            int n15 = n14 + n4 + 4;
            kwa kwa3 = new kwa(this.azvv, null, 0, new SFPoint(n13, 2), new SFSize(n4, 24), this.azvv.awvu, string3);
            kwa3.ppt().aaa(true, new ksg(this, n7));
            ktj2.aal(kwa3);
            kwa kwa4 = new kwa(this.azvv, null, 0, new SFPoint(n14, 2), new SFSize(n4, 24), this.azvv.awvu, string4);
            kwa4.ppt().aaa(true, new ksi(this, n7));
            ktj2.aal(kwa4);
            kwa kwa5 = new kwa(this.azvv, null, 0, new SFPoint(n15, 2), new SFSize(68, 24), this.azvv.awvu, string5);
            kwa5.ppt().aaa(true, new ksj(this, n7));
            ktj2.aal(kwa5);
            int n16 = n2 - 22 - 2;
            kwa kwa6 = new kwa(this.azvv, null, 0, new SFPoint(n16, 2), new SFSize(22, 24), this.azvv.awvu, "X");
            kwa6.ppt().aaa(true, new ksk(this, n7));
            ktj2.aal(kwa6);
            if (bl) {
                int n17 = 6;
                int n18 = 32;
                int n19 = 24;
                int n20 = 6;
                int n21 = Math.max(40, n2 - n17 - 22 - 4);
                int n22 = (n21 - n20 * 3) / 4;
                if (n22 < 60) {
                    n22 = 60;
                }
                boolean bl5 = bl2;
                boolean bl6 = bl4;
                boolean bl7 = bl3;
                cet cet3 = cet2;
                lfp lfp2 = new lfp((kbr)this.azvv, null, new SFPoint(n17, n18), new SFSize(n22, n19), SFControlButton$Mode.Click, this.azvv.awyx, nfb.bsnm.fjh());
                lfp2.bga(!bl5);
                lfp2.pti().aaa(true, new ksl(this, bl5, n7, cet3));
                ktj2.aal(lfp2);
                lfp lfp3 = new lfp((kbr)this.azvv, null, new SFPoint(n17 + n22 + n20, n18), new SFSize(n22, n19), SFControlButton$Mode.Click, this.azvv.awyx, nfb.bsnn.fjh());
                lfp3.bga(!bl6);
                lfp3.pti().aaa(true, new ksm(this, bl6, n7, cet3));
                ktj2.aal(lfp3);
                lfp lfp4 = new lfp((kbr)this.azvv, null, new SFPoint(n17 + (n22 + n20) * 2, n18), new SFSize(n22, n19), SFControlButton$Mode.Click, this.azvv.awyx, nfb.bsno.fjh());
                lfp4.bga(!bl7);
                lfp4.pti().aaa(true, new ksn(this, bl7, n7, cet3));
                ktj2.aal(lfp4);
                boolean bl8 = this.dgz(cet3.getResourceType());
                boolean bl9 = cet3.ftk();
                String string6 = bl9 ? nfb.bsnp.fjh() : nfb.bsnq.fjh();
                lfp lfp5 = new lfp((kbr)this.azvv, null, new SFPoint(n17 + (n22 + n20) * 3, n18), new SFSize(n22, n19), SFControlButton$Mode.Click, this.azvv.awyx, string6);
                lfp5.bga(!bl8);
                lfp5.pti().aaa(true, new kso(this, bl8, n7, bl9));
                ktj2.aal(lfp5);
            }
            this.azvz.aal(ktj2);
            this.azxa.add(ktj2);
            n6 += n8;
        }
        if (string == null) {
            SFComponentText sFComponentText = new SFComponentText(this.azvv, null, new SFPoint(5, 5), new SFSize(n2 - 10, 30), this.azvv.awvu, nfb.bsnr.fjh());
            this.azvz.aal(sFComponentText);
            this.azxa.add(sFComponentText);
        } else if (list.isEmpty()) {
            SFComponentText sFComponentText = new SFComponentText(this.azvv, null, new SFPoint(5, 5), new SFSize(n2 - 10, 30), this.azvv.awvu, nfb.bsns.fjh());
            this.azvz.aal(sFComponentText);
            this.azxa.add(sFComponentText);
        }
    }

    void dha(int n) {
        boolean bl = this.azxc.contains(n);
        this.azxc.clear();
        if (!bl) {
            this.azxc.add(n);
        }
        this.pmm();
    }

    private int dhb(int n) {
        if (this.azuh == null) {
            return -1;
        }
        List list = this.azuh.okt().fst();
        int n2 = 0;
        for (int i = 0; i < list.size(); ++i) {
            int n3 = 28 + (this.azxc.contains(i) ? 36 : 0);
            if (n >= n2 && n < n2 + n3) {
                return i;
            }
            n2 += n3;
        }
        return -1;
    }

    private kvo aay(int n, int n2, int n3) {
        try {
            if (!SFGamelogicInfo.sby().dxh(n)) {
                return null;
            }
            hry hry2 = hry.cxk(n);
            if (hry2 == null) {
                return null;
            }
            nkh nkh2 = hry2.fja();
            if (nkh2 == null) {
                return null;
            }
            SFGuiDarkfall sFGuiDarkfall = this.azvv;
            return new ksp(this, this.azvv, null, new SFPoint(n2, n3), new SFSize(24, 24), nkh2, sFGuiDarkfall, hry2, nkh2);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public void pmn() {
        if (this.azuh == null) {
            return;
        }
        for (SFComponent sFComponent : this.azxb) {
            sFComponent.ous();
        }
        this.azxb.clear();
        List list = this.azuh.oku();
        int n = this.azwa.ovl().W - 24;
        int n2 = Math.max(20 + list.size() * 24, this.azwa.ovl().H - 8);
        this.azwb.ahm(n, n2);
        int n3 = this.azuh.okq();
        String string = nfb.bsnt.aad(new nls(list.size()), new nls(n3)).fjh();
        SFComponentText sFComponentText = new SFComponentText(this.azvv, null, new SFPoint(5, 2), new SFSize(n - 10, 18), this.azvv.awvu, string);
        this.azwb.aal(sFComponentText);
        this.azxb.add(sFComponentText);
        int n4 = 20;
        String string2 = this.azuh.okv();
        for (int i = 0; i < list.size(); ++i) {
            String string3 = ((fzw)list.get((int)i)).Name;
            boolean bl = string2 != null && string2.equalsIgnoreCase(string3);
            ktn ktn2 = new ktn(this, this.azvv, i, new SFPoint(2, n4 + 1), new SFSize(n - 4, 22), string3, bl);
            this.azwb.aal(ktn2);
            this.azxb.add(ktn2);
            n4 += 24;
        }
        if (list.isEmpty()) {
            SFComponentText sFComponentText2 = new SFComponentText(this.azvv, null, new SFPoint(5, n4 + 3), new SFSize(n - 10, 22), this.azvv.awvu, nfb.bsnu.fjh());
            this.azwb.aal(sFComponentText2);
            this.azxb.add(sFComponentText2);
        }
        this.pmo();
    }

    void pmo() {
        boolean bl;
        if (this.azwn == null || this.azwo == null || this.azuh == null) {
            return;
        }
        this.azwn.ppu().bdx(this.azuh.olb() ? nfb.bsmi.fjh() : nfb.bsmj.fjh());
        this.azwo.ppu().bdx(this.azuh.olc() ? nfb.bsmg.fjh() : nfb.bsmh.fjh());
        boolean bl2 = bl = this.azuh.okv() == null;
        if (this.azwk != null) {
            this.azwk.bga(bl);
        }
        if (this.azwm != null) {
            this.azwm.bga(bl);
        }
        this.azwn.bga(bl);
        this.azwo.bga(bl);
    }

    @Override
    public void aac(cer cer2) {
        this.pmn();
        this.pmm();
        this.pml();
    }

    @Override
    public void ngz() {
        this.pmn();
        this.pmm();
        this.pml();
    }

    @Override
    public void bcn(boolean bl) {
    }

    @Override
    public void aaa(fzq fzq2) {
        this.pmm();
    }

    @Override
    public void aaa(fzf fzf2) {
        this.pmm();
    }

    @Override
    public void aaa(fzv fzv2) {
        this.pmm();
        if (fzv2 != null && fzv2.agf) {
            this.azvv.mfz().aofz.ock();
        }
    }

    @Override
    public void aaa(fzl fzl2) {
        this.pmn();
        this.pmm();
    }

    @Override
    public void nha() {
    }

    private String aaa(cet cet2, boolean bl) {
        if (!bl) {
            return nfb.bsnv.fjh();
        }
        if (cet2.ftc() == -1) {
            return nfb.bsnw.fjh();
        }
        if (cet2.ftc() == 0) {
            return nfb.bsnx.fjh();
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(cet2.ftc());
        Object object = azm2 != null ? azm2.Name : "?" + cet2.ftc();
        return (String)object + this.abg(cet2.ftd(), cet2.fte());
    }

    private String aaa(cet cet2, boolean bl, boolean bl2) {
        if (!bl) {
            return nfb.bsnv.fjh();
        }
        if (!bl2) {
            return "-";
        }
        if (cet2.ftc() <= 0) {
            return "-";
        }
        if (cet2.ftf() <= 0) {
            return nfb.bsnw.fjh();
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(cet2.ftf());
        Object object = azm2 != null ? azm2.Name : "?" + cet2.ftf();
        return (String)object + this.abg(cet2.ftg(), cet2.fth());
    }

    private String abg(float f, float f2) {
        boolean bl;
        boolean bl2 = f > 0.0f;
        boolean bl3 = bl = f2 > 0.0f;
        if (!bl2 && !bl) {
            return "";
        }
        if (bl2 && bl) {
            return Math.abs(f - f2) < 0.001f ? " q" + this.atj(f) : " q" + this.atj(f) + "-" + this.atj(f2);
        }
        if (bl2) {
            return " q>=" + this.atj(f);
        }
        return " q<=" + this.atj(f2);
    }

    private String atj(float f) {
        if (Math.abs(f - (float)Math.round(f)) < 0.05f) {
            return Integer.toString(Math.round(f));
        }
        return String.format("%.1f", Float.valueOf(f));
    }

    private String aab(cet cet2, boolean bl) {
        if (!bl) {
            return nfb.bsnv.fjh();
        }
        float f = cet2.fti();
        float f2 = cet2.ftj();
        if (f > 0.0f && f2 > 0.0f) {
            return (int)f + "-" + (int)f2 + "%";
        }
        if (f > 0.0f) {
            return ">=" + (int)f + "%";
        }
        if (f2 > 0.0f) {
            return "<=" + (int)f2 + "%";
        }
        return nfb.bsnw.fjh();
    }

    void aaa(int n, cet cet2, int n2) {
        if (this.azws != null) {
            this.azws.close();
        }
        int n3 = 500;
        int n4 = this.pmh() + 10;
        int n5 = Math.min(n4, this.ovt() - 480 - 4);
        int n6 = Math.min(this.ovu() - 40 - n3 - 4, 54);
        this.pmp();
        this.azws = new kta(this, n, cet2, cet2.getResourceType(), n2, new SFPoint(n5, n6));
        this.aal(this.azws);
    }

    private void pmp() {
        if (this.azwu != null) {
            this.azwu.ous();
        }
        this.azwu = new ktp(this, this.azvv, SFPoint.ZERO, this.ovl());
        this.aal(this.azwu);
    }

    void pmq() {
        if (this.azwu != null) {
            this.azwu.ous();
            this.azwu = null;
        }
    }

    static boolean dhc(int n) {
        if (!SFResourceConstants.brh(n)) {
            return false;
        }
        SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = SFEnchantmentConstants.aol(n);
        if (sFEnchantmentConstants$EnchantmentTypeArray == null) {
            return false;
        }
        boolean bl = false;
        boolean bl2 = false;
        for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : sFEnchantmentConstants$EnchantmentTypeArray) {
            if (sFEnchantmentConstants$EnchantmentType == SFEnchantmentConstants$EnchantmentType.PREFIX) {
                bl = true;
                continue;
            }
            if (sFEnchantmentConstants$EnchantmentType != SFEnchantmentConstants$EnchantmentType.POSTFIX) continue;
            bl2 = true;
        }
        return bl && bl2;
    }

    void aaa(int n, cet cet2) {
        if (this.azwt != null) {
            this.azwt.close();
        }
        int n2 = this.pmh() + 10;
        int n3 = Math.min(n2, this.ovt() - 240 - 4);
        int n4 = Math.min(this.ovu() - 40 - 170 - 4, 54);
        this.pmp();
        this.azwt = new ksx(this, n, cet2, new SFPoint(n3, n4));
        this.aal(this.azwt);
    }

    void aac(String string, String string2, int n, int n2) {
        if (this.azwr != null) {
            this.azwr.close();
        }
        int n3 = Math.min(n, this.ovt() - 260 - 4);
        int n4 = Math.min(n2, this.ovu() - 62 - 4);
        this.azwr = new ktk(this, string, string2, new SFPoint(n3, n4));
        this.aal(this.azwr);
    }

    List dhd(int n) {
        Map map2 = SFGamelogicInfo.scf();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (Object object : SFGamelogicInfo.scd().values()) {
            Object object2;
            if (((SFRecipeEnchantment)object).ResourceGroupName == null || (object2 = dho.arc(((SFRecipeEnchantment)object).ResourceGroupName)) == null || !((SFResourceGroup)object2).containsResource(n)) continue;
            hashSet.add(((SFRecipeEnchantment)object).EnchantmentType);
        }
        ArrayList arrayList = new ArrayList();
        for (Object object2 : map2.values()) {
            if (!hashSet.contains(((azm)object2).Type)) continue;
            arrayList.add(object2);
        }
        Collections.sort(arrayList, new qgv(this));
        return arrayList;
    }
}

