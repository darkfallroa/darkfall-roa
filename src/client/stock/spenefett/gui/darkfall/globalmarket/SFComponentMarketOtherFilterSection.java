// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.globalmarket;

import java.math.BigDecimal;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.globalmarket.SFComponentMarketOtherFilterSection$TileOption;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentMarketOtherFilterSection
extends jgg {
    private leg atrq;
    private leg atrr;
    private leg atrs;
    private leg atrt;
    private kxb atru;
    private SFComponentText atrv;
    private ldc atrw;
    private final lez cvgf;
    public boolean cvgg;
    public final Map atrx = ner.rzk();
    private final lfp atry;
    private final lfp atrz;
    private final lfp atsa;
    public String eyr;
    private boolean Initialized;
    private final ndk atsb = new jgb(this);
    private final ndk atsc = new jgc(this);
    private final ndk atsd = new jgd(this);
    private final ndk atse = new jge(this);
    private final ndk cvgh = new sfr(this);

    public SFComponentMarketOtherFilterSection(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 7), new SFSize(65, 20), sFGuiDarkfall.awtt, nfb.brlt.fjh());
        this.aal(sFComponentText);
        this.atrw = this.aaa(SFComponentMarketOtherFilterSection$TileOption.All, new SFPoint(98, 5), new SFSize(200, 22));
        SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 35), new SFSize(86, 20), sFGuiDarkfall.awtt, nfb.brls.fjh());
        this.aal(sFComponentText2);
        this.atrq = new leg(this.amkp, null, new SFPoint(98, 32), new SFSize(120, 31), sFGuiDarkfall.axbz, 0.0, 1.0E9, 0.0, 2, 0.01);
        this.aal(this.atrq);
        SFComponentText sFComponentText3 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(225, 35), new SFSize(30, 20), sFGuiDarkfall.awtt, nfb.brlr.fjh());
        this.aal(sFComponentText3);
        this.atrr = new leg(this.amkp, null, new SFPoint(255, 32), new SFSize(120, 31), sFGuiDarkfall.axbz, 0.0, 1.0E9, 0.0, 2, 0.01);
        this.aal(this.atrr);
        SFComponentText sFComponentText4 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 63), new SFSize(86, 20), sFGuiDarkfall.awtt, nfb.brlq.fjh());
        this.aal(sFComponentText4);
        this.atrs = new leg(this.amkp, null, new SFPoint(98, 61), new SFSize(120, 31), sFGuiDarkfall.axbz, 1.0, 1.0E9, 1.0, 0, 1.0);
        this.aal(this.atrs);
        SFComponentText sFComponentText5 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 95), new SFSize(86, 20), sFGuiDarkfall.awtt, nfb.brlp.fjh());
        this.aal(sFComponentText5);
        this.atrt = new leg(this.amkp, null, new SFPoint(98, 92), new SFSize(120, 31), sFGuiDarkfall.axbz, 1.0, 100.0, 1.0, 0, 1.0);
        this.aal(this.atrt);
        this.atrv = new SFComponentText(sFGuiDarkfall, null, new SFPoint(115, 97), new SFSize(9, 20), sFGuiDarkfall.awtt, "%");
        this.aal(this.atrv);
        SFComponentText sFComponentText6 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 129), new SFSize(65, 20), sFGuiDarkfall.awtt, nfb.brpc.fjh());
        this.aal(sFComponentText6);
        jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(85, 124), new SFSize(300, 30), null);
        this.aal(jeo2);
        this.atru = new kxb(this.amkp, null, new SFPoint(5, 8), new SFSize(220, 28), sFGuiDarkfall.awze, 32, 220);
        jeo2.aal(this.atru);
        this.cvgf = new lez((kbr)sFGuiDarkfall, null, new SFPoint(10, 160), new SFSize(250, 20), sFGuiDarkfall.awys, nfb.cxsy.fjh(), new kdu(sFGuiDarkfall.axbq, nfb.cxsz.fjh()));
        this.aal(this.cvgf);
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(0, this.ovu() - 50), new SFSize(400, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
        this.aal(kvo2);
        kvo2.abw(sjj.cwbu);
        this.atry = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(35, this.ovu() - 35), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brlo.fjh());
        this.aal(this.atry);
        this.atrz = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.atry.ovt() + this.atry.ovn() + 10, this.ovu() - 35), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brln.fjh());
        this.aal(this.atrz);
        this.atsa = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.atrz.ovt() + this.atrz.ovn() + 10, this.ovu() - 35), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brlm.fjh());
        this.aal(this.atsa);
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
    }

    private ldc aaa(SFComponentMarketOtherFilterSection$TileOption sFComponentMarketOtherFilterSection$TileOption, SFPoint sFPoint, SFSize sFSize) {
        ldc ldc2 = new ldc(this.amkp, null, sFPoint, sFSize, this.nvk().axcm, this.nvk().axci, 180, new jgf(this, sFComponentMarketOtherFilterSection$TileOption));
        for (SFComponentMarketOtherFilterSection$TileOption sFComponentMarketOtherFilterSection$TileOption2 : SFComponentMarketOtherFilterSection$TileOption.VALUES) {
            ldc2.bbll.bef(sFComponentMarketOtherFilterSection$TileOption2.atsl);
        }
        ldc2.bbks.dem(sFComponentMarketOtherFilterSection$TileOption.ordinal());
        this.aal(ldc2);
        this.atrx.put(sFComponentMarketOtherFilterSection$TileOption, ldc2);
        return ldc2;
    }

    public void nve() {
        this.atrq.pvh().ahg(0.0);
        this.atrr.pvh().ahg(0.0);
        this.atrs.pvh().ahg(1.0);
        this.atrt.pvh().ahg(1.0);
        this.atru.barz.bao("");
        this.atrw.bbks.dem(0);
        this.bzx(false);
    }

    public void bzx(boolean bl) {
        boolean bl2 = this.cvgg != bl;
        this.cvgg = bl;
        this.cvgf.bgn(this.cvgg);
        this.nvk().mfz().aoft.caa(this.cvgg);
        if (bl2) {
            this.nvk().antn.nvx();
        }
    }

    public void nvf() {
        this.nvk().antn.aaa(BigDecimal.valueOf(this.atrq.pvh().oub()), BigDecimal.valueOf(this.atrr.pvh().oub()), (int)this.atrs.pvh().oub(), (float)this.atrt.pvh().oub(), this.atru.barz.mvl(), this.eyr);
        this.nvk().antn.nvx();
    }

    public void nvg() {
        this.cvgg = false;
        this.cvgf.bgn(false);
        this.nvk().mfz().aoft.caa(false);
        this.nvk().antn.nvw();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.bal(false);
            this.Initialized = false;
        }
    }

    public void nvh() {
        int n = (int)this.atrt.pvh().oub();
        if (n < 10) {
            this.atrv.abk(new SFPoint(115, this.atrv.ovo()));
        } else if (n < 100) {
            this.atrv.abk(new SFPoint(122, this.atrv.ovo()));
        } else {
            this.atrv.abk(new SFPoint(129, this.atrv.ovo()));
        }
    }

    private void bal(boolean bl) {
        this.atry.pti().aaa(bl, this.atsb);
        this.atrz.pti().aaa(bl, this.atsd);
        this.atsa.pti().aaa(bl, this.atsc);
        this.atrt.pvh().oua().aaa(bl, this.atse);
        this.cvgf.pti().aaa(bl, this.cvgh);
    }
}

