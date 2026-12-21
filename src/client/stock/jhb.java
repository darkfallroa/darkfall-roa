// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderBy;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderLength;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jhb
extends kay
implements hjg,
jzv {
    ndk atmc;
    protected kdw atsq;
    protected static final kuw atvl = new kuw(nfb.bqla);
    protected static final kuw atvm = new kuw(nfb.bqlb, false);
    protected final ndk atvn = new jhc(this);
    protected jhf atvo;
    private int hip = -1;
    private int ResourceType = -1;
    private SFGUID atvp;
    protected static kvo atvq;
    protected static kvo aoyk;
    protected static kvo atvr;
    protected static kvo atvs;
    private String atvt = "";
    protected SFComponentText aqxe;
    protected SFComponentText atvu;
    protected SFComponentText atvv;
    protected SFComponentText atvw;
    protected SFComponentText atvx;
    protected SFComponentText atvy;
    protected SFComponentText atvz;
    protected final SFComponentText atwa;
    protected final SFComponentText atwb;
    protected List atwc = ner.rzj();
    protected lev atwd;
    protected laz atwe;
    protected leg atul;
    protected double atwf;
    protected leg atwg;
    protected ldc atwh;
    protected jeo atwi;
    protected jeo atwj;
    protected jgz atwk;
    protected SFMarketConstants attv = new SFMarketConstants();
    protected SFMarketConstants$OrderLength atwl = SFMarketConstants$OrderLength.ONE_MONTH;
    protected boolean Initialized;
    private boolean atwm;
    protected final Map atwn = ner.rzk();
    private final ndk atwo = new jhd(this);
    private final ndk atwp = new jhe(this);
    private jhh atwq;

    public jhb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, int n, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atmc = ndk2;
        this.hip = n;
        aoyk = new kvo(this.axfv, null, new SFPoint(0, 0), new SFSize(sFSize.W + 2, sFSize.H + 2), sFGuiDarkfall.awtk.awmh);
        this.aal(aoyk);
        this.atwi = new jeo(sFGuiDarkfall, null, new SFPoint(5, 5), new SFSize(this.ovt() - 10, this.ovu() - 10), "");
        this.aal(this.atwi);
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(5, 5), new SFSize(44, 44), new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/paperdoll/placeholder_64x64_2.dds", true, true));
        this.atwi.aal(kvo2);
        atvq = new kvo(this.axfv, null, new SFPoint(6, 6), new SFSize(41, 41), new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/global_market/market_noitem.dds", true, true));
        this.atwi.aal(atvq);
        this.aqxe = new SFComponentText(this.axfv, null, new SFPoint(55, 12), new SFSize(350, 30), SFMarketConstants.exl, "Drag Item Into Window");
        this.atwi.aal(this.aqxe);
        atvr = new kvo(this.axfv, null, new SFPoint(4, 50), new SFSize(this.atwi.ovt() - 8, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
        this.atwi.aal(atvr);
        atvr.abw(sjj.cwbu);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(5, 80), new SFSize(100, 30), SFMarketConstants.exk, nfb.brpe.fjh());
        this.atwi.aal(sFComponentText);
        this.atul = new leg(this.axfv, null, new SFPoint(80, 85), new SFSize(120, 31), sFGuiDarkfall.axbz, 1.0, 1000000.0, 1.0, 0, 1.0);
        this.atwi.aal(this.atul);
        this.atul.bga(true);
        SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(5, 105), new SFSize(100, 30), SFMarketConstants.exk, nfb.brmr.fjh());
        this.atwi.aal(sFComponentText2);
        this.atwg = new leg(this.axfv, null, new SFPoint(80, 110), new SFSize(120, 31), sFGuiDarkfall.axbz, 0.01, 1.0E9, 1.0, 2, 0.01);
        this.atwi.aal(this.atwg);
        this.atwg.bga(true);
        this.atwj = new jeo(sFGuiDarkfall, null, new SFPoint(this.atwi.ovt() - 255, atvr.ovo() + atvr.ovu() + 5), new SFSize(250, this.atwi.ovu() - atvr.ovo() - 60), "");
        this.atwj.ddu(this.atwi.ovt() - this.atwj.ovt() - 8);
        this.atwi.aal(this.atwj);
        this.atwd = new lev((kbr)sFGuiDarkfall, null, new SFPoint(4, 3), new SFSize(this.atwj.ovt() - 8, this.atwj.ovu() - 6), sFGuiDarkfall.axad);
        lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.atwe = new laz(sFGuiDarkfall, null, new SFPoint(2, 2), new SFSize(this.atwd.ovt() - 30, 100), lbb2);
        this.atwd.pvk().ouf().aaa(this.atwe);
        this.atwj.aal(this.atwd);
        atvs = new kvo(this.axfv, null, new SFPoint(4, this.atwi.ovu() - 50), new SFSize(this.atwi.ovt() - 8, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
        this.atwi.aal(atvs);
        atvs.abw(sjj.cwbu);
        this.atwk = new jgz(sFGuiDarkfall, null, new SFPoint(0, this.atwi.ovu() - 50), new SFSize(this.atwi.ovt(), 50), this, ndk2);
        this.atwi.aal(this.atwk);
        this.atvz = new SFComponentText(this.axfv, null, new SFPoint(5, atvs.ovo() - 60), new SFSize(100, 30), SFMarketConstants.exk, "");
        this.nwk();
        this.atwi.aal(this.atvz);
        this.atvz.bew(true);
        this.atvv = new SFComponentText(this.axfv, null, new SFPoint(84, 130), new SFSize(atvs.ovo() - 60, 30), SFMarketConstants.exf, "");
        this.atwi.aal(this.atvv);
        this.atvv.bew(true);
        kxa kxa2 = new kxa(new kbp("Arial", 8, 500, false), new SFColorRGBA(1.0f, 0.0f, 0.0f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.atvw = new SFComponentText(this.axfv, null, new SFPoint(this.atwj.ovn() - 125, atvs.ovo() - 60), new SFSize(120, 30), kxa2, "");
        this.atwi.aal(this.atvw);
        this.atvw.bew(true);
        this.atwb = new SFComponentText(this.axfv, null, new SFPoint(5, atvs.ovo() - 40), new SFSize(100, 30), SFMarketConstants.exk, nfb.brpj.fjh());
        this.atwi.aal(this.atwb);
        this.atwb.bew(true);
        this.atvx = new SFComponentText(this.axfv, null, new SFPoint(84, atvs.ovo() - 40), new SFSize(100, 30), SFMarketConstants.exf, "");
        this.atwi.aal(this.atvx);
        this.atvx.bew(true);
        this.atvy = new SFComponentText(this.axfv, null, new SFPoint(this.atwj.ovn() - 125, atvs.ovo() - 40), new SFSize(100, 30), kxa2, "");
        this.atwi.aal(this.atvy);
        this.atvx.bew(true);
        this.atwa = new SFComponentText(this.axfv, null, new SFPoint(5, atvs.ovo() - 20), new SFSize(100, 30), SFMarketConstants.exk, nfb.brpk.fjh());
        this.atwi.aal(this.atwa);
        this.atwq = new jhh(this, sFGuiDarkfall, null, new SFPoint(10, 59), new SFSize(this.ovt() - 20, 141), "");
        this.aal(this.atwq);
        this.atwq.bew(true);
        SFComponentText sFComponentText3 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 65), new SFSize(65, 20), sFGuiDarkfall.awtt, nfb.brle.fjh());
        this.aal(sFComponentText3);
        this.atwh = this.aaa(SFMarketConstants$OrderLength.INSTANT, new SFPoint(87, 65), new SFSize(118, 22));
    }

    private int aaa(String string, kbp kbp2) {
        SFSize sFSize = this.axfv.aaa(kbp2, string);
        int n = sFSize.W;
        return n + 20;
    }

    public void aah(SFSize sFSize) {
        this.aak(sFSize);
        aoyk.ahm(sFSize.W + 2, sFSize.H + 2);
        this.atwi.ahm(sFSize.W + 15, sFSize.H - 10);
        this.atwj.ddu(this.atwi.ovt() - this.atwj.ovt() - 5);
        this.atwj.ddx(this.atwi.ovu() - atvr.ovo() - 60);
        atvr.ahm(this.atwi.ovt() - 35, atvr.ovu());
        atvs.ahm(this.atwi.ovt() - 35, atvs.ovu());
        atvs.ahl(atvs.ovn(), this.atwi.ovu() - 98);
        this.atwk.ahm(this.atwi.ovt(), this.atwk.ovu());
        this.atwk.ahl(0, this.atwi.ovu() - 98);
        this.atwd.ahm(this.atwj.ovt() - 34, this.atwj.ovu() - 54);
        this.atwe.ahm(this.atwd.ovt() - 20, this.atwe.ovu());
        this.atwa.ahl(5, atvs.ovo() - 20);
        if (this.atvu != null) {
            this.atvu.ahl(84, atvs.ovo() - 20);
        }
        this.atwb.ahl(5, atvs.ovo() - 40);
        this.atvx.ahl(84, atvs.ovo() - 40);
        this.atvy.ahl(this.atwj.ovn() - this.atvy.ovt() - 30, atvs.ovo() - 40);
        if (this.atvz != null) {
            this.atvz.ahl(5, atvs.ovo() - 60);
            this.atvv.ahl(84, atvs.ovo() - 60);
            this.atvw.ahl(this.atwj.ovn() - this.atvy.ovt() - 30, atvs.ovo() - 60);
        }
    }

    public boolean nwj() {
        return this.hip == 0;
    }

    public boolean aaa(ipi ipi2, boolean bl) {
        if (ipi2.aric == null) {
            return false;
        }
        if (!((SFGuiDarkfall)this.axfv).mfz().aofz.aumq.aad(ipi2.aric)) {
            return false;
        }
        if (!bl) {
            this.aaa(ipi2, ipi2.ngb().mjz());
            return false;
        }
        return true;
    }

    @Override
    public void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint) {
        assert (nfe.ahn(sFPoint));
        if (hsc2 == null) {
            return;
        }
        if (!this.lyt().mfz().aofz.aumq.aad((hrv)hsc2)) {
            return;
        }
        ipi ipi2 = new ipi(this.lyt(), null, new SFPoint(5, 5), null, hsc2, hsc2.mjw(), false, true, true, false);
        this.aaa(ipi2, n2);
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return false;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public boolean cww(int n) {
        if (this.atwd.own()) {
            int n2 = Math.abs(n) * this.axfv.pac() * 15;
            int n3 = n2 * n;
            this.atwe.ddv(this.atwe.ovo() + n3);
        }
        return true;
    }

    public void nwh() {
    }

    public boolean nwi() {
        return false;
    }

    protected void aaa(ipi ipi2, int n) {
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
        this.ResourceType = ipi2.ngb().aobs.Type;
        this.atvp = ipi2.ngb().aobr;
        nlg nlg2 = ipi2.ngb().mia();
        this.aqxe.bdx((nlg2 != null ? nlg2 : ipi2.nga().miq()).fjh());
        atvq.aag(ipi2.arik.pph());
        this.atwf = ipi2.ngb().mjz();
        this.atwk.atup.bga(false);
        this.atul.bga(false);
        this.atwg.bga(false);
        this.nwe();
        this.nwg();
    }

    private void nwk() {
        String string = nfb.brpi.fjh();
        if (this.hip == 1) {
            string = nfb.brmv.fjh();
        }
        this.atvz.bdx(string);
    }

    private ldc aaa(SFMarketConstants$OrderLength sFMarketConstants$OrderLength, SFPoint sFPoint, SFSize sFSize) {
        ldc ldc2 = new ldc(this.axfv, null, sFPoint, sFSize, this.lyt().axcm, this.lyt().axci, 118, new jhg(this, sFMarketConstants$OrderLength));
        this.atwl = sFMarketConstants$OrderLength;
        ldc2.bbks.dem(this.atwl.ordinal());
        this.aal(ldc2);
        this.atwn.put(sFMarketConstants$OrderLength, ldc2);
        for (SFMarketConstants$OrderLength sFMarketConstants$OrderLength2 : SFMarketConstants$OrderLength.VALUES) {
            ldc2.bbll.bef(sFMarketConstants$OrderLength2.getLabel());
        }
        return ldc2;
    }

    protected void nwe() {
    }

    protected void aae(gap gap2) {
        BigDecimal bigDecimal;
        if (this.hip == 1 && !gap2.airg) {
            return;
        }
        if (this.hip == 0 && gap2.airg) {
            return;
        }
        this.atvx.bew(true);
        this.atwb.bew(true);
        if (gap2.airh == null || gap2.airh.length == 0) {
            this.atwh.bbks.dem(SFMarketConstants$OrderLength.ONE_MONTH.ordinal());
            this.nwg();
            return;
        }
        azu azu2 = gap2.airh[0];
        if (this.atvu != null) {
            this.atvu.ous();
        }
        kwy kwy2 = SFMarketConstants.aip(this.hip);
        this.atvu = new SFComponentText(this.axfv, null, new SFPoint(84, atvs.ovo() - 20), new SFSize(120, 30), kwy2, "");
        this.atwi.aal(this.atvu);
        try {
            bigDecimal = new BigDecimal(azu2.hil);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFComponentMarketListItemContainer", "updateFromQuery() NumberFormatException on price: " + String.valueOf(numberFormatException));
            return;
        }
        this.atul.pvh().ahi(azu2.gjm);
        this.atwg.pvh().ahg(bigDecimal.doubleValue());
        BigDecimal bigDecimal2 = bigDecimal.multiply(new BigDecimal(this.atul.pvh().oub()));
        this.atvo = new jhf(this);
        this.atvo.dbn((int)this.atul.pvh().oub());
        this.atvo.dbm(azu2.ID);
        this.atvo.atwv = azu2.cib();
        BigDecimal bigDecimal3 = reu.aaa(bigDecimal2, reu.aaa(azu2.ResourceType, azu2.hii, this.lyt().mfz().aofz.obb()));
        this.nwk();
        if (bigDecimal3.signum() > 0) {
            this.atvz.bdx((this.hip == 0 ? nfb.cxtd : nfb.cxte).fjh());
        }
        if (this.hip == 0) {
            BigDecimal bigDecimal4 = bigDecimal2.multiply(SFMarketConstants.exw).add(bigDecimal3);
            bigDecimal2 = bigDecimal2.subtract(bigDecimal4);
            this.atvv.bdx(SFMarketConstants.aab(bigDecimal4));
            this.atvo.bke(this.atvp);
        } else {
            BigDecimal bigDecimal5 = SFMarketConstants.aaa(this.lyt().mfz().aofz.obb(), azu2.hii, bigDecimal2);
            if (bigDecimal5.compareTo(new BigDecimal(".01")) < 0) {
                bigDecimal5 = new BigDecimal(".01");
            }
            bigDecimal2 = bigDecimal2.add(bigDecimal5).add(bigDecimal3);
            this.atvv.bdx(SFMarketConstants.aab(bigDecimal5.add(bigDecimal3)));
        }
        this.atvz.bew(false);
        this.atvv.bew(false);
        this.atvu.bdx(SFMarketConstants.aab(bigDecimal2));
    }

    private void bdt(boolean bl) {
        this.atwq.setText(nfb.brkt.fjh());
        this.atwq.bew(!bl);
        this.atwk.atup.bga(bl);
    }

    protected void nwg() {
        if (this.ResourceType <= 0) {
            return;
        }
        if (this.atvu != null) {
            this.atvu.bdx("");
        }
        if (this.atvx != null) {
            this.atvx.bdx("");
        }
        this.atvv.bew(true);
        this.atvz.bew(true);
        this.atvw.bew(true);
        this.atvy.bew(true);
        if (this.hip == 0) {
            if (this.atul.pvh().oub() > this.atwf) {
                this.atwk.atup.bga(true);
            } else {
                this.atwk.atup.bga(false);
            }
        }
        if (this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT) && !this.atwm) {
            this.lyt().mfz().aoft.aaa(1, "", new String[]{SFGamelogicInfo.sby().dww(this.ResourceType)}, 1, SFMarketConstants$OrderBy.PRICE, this.hip == 0, null, null, null, 1, Float.valueOf(0.0f), null, false);
            this.nwl();
            this.atwm = true;
            return;
        }
        if (this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT) && this.atvo != null) {
            this.atvo = null;
            this.atwh.bbks.dem(1);
        }
        jgn jgn2 = this.lyt().antn;
        if (this.atwg.pvh().oub() % 1.0 != 0.0) {
            int n = (int)(this.atwg.pvh().oub() * 100.0);
            double d = (double)n / 100.0;
            this.atwg.pvh().ahg(d);
        }
        double d = this.atul.pvh().oub() * this.atwg.pvh().oub();
        double d2 = d * (double)jgn2.nvv();
        double d3 = (d2 + d) * (double)jgn2.nvu();
        if (this.atvu == null) {
            kwy kwy2 = SFMarketConstants.aip(this.hip);
            this.atvu = new SFComponentText(this.axfv, null, new SFPoint(84, atvs.ovo() - 20), new SFSize(120, 30), kwy2, "");
            this.atwi.aal(this.atvu);
        }
        d = this.hip == 1 ? (d += d2) : (d -= d2 + d3);
        this.atvu.bdx(SFMarketConstants.aab(new BigDecimal(Double.toString(d))));
        if (this.atvx == null) {
            this.atvx = new SFComponentText(this.axfv, null, new SFPoint(84, atvs.ovo() - 40), new SFSize(100, 30), SFMarketConstants.exf, "");
            this.atwi.aal(this.atvx);
        }
        this.atvx.bdx(SFMarketConstants.aab(new BigDecimal(d2)));
        this.atvy.bdx(nfb.brku.fjh());
        if (this.hip == 0) {
            this.atvv.bdx(SFMarketConstants.aab(new BigDecimal(d3)));
            this.atvv.bew(false);
            this.atvw.bdx(nfb.brkv.fjh());
            this.atvw.bew(false);
            this.atvz.bew(false);
        }
        this.nwk();
        this.atvx.bew(false);
        this.atwb.bew(false);
        this.atvy.bew(false);
        this.atwg.bga(false);
        this.atul.pvh().ahh(1.0);
        this.atul.pvh().ahi(1000000.0);
        this.nwl();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.bal(false);
            this.Initialized = false;
        }
    }

    protected void bal(boolean bl) {
        this.atwg.pvh().oua().aaa(bl, this.atwp);
        this.atul.pvh().oua().aaa(bl, this.atwo);
    }

    protected SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    public void nwb() {
        if (!this.nwj()) {
            hry hry2 = hry.cxk(this.lyt().mfz().aoft.omq());
            if (hry2 == null) {
                return;
            }
            hsc hsc2 = (hsc)hry2.aaa(null, SFGUID.DUMMY_GUID);
            ipi ipi2 = new ipi(this.lyt(), null, SFPoint.ZERO, null, hsc2, hsc2.mjw(), false, true, true, false);
            this.atwh.bbks.dem(SFMarketConstants$OrderLength.ONE_MONTH.ordinal());
            this.aaa(ipi2, 1);
        }
    }

    private void nwl() {
        jhm jhm2 = this.lyt().antn.attq;
        int n = this.aaa(this.atvv.pqo(), this.atvv.pqp().bapz);
        int n2 = this.aaa(this.atvx.pqo(), this.atvx.pqp().bapz);
        this.atvv.ddw(n);
        this.atvx.ddw(n2);
        int n3 = n2 > n ? 500 + (n2 - 60) : 500 + (n - 60);
        jhm2.aai(new SFSize(n3, jhm2.nwr().H));
    }
}

