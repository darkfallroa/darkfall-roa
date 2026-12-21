// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jja
extends jgg {
    private static kvo atvq;
    private azu hiu;
    private SFComponentText aqxe;
    private SFComponentText augc;
    private SFComponentText augd;
    private SFComponentText auge;
    private leg atwg;
    private List atwc = ner.rzj();
    private final lev augf;
    private final laz augg;
    protected jgz atwk;
    private final lfr augh;
    private boolean Initialized;
    private final ndk augi = new jjb(this);
    private final ndk augj = new jjc(this);

    public jja(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(0, 5), new SFSize(this.ovt() - 10, this.ovu() - 10), "");
        this.aal(jeo2);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(5, 5), new SFSize(44, 44), new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/paperdoll/placeholder_64x64_2.dds", true, true));
        jeo2.aal(kvo2);
        atvq = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(6, 6), new SFSize(41, 41), new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/global_market/market_noitem.dds", true, true));
        jeo2.aal(atvq);
        this.aqxe = new SFComponentText(sFGuiDarkfall, null, new SFPoint(55, 12), new SFSize(350, 30), SFMarketConstants.exl, nfb.brld.fjh());
        jeo2.aal(this.aqxe);
        kvo kvo3 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, 50), new SFSize(jeo2.ovt() - 8, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
        jeo2.aal(kvo3);
        kvo3.abw(sjj.cwbu);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 65), new SFSize(65, 20), sFGuiDarkfall.awtt, nfb.brle.fjh());
        this.aal(sFComponentText);
        this.augc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(70, 65), new SFSize(130, 20), sFGuiDarkfall.awtt, "");
        this.aal(this.augc);
        SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 80), new SFSize(100, 30), SFMarketConstants.exk, nfb.brpe.fjh());
        jeo2.aal(sFComponentText2);
        this.augd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(67, 80), new SFSize(120, 30), SFMarketConstants.exk, "");
        jeo2.aal(this.augd);
        SFComponentText sFComponentText3 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 105), new SFSize(100, 30), SFMarketConstants.exk, nfb.brmr.fjh());
        jeo2.aal(sFComponentText3);
        this.atwg = new leg(sFGuiDarkfall, null, new SFPoint(64, 110), new SFSize(120, 31), sFGuiDarkfall.axbz, 0.01, 1.0E9, 1.0, 2, 1.0);
        jeo2.aal(this.atwg);
        SFComponentText sFComponentText4 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 130), new SFSize(100, 30), SFMarketConstants.exk, nfb.brpf.fjh());
        jeo2.aal(sFComponentText4);
        this.auge = new SFComponentText(sFGuiDarkfall, null, new SFPoint(64, 130), new SFSize(100, 30), SFMarketConstants.exf, "");
        jeo2.aal(this.auge);
        jeo jeo3 = new jeo(sFGuiDarkfall, null, new SFPoint(200, kvo3.ovo() + kvo3.ovu() + 5), new SFSize(jeo2.ovt() - 205, jeo2.ovu() - kvo3.ovo() - 60), "");
        jeo2.aal(jeo3);
        this.augf = new lev((kbr)sFGuiDarkfall, null, new SFPoint(4, 3), new SFSize(jeo3.ovt() - 8, jeo3.ovu() - 6), sFGuiDarkfall.cwfd);
        lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.augg = new laz(sFGuiDarkfall, null, new SFPoint(2, 2), new SFSize(this.augf.ovt() - 30, 100), lbb2);
        this.augf.pvk().ouf().aaa(this.augg);
        jeo3.aal(this.augf);
        kvo kvo4 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, jeo2.ovu() - 50), new SFSize(jeo2.ovt() - 8, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
        jeo2.aal(kvo4);
        kvo4.abw(sjj.cwbu);
        this.augh = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() / 2 - 60, this.ovu() - 45), new SFSize(120, 32), SFControlButton$Mode.Click, this.nvk().awyx, nfb.broh.fjh());
        this.aal(this.augh);
        this.augh.bga(true);
        this.augh.pvu();
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
    }

    public void aab(azu azu2) {
        if (azu2 == null) {
            return;
        }
        this.hiu = azu2;
        this.nwe();
        this.aqxe.bdx(azu2.cib().mia().fjh());
        atvq.aag(azu2.cib().aobs.fja());
        this.augc.bdx(this.abp(azu2.him));
        this.augd.bdx(String.valueOf(azu2.gjm));
        this.atwg.pvh().ahg(Double.valueOf(azu2.hil));
    }

    @Override
    public boolean cww(int n) {
        if (this.augf.own()) {
            int n2 = Math.abs(n) * this.nvk().pac() * 15;
            int n3 = n2 * n;
            this.augg.ddv(this.augg.ovo() + n3);
        }
        return true;
    }

    void nxw() {
        BigDecimal bigDecimal = BigDecimal.valueOf(this.atwg.pvh().oub());
        if (!this.nvk().mfz().aofz.bca("10.0")) {
            this.amkp.mfz().aaa(new nlg[]{new nly("You don't have enough gold to adjust this item!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return;
        }
        this.hiu.hil = bigDecimal.toString();
        this.nvk().mfz().aoft.aaa(this.hiu, bigDecimal.toString());
        this.nyb();
    }

    private void nwe() {
        if (this.augg != null && this.hiu != null) {
            Object object2;
            if (this.atwc.size() > 0) {
                for (Object object2 : this.atwc) {
                    if (object2 == null) continue;
                    ((SFComponent)object2).ous();
                }
                this.atwc.clear();
            }
            hsc hsc2 = this.hiu.cib();
            object2 = this.nvk();
            ArrayList arrayList = ner.rzj();
            if (hsc2 == null) {
                return;
            }
            this.nvk().aaa(hsc2, hsc2.mjw(), (List)arrayList);
            int n = 0;
            int n2 = 0;
            for (kdu kdu2 : arrayList) {
                String string = kdu2.axtg;
                if (n > 1) {
                    if (n < 3 && kdu2.axtg.length() < 2 || kdu2.axtg.contains("Weight:")) continue;
                    int n3 = Math.max(50, this.augg.ovt() - 10);
                    SFComponentText sFComponentText = new SFComponentText((kbr)object2, null, new SFPoint(5, n2), new SFSize(n3, 400), this.nvk().awts, string);
                    int n4 = Math.max(15, sFComponentText.pqq());
                    int n5 = Math.max(1, sFComponentText.pqn()) * n4;
                    sFComponentText.ddx(n5 + 2);
                    this.augg.aal(sFComponentText);
                    this.atwc.add(sFComponentText);
                    n2 += Math.max(15, n5);
                }
                ++n;
            }
            if (n2 > 100) {
                this.augg.ddx(n2);
            }
        }
    }

    private void nyb() {
        this.hiu = null;
        this.aqxe.bdx(nfb.brld.fjh());
        atvq.aag(new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/paperdoll/placeholder_64x64_2.dds", true, true));
        this.augc.bdx("");
        this.augd.bdx("");
        this.atwg.pvh().ahg(1.0);
        this.auge.bdx("");
        if (this.atwc.size() > 0) {
            for (SFComponentText sFComponentText : this.atwc) {
                if (sFComponentText == null) continue;
                sFComponentText.ous();
            }
            this.atwc.clear();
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

    protected void bal(boolean bl) {
        this.atwg.pvh().oua().aaa(bl, this.augj);
        this.augh.pti().aaa(bl, this.augi);
    }

    void nwg() {
        BigDecimal bigDecimal = BigDecimal.valueOf(this.atwg.pvh().oub());
        BigDecimal bigDecimal2 = new BigDecimal(this.hiu.hil);
        BigDecimal bigDecimal3 = new BigDecimal("0");
        boolean bl = true;
        if (bigDecimal.compareTo(bigDecimal2) == 0) {
            return;
        }
        if (bigDecimal.compareTo(bigDecimal2) > 0) {
            bigDecimal3 = bigDecimal.subtract(bigDecimal2).multiply(SFMarketConstants.exw).multiply(new BigDecimal(this.hiu.gjm));
            if (bigDecimal3.compareTo(new BigDecimal("10")) < 0) {
                bigDecimal3 = new BigDecimal("10");
            }
            if (this.hiu.cie() == 1) {
                bigDecimal3.add(bigDecimal.subtract(bigDecimal2).multiply(new BigDecimal(this.hiu.gjm)));
            }
            bl = false;
        } else if (bigDecimal.compareTo(bigDecimal2) < 0) {
            bigDecimal3 = new BigDecimal("100");
            bl = false;
        }
        this.augh.bga(bl);
        if (!bl) {
            this.augh.bga(!this.nvk().mfz().aofz.bca(bigDecimal3.toString()));
        }
        this.auge.bdx(SFMarketConstants.aab(bigDecimal3));
    }
}

