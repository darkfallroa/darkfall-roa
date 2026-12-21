// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgp
extends jgg {
    kdw atsq;
    static final kuw atty = new kuw(nfb.bqla);
    static final kuw attz = new kuw(nfb.bqlb, false);
    SFMarketConstants attv = new SFMarketConstants();
    private final ndk atua = new jgq(this);
    final ndk atub = new jgr(this);
    private final ndk atuc = new jgs(this);
    final ndk atud = new jgt(this);
    private final ndk atue = new jgu(this);
    private final kvo atuf;
    private final jeo atug;
    private jeo atuh;
    SFComponentText atui;
    SFComponentText atuj;
    SFComponentText atuk;
    SFComponentText cvgm;
    leg atul;
    private lev atum;
    private laz atun;
    private laz atuo;
    lfr atup;
    private lfr atls;
    private lfr atuq;
    jfw atur;
    jgx atus;
    Double atut;
    private boolean Initialized;
    private boolean atuu;
    private ndk atuv = new jgv(this);

    public jgp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atuf = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(sFSize.W + 2, sFSize.H + 2), sFGuiDarkfall.awtk.awmh);
        this.aal(this.atuf);
        this.atug = new jeo(sFGuiDarkfall, null, new SFPoint(5, 5), new SFSize(80, 80), null);
        this.aal(this.atug);
    }

    protected void aaa(int n, SFSize sFSize) {
        this.atuf.aak(sFSize);
        this.atug.ahm(sFSize.W - 10, sFSize.H - 10);
        switch (n) {
            case 2: {
                this.nwb();
                break;
            }
            case 3: {
                this.nwc();
                break;
            }
            default: {
                this.nvk().anto.mfp();
            }
        }
    }

    private void nwb() {
        jfw jfw2 = this.nvk().mfz().aoft.omr();
        ium ium2 = null;
        SFGuiDarkfall sFGuiDarkfall = this.nvk();
        if (jfw2 != null) {
            SFComponentText sFComponentText;
            this.atur = jfw2;
            hsc hsc2 = this.atur.cib();
            BigDecimal bigDecimal = new BigDecimal(this.atur.nuv());
            BigDecimal bigDecimal2 = new BigDecimal(this.atur.nuw());
            String string = this.atur.nut();
            String string2 = (String)SFGamelogicInfo.sdw().get(string.toLowerCase());
            String string3 = this.atur.bkj();
            jgw jgw2 = new jgw(this, sFGuiDarkfall, null, new SFPoint(10, 10), new SFSize(this.ovl().W - 21, 60), true);
            this.aal(jgw2);
            SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 65), new SFSize(200, 20), this.nvk().awts, nfb.brmq.aad(new nls(bigDecimal2.intValue())).fjh());
            this.aal(sFComponentText2);
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
            sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 80), new SFSize(200, 20), this.nvk().awts, nfb.brmr.fjh());
            this.aal(sFComponentText2);
            sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(50, 77), new SFSize(200, 20), SFMarketConstants.exm, nfb.brms.aad(new nly(numberFormat.format(bigDecimal))).fjh());
            this.aal(sFComponentText2);
            sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 110), new SFSize(70, 20), this.nvk().awts, nfb.brmt.fjh());
            this.aal(sFComponentText2);
            sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(70, 110), new SFSize(200, 20), SFMarketConstants.exn, string2);
            this.aal(sFComponentText2);
            sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 135), new SFSize(150, 45), this.nvk().awts, nfb.brmu.fjh());
            this.aal(sFComponentText2);
            sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 150), new SFSize(150, 45), SFMarketConstants.exn, string3);
            this.aal(sFComponentText2);
            kwz kwz2 = new kwz(this.amkp.awtk.awic, jze.awle, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
            int n = 175;
            this.atui = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, n), new SFSize(200, 20), this.nvk().awts, nfb.brmv.fjh());
            this.aal(this.atui);
            this.atuk = new SFComponentText(sFGuiDarkfall, null, new SFPoint(110, n), new SFSize(200, 20), kwz2, "");
            this.aal(this.atuk);
            int n2 = n + 20;
            this.cvgm = null;
            if (this.atur.ykq().signum() > 0) {
                sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, n2), new SFSize(200, 20), this.nvk().awts, nfb.cxtc.fjh());
                this.aal(sFComponentText);
                this.cvgm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(110, n2), new SFSize(200, 20), kwz2, "");
                this.aal(this.cvgm);
                n2 += 20;
            }
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, n2), new SFSize(200, 20), this.nvk().awts, nfb.brmw.fjh());
            this.aal(sFComponentText);
            this.atuj = new SFComponentText(sFGuiDarkfall, null, new SFPoint(110, n2), new SFSize(200, 20), kwz2, "");
            this.aal(this.atuj);
            if (hsc2.adb(1232) != null) {
                float f = hsc2.adb(1232).aom();
                float f2 = hsc2.adb(1234).aom();
                float f3 = f / f2;
                axfu.brn("ITEM DURABILITY: " + f + "/" + f2 + " Percent: " + f3);
                ium2 = (double)f3 < 0.4 ? this.attv.exs : ((double)f3 < 0.75 ? this.attv.exr : this.attv.exq);
                iuk iuk2 = new iuk(this.nvk(), null, new SFPoint(65, 95), new SFSize(100, 15), ium2, 0.0f, 1.0f, f3, nfb.bqei);
                this.aal(iuk2);
                iuk2.ahn(f3);
                sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 95), new SFSize(100, 20), this.nvk().awts, nfb.brmx.fjh());
                this.aal(sFComponentText2);
                sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(iuk2.ovn(), iuk2.ovo() - 2), new SFSize(100, 20), SFMarketConstants.exo, String.valueOf(String.format("%.2f", Float.valueOf(hsc2.adb(1232).aom()))) + "/" + String.format("%.2f", Float.valueOf(hsc2.adb(1234).aom())));
                this.aal(sFComponentText2);
            }
            kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, this.ovu() - 55), new SFSize(this.ovt() - 22, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
            this.atug.aal(kvo2);
            kvo2.abw(sjj.cwbu);
            jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(184, 64), new SFSize(this.ovt() - 195, this.ovu() - 115), null);
            this.aal(jeo2);
            this.atum = new lev((kbr)sFGuiDarkfall, null, new SFPoint(4, 3), new SFSize(jeo2.ovt() - 8, jeo2.ovu() - 6), sFGuiDarkfall.axad);
            lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
            this.atun = new laz(sFGuiDarkfall, null, new SFPoint(2, 2), new SFSize(this.atum.ovt() - 30, 100), lbb2);
            this.atum.pvk().ouf().aaa(this.atun);
            jeo2.aal(this.atum);
            this.nwe();
            sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, this.ovu() - 35), new SFSize(200, 20), this.nvk().awts, nfb.brmy.fjh());
            this.aal(sFComponentText2);
            this.atul = new leg(sFGuiDarkfall, null, new SFPoint(110, this.ovu() - 38), new SFSize(120, 31), sFGuiDarkfall.axbz, 1.0, bigDecimal2.doubleValue(), 1.0, 0, 1.0);
            this.aal(this.atul);
            this.atul.pvh().oua().aaa(true, this.atuv);
            this.atuu = true;
            this.atuq = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 110, this.ovu() - 42), new SFSize(100, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqlh.fjh());
            this.aal(this.atuq);
            this.atls = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 212, this.ovu() - 42), new SFSize(100, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brmz.fjh());
            this.aal(this.atls);
            if (!this.Initialized) {
                this.bal(true);
                this.Initialized = true;
            }
            this.nwd();
        }
    }

    private void nwc() {
        jfw jfw2 = this.nvk().antn.atts.atmv.atqp;
        Object var2_2 = null;
        SFGuiDarkfall sFGuiDarkfall = this.nvk();
        if (jfw2 != null) {
            this.atur = jfw2;
            float f = this.atur.nuv();
            int n = this.atur.nuw();
            String string = this.atur.nut();
            String string2 = (String)SFGamelogicInfo.sdw().get(string.toLowerCase());
            String string3 = this.atur.bkj();
            jgw jgw2 = new jgw(this, sFGuiDarkfall, null, new SFPoint(10, 10), new SFSize(this.ovl().W - 21, 60), false);
            this.aal(jgw2);
            SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 65), new SFSize(200, 20), this.nvk().awts, nfb.brna.aad(new nls(n)).fjh());
            this.aal(sFComponentText);
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 80), new SFSize(200, 20), this.nvk().awts, nfb.brnb.fjh());
            this.aal(sFComponentText);
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(60, 77), new SFSize(200, 20), SFMarketConstants.exm, nfb.brms.aad(new nly(numberFormat.format(f))).fjh());
            this.aal(sFComponentText);
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 95), new SFSize(200, 20), this.nvk().awts, nfb.brnc.aad(new nly(string2)).fjh());
            this.aal(sFComponentText);
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 120), new SFSize(150, 45), this.nvk().awts, nfb.brnd.fjh());
            this.aal(sFComponentText);
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, 135), new SFSize(150, 45), SFMarketConstants.exn, string3);
            this.aal(sFComponentText);
            this.atuh = new jeo(sFGuiDarkfall, null, new SFPoint(this.ovt() - 245, 64), new SFSize(this.ovt() - 240, this.ovu() - 115), null);
            this.aal(this.atuh);
            lev lev2 = new lev((kbr)sFGuiDarkfall, null, new SFPoint(4, 3), new SFSize(this.atuh.ovt() - 8, this.atuh.ovu() - 6), sFGuiDarkfall.axad);
            lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
            this.atuo = new laz(sFGuiDarkfall, null, new SFPoint(2, 2), new SFSize(lev2.ovt() - 30, 100), lbb2);
            lev2.pvk().ouf().aaa(this.atuo);
            this.atuh.aal(lev2);
            kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, this.ovu() - 55), new SFSize(this.ovt() - 22, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
            this.atug.aal(kvo2);
            kvo2.abw(sjj.cwbu);
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(15, this.ovu() - 35), new SFSize(200, 20), this.nvk().awts, nfb.brne.fjh());
            this.aal(sFComponentText);
            this.atul = new leg(sFGuiDarkfall, null, new SFPoint(80, this.ovu() - 38), new SFSize(120, 31), sFGuiDarkfall.axbz, 1.0, n, 1.0, 0, 1.0);
            this.aal(this.atul);
            this.atuq = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 110, this.ovu() - 42), new SFSize(100, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqlh.fjh());
            this.aal(this.atuq);
            this.atup = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 212, this.ovu() - 42), new SFSize(100, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brnf.fjh());
            this.aal(this.atup);
            this.atup.bga(true);
            this.atup.pvu();
            if (!this.Initialized) {
                this.bal(true);
                this.Initialized = true;
            }
            this.nwf();
        }
    }

    void nwd() {
        String string = this.atur.nut();
        BigDecimal bigDecimal = new BigDecimal(this.atur.nuv());
        BigDecimal bigDecimal2 = new BigDecimal(this.atul.pvh().oub());
        BigDecimal bigDecimal3 = SFMarketConstants.aaa(this.amkp.mfz().aofz.obb(), string, bigDecimal.multiply(bigDecimal2));
        BigDecimal bigDecimal4 = reu.aaa(bigDecimal.multiply(bigDecimal2), this.atur.ykq());
        this.atuk.bdx(SFMarketConstants.aab(bigDecimal3));
        if (this.cvgm != null) {
            this.cvgm.bdx(SFMarketConstants.aab(bigDecimal4) + " (" + reu.aam(this.atur.ykq()) + ")");
        }
        this.atuj.bdx(SFMarketConstants.aab(bigDecimal3.add(bigDecimal4).add(bigDecimal.multiply(bigDecimal2))));
    }

    private void nwe() {
        if (this.atun != null) {
            hsc hsc2 = this.atur.cib();
            SFGuiDarkfall sFGuiDarkfall = this.nvk();
            ArrayList arrayList = ner.rzj();
            this.nvk().aaa(hsc2, hsc2.mjw(), (List)arrayList);
            int n = 0;
            int n2 = 0;
            for (kdu kdu2 : arrayList) {
                if (n > 1) {
                    SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(5, n2), new SFSize(200, 20), this.nvk().awts, kdu2.axtg);
                    this.atun.aal(sFComponentText);
                    n2 += 15;
                }
                ++n;
            }
            if (n2 > 100) {
                this.atun.ddx(n2);
            }
        }
    }

    private void nwf() {
        Collection collection = this.nvk().mfz().aofz.aumq.mmo();
        int n = 0;
        for (hrv hrv2 : nle.aaa(collection, hsc.class)) {
            float f;
            float f2;
            hsc hsc2;
            if (hrv2.aobs.Type != this.atur.cib().aobs.Type || (hsc2 = (hsc)hrv2).adb(1232) != null && (hsc2.adl(1360) == null || (f2 = hsc2.adb(1232).aom()) < (f = hsc2.adb(1234).aom()))) continue;
            jgx jgx2 = new jgx(this, this.nvk(), null, new SFPoint(0, n), new SFSize(this.atuh.ovt() - 20, 20), hrv2);
            this.atuo.aal(jgx2);
            n += 23;
        }
        this.atuo.ahm(this.atuo.ovt(), n);
    }

    @Override
    public boolean cww(int n) {
        super.cww(n);
        if (this.atun != null) {
            if (this.atum.own()) {
                int n2 = Math.abs(n) * this.nvk().pac() * 5;
                int n3 = n2 * n;
                this.atun.ddv(this.atun.ovo() + n3);
                return true;
            }
        } else if (this.atuo != null) {
            int n4 = Math.abs(n) * this.nvk().pac() * 5;
            int n5 = n4 * n;
            this.atuo.ddv(this.atuo.ovo() + n5);
            return true;
        }
        return false;
    }

    private void bal(boolean bl) {
        if (this.atup != null) {
            this.atup.pti().aaa(bl, this.atuc);
        }
        if (this.atuq != null) {
            this.atuq.pti().aaa(bl, this.atue);
        }
        if (this.atls != null) {
            this.atls.pti().aaa(bl, this.atua);
        }
        if (this.atuu && this.atul != null) {
            this.atul.pvh().oua().aaa(bl, this.atuv);
            if (!bl) {
                this.atuu = false;
            }
        }
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.bal(false);
            this.Initialized = false;
        }
    }

    static /* synthetic */ SFGuiDarkfall aaa(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aab(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aac(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aad(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aae(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aaf(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aag(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aah(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aai(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aaj(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aak(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aal(jgp jgp2) {
        return jgp2.nvk();
    }

    static /* synthetic */ SFGuiDarkfall aam(jgp jgp2) {
        return jgp2.nvk();
    }
}

