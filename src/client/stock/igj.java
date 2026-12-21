// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class igj
extends hus {
    static igj aqcq;
    private static final ndk aqcr;
    private final ndk aqcs = new igl(this);
    private final ndk aqct = new igm(this);
    private final ndk aqcu = new ign(this);
    private final ndk aqcv = new igo(this);
    private final ndk aqcw = new igp(this);
    private final lfk aqcx = new igq(this);
    private kvo aqcy;
    private SFComponentText aqcz;
    private final SFGuiDarkfall aqda;
    private kay aqdb;
    private lev aqdc;
    private laz aqdd;
    private lfp aqde;
    private lfp aqch;
    private lfi aqdf;
    private hsc aqcc;
    private final nky aqdg = new nky();
    private final kzo aqdh;
    private int aqdi = 0;
    private SFColorRGBA aqdj = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f);
    private SFColorRGBA aqdk = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
    private SFColorRGBA aqdl = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
    private SFColorRGBA aqdm = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
    private SFColorRGBA aqdn = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
    private float aqdo = 0.01f;
    private leg aqdp;
    private leg aqdq;
    private leg aqdr;
    private leg aqds;
    private leg aqdt;
    private boolean aqdu = SFDarkfallConfig.dep != null && SFDarkfallConfig.dep.isAdmin();
    hsc aqdv = null;

    public static igj aaa(SFGuiDarkfall sFGuiDarkfall, hsc hsc2) {
        SFRectangle sFRectangle = sFGuiDarkfall.ozp().ovw();
        SFSize sFSize = new SFSize(600, 600);
        SFPoint sFPoint = sFRectangle.getPointToCenter(sFSize);
        return igj.aaa(sFGuiDarkfall, hsc2, sFPoint, sFSize);
    }

    public static igj aaa(SFGuiDarkfall sFGuiDarkfall, hsc hsc2, SFPoint sFPoint, SFSize sFSize) {
        if (aqcq != null) {
            aqcq.aai(hsc2);
            aqcq.ovx();
            return aqcq;
        }
        aqcq = new igj(sFGuiDarkfall, sFPoint, sFSize, hsc2);
        sFGuiDarkfall.ozp().aal(aqcq);
        return aqcq;
    }

    igj(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, hsc hsc2) {
        super(sFGuiDarkfall, null, sFPoint, sFSize, sFGuiDarkfall.anoz, new hvc(new nly("Dye: " + hsc2.aobs.miq().fjh())), new kec(aqcr));
        Object object;
        this.aqda = sFGuiDarkfall;
        this.aqcc = hsc2;
        this.aqdb = new kay(sFGuiDarkfall, null, super.pcx(), super.pcy());
        this.aaz(this.aqdb);
        this.aqdb.aaa(SFColorFactory$Color.OFF_BLACK.getColor(), sFGuiDarkfall.awtk.awhl);
        float f = 32.0f;
        SFSize sFSize2 = new SFSize((int)f, (int)f);
        this.aqcy = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(25, 2), sFSize2, nkh.btxu);
        if (hsc2.aobs.fja().btxx.W > (int)f) {
            float f2 = f / (float)hsc2.aobs.fja().btxx.W;
            float f3 = f / (float)hsc2.aobs.fja().btxx.H;
            this.aqcy.abi(f2, f3);
        }
        this.aqdb.aal(this.aqcy);
        this.aqcz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.aqcy.ovn() + this.aqcy.ovt() + 10, this.aqcy.ovo()), new SFSize(300, 32), sFGuiDarkfall.awvu, "");
        this.aqdb.aal(this.aqcz);
        this.aai(hsc2);
        int n = (int)f + 30;
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(30, n - 20), new SFSize(300, 24), sFGuiDarkfall.awub, "Available Dyes");
        if (this.aqdu) {
            object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(1, n - 20), new SFSize(15, 24), sFGuiDarkfall.awub, "R: ");
            this.aqdb.aal((SFComponent)object);
            this.aqdp = new leg(this.axfv, null, new SFPoint(17, n - 24), new SFSize(54, 24), sFGuiDarkfall.axbz, 0.0, 1.0, 1.0, 3, 0.01);
            this.aqdb.aal(this.aqdp);
            object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.aqdp.ovn() + this.aqdp.ovt() + 3, n - 20), new SFSize(15, 24), sFGuiDarkfall.awub, "G: ");
            this.aqdb.aal((SFComponent)object);
            this.aqdq = new leg(this.axfv, null, new SFPoint(this.aqdp.ovn() + this.aqdp.ovt() + 18, n - 24), new SFSize(54, 24), sFGuiDarkfall.axbz, 0.0, 1.0, 1.0, 3, 0.01);
            this.aqdb.aal(this.aqdq);
            object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.aqdq.ovn() + this.aqdq.ovt() + 3, n - 20), new SFSize(15, 24), sFGuiDarkfall.awub, "B: ");
            this.aqdb.aal((SFComponent)object);
            this.aqdr = new leg(this.axfv, null, new SFPoint(this.aqdq.ovn() + this.aqdq.ovt() + 18, n - 24), new SFSize(54, 24), sFGuiDarkfall.axbz, 0.0, 1.0, 1.0, 3, 0.01);
            this.aqdb.aal(this.aqdr);
            object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.aqdr.ovn() + this.aqdr.ovt() + 3, n - 20), new SFSize(15, 24), sFGuiDarkfall.awub, "M: ");
            this.aqdb.aal((SFComponent)object);
            this.aqds = new leg(this.axfv, null, new SFPoint(this.aqdr.ovn() + this.aqdr.ovt() + 18, n - 24), new SFSize(54, 24), sFGuiDarkfall.axbz, 0.0, 1.0, 1.0, 1, 0.1);
            this.aqdb.aal(this.aqds);
            object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.aqds.ovn() + this.aqds.ovt() + 3, n - 20), new SFSize(15, 24), sFGuiDarkfall.awub, "I: ");
            this.aqdb.aal((SFComponent)object);
            this.aqdt = new leg(this.axfv, null, new SFPoint(this.aqds.ovn() + this.aqds.ovt() + 18, n - 24), new SFSize(54, 24), sFGuiDarkfall.axbz, 0.0, 1.0, 1.0, 1, 0.1);
            this.aqdb.aal(this.aqdt);
        }
        this.aqdc = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, n), new SFSize(this.aqdb.ovt(), this.aqdb.ovu() - n - (int)f), sFGuiDarkfall.axad);
        this.aqdb.aal(this.aqdc);
        this.aqdd = new laz(sFGuiDarkfall, null, new SFPoint(1, 1), SFSize.btwg, sFGuiDarkfall.axac);
        this.aqdc.pvk().ouf().aaa(this.aqdd);
        object = new kzr(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awuc, sFGuiDarkfall.annr.awhl);
        this.aqdh = new kzo(sFGuiDarkfall, null, new SFPoint(0, 0), sFSize, (kzr)object, this.aqdg, new int[]{sFSize.W});
        this.aqdd.aal(this.aqdh);
        this.aqde = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.axav.azml, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Apply");
        this.aqdb.aal(this.aqde);
        this.aqch = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.axav.azmj, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Cancel");
        this.aqdb.aal(this.aqch);
        this.aqdf = new lfi(sFGuiDarkfall, null, new SFPoint(5, 0), new SFSize(150, 14), 3);
        this.aqdb.aal(this.aqdf);
        this.aqdf.abh("Color 1", true);
        this.aqdf.abh("Color 2", true);
        SFRectangle sFRectangle = super.getClientRect();
        int n2 = sFRectangle.W = sFGuiDarkfall.axat.azni.X << 1;
        int n3 = sFRectangle.H = sFGuiDarkfall.axat.azni.Y * 3 + this.aqde.ovu();
        this.aqdd.ddw(this.aqdb.ovt() - 25);
        this.aqch.ahl(this.aqdb.ovt() - this.aqch.ovt() - 2, this.aqdb.ovu() - this.aqch.ovu() - 2);
        this.aqde.abk(this.aqch.ovm().newSubtracted(new SFSize(this.aqch.ovt() + 5, 0)));
        this.aqdf.ddv(this.aqde.ovo() + 5);
        this.aqdf.dga(0);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.mzm();
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
        aqcq = null;
    }

    @Override
    public boolean cww(int n) {
        if (this.aqdc.own()) {
            int n2 = Math.abs(n) * this.axfv.pac() * 10;
            int n3 = n2 * n;
            this.aqdd.ddv(this.aqdd.ovo() + n3);
        }
        return super.cww(n);
    }

    private void aai(hsc hsc2) {
        agi agi2 = hsc2.adl(12544);
        if (agi2 != null) {
            String[] stringArray = agi2.aqc().split(";");
            SFColorRGBA sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(stringArray[0]);
            if (sFColorRGBA != null) {
                this.aqdk = sFColorRGBA;
            }
            if ((sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(stringArray[1])) != null) {
                this.aqdl = sFColorRGBA;
            }
        }
        this.aqcc = hsc2;
        this.aqcy.aag(hsc2.aobs.fja());
        this.aqcz.bdx(hsc2.aobs.miq().fjh());
    }

    public void close() {
        this.ous();
    }

    void mzj() {
        hsc hsc2 = (hsc)this.aqdh.prk();
        if (hsc2 == null) {
            return;
        }
        this.aqdv = hsc2;
    }

    void mzk() {
        Object object;
        this.aqdj = new SFColorRGBA((float)this.aqdp.pvh().oub(), (float)this.aqdq.pvh().oub(), (float)this.aqdr.pvh().oub(), (float)this.aqds.pvh().oub());
        float f = 0.0f;
        float f2 = 0.0f;
        agi agi2 = this.aqcc.adl(12544);
        if (agi2 != null && agi2.aqc() != null && !agi2.aqc().equals("")) {
            object = agi2.aqc();
            String[] stringArray = ((String)object).split(";");
            SFColorRGBA sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(stringArray[0]);
            if (sFColorRGBA != null) {
                this.aqdk = sFColorRGBA;
            }
            try {
                f = Float.parseFloat(stringArray[1]);
            }
            catch (Exception exception) {
                // empty catch block
            }
            sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(stringArray[2]);
            if (sFColorRGBA != null) {
                this.aqdl = sFColorRGBA;
            }
            try {
                f2 = Float.parseFloat(stringArray[3]);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (this.aqdi == 0) {
            this.aqdm = this.aqdj;
            f = 1.0f;
        } else {
            this.aqdn = this.aqdj;
            f2 = 1.0f;
        }
        object = "item_tint_set " + String.valueOf(this.aqcc.aobr) + " " + this.aqdm.toStringSimple() + ";" + f + ";" + this.aqdn.toStringSimple() + ";" + f2;
        this.aqda.mfz().aad((String)object, null, "");
    }

    void cyt(int n) {
        this.aqdi = n;
    }

    void mzl() {
        this.aqda.mfz().aofs.aac(this.aqcc.mkj().getGUID(), this.aqdv.mkj().getGUID(), this.aqdi == 1);
    }

    void mzm() {
        htz htz2 = this.aqda.mfz().aofz.aumq;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        Collection collection = htz2.mmo();
        this.aqdg.slr();
        for (hrv hrv2 : collection) {
            if (!(hrv2 instanceof hsc)) continue;
            this.aaa(this.aqdg, (hsc)hrv2, null, SFResourceConstants.ulc);
        }
        this.aqdh.nqs();
        this.aqdd.ddx(this.aqdh.ovu());
    }

    private int aaa(nky nky2, hsc hsc2, hsc hsc3, int n) {
        if (!SFGamelogicInfo.sby().adz(hsc2.aobs.Type, n)) {
            return 0;
        }
        nky2.aaa((Object)hsc2, (Object)hsc3, null);
        return 1;
    }

    private void bal(boolean bl) {
        this.aqda.mfz().aofz.aumq.mma().aaa(bl, this.aqct);
        this.aqdh.prj().aaa(bl, this.aqcs);
        this.aqdh.bavg.pbq().aaa(bl, this.aqcs);
        this.aqde.pti().aaa(bl, this.aqcv);
        this.aqch.pti().aaa(bl, this.aqcw);
        this.aqdf.pvq().aaa(bl, this.aqcx);
        if (this.aqdu) {
            this.aqdp.pvh().oua().aaa(bl, this.aqcu);
            this.aqdq.pvh().oua().aaa(bl, this.aqcu);
            this.aqdr.pvh().oua().aaa(bl, this.aqcu);
            this.aqds.pvh().oua().aaa(bl, this.aqcu);
        }
    }

    static {
        aqcr = new igk();
    }
}

