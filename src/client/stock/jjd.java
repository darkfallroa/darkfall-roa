// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.math.BigDecimal;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jjd
extends kay {
    public ndk augm = new jje(this);
    private nkh augn = new nkh(64, 64, "gui/background/coins.dds", true, true);
    private azv augo;
    private SFGuiDarkfall amkp;

    public jjd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, azv azv2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        Object object;
        this.amkp = sFGuiDarkfall;
        this.augo = azv2;
        boolean bl = azv2.hip == 0;
        ngx ngx2 = SFGamelogicInfo.sby().dxj(azv2.hiu.ResourceType);
        if (ngx2 == null) {
            return;
        }
        hry hry2 = hry.cxk(ngx2.getType());
        kwz kwz2 = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(new Color(255, 0, 0)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        Color color = new Color(0, 189, 232);
        Color color2 = new Color(30, 232, 78);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(color);
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(color2);
        SFColorRGBA sFColorRGBA3 = new SFColorRGBA(new Color(255, 255, 255));
        kwz kwz3 = new kwz(new kbp("Arial", 10, 800, false), sFColorRGBA3, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        kwz kwz4 = new kwz(new kbp("Arial", 9, 800, false), sFColorRGBA3, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        kwz kwz5 = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(new Color(255, 0, 0)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        kwz kwz6 = new kwz(new kbp("Arial", 10, 800, false), sFColorRGBA3, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, true);
        kwz kwz7 = new kwz(new kbp("Arial", 10, 800, false), sFColorRGBA3, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, true);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, "name", SFPoint.ZERO, sFSize, this.amkp.annr.awmh);
        this.aal(kvo2);
        kvo2.abw(new SFColorRGBA(bl ? sFColorRGBA2 : sFColorRGBA));
        nkh nkh2 = bl ? this.augn : hry2.fja();
        kvo kvo3 = new kvo((kbr)sFGuiDarkfall, "name", new SFPoint(12, 0), new SFSize(32, 32), nkh2);
        this.aal(kvo3);
        kvo3.abk(new SFPoint(5, sFSize.sjs().H - kvo3.ovu() / 2));
        kvo kvo4 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.ovt(), 1), new nkh(4, 4, "gui/border/white_border.dds", false, false));
        this.aal(kvo4);
        kvo4.abw(sjj.cwbu);
        kvo kvo5 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, this.ovu() - 1), new SFSize(this.ovt(), 1), new nkh(4, 4, "gui/border/white_border.dds", false, false));
        this.aal(kvo5);
        kvo5.abw(sjj.cwbu);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(kvo3.ovn() + kvo3.ovt() + 12, 4), new SFSize(250, 20), kwz3, nfb.brnv.aad(new nls(azv2.ID)).fjh());
        this.aal(sFComponentText);
        if (bl) {
            object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(kvo3.ovn() + kvo3.ovt() + 12, 4), new SFSize(250, 20), kwz4, nfb.brnw.aad(new nls(azv2.gjm), new nly(hry2.miq().fjh())).fjh());
            ((SFComponent)object).abk(new SFPoint(sFSize.sjr().W - ((SFComponent)object).ovt() / 2, sFSize.sjs().H - ((SFComponent)object).ovu() / 2));
            this.aal((SFComponent)object);
        }
        object = new BigDecimal(azv2.hiu.hil);
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, "button", SFPoint.ZERO, new SFSize(65, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brnx.fjh());
        lfp2.abk(new SFPoint(this.ovt() - 120, sFSize.sjs().H - lfp2.ovu() / 2));
        lfp2.pti().aaa(true, this.augm);
        this.aal(lfp2);
        if (bl) {
            BigDecimal bigDecimal = ((BigDecimal)object).multiply(new BigDecimal(azv2.gjm));
            BigDecimal bigDecimal2 = bigDecimal.multiply(SFMarketConstants.exw);
            String string2 = nfb.brob.aad(new nly(SFMarketConstants.aab(bigDecimal2))).fjh();
            SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFComponentText.ovn(), 26), new SFSize(200, 20), kwz5, string2);
            this.aal(sFComponentText2);
            SFComponentText sFComponentText3 = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(250, 20), kwz6, nfb.brbv.aad(new nly(SFMarketConstants.aab(bigDecimal.subtract(bigDecimal2)))).fjh());
            sFComponentText3.abk(new SFPoint(this.ovt() - 400, 4));
            this.aal(sFComponentText3);
        } else {
            SFComponentText sFComponentText4 = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(250, 20), kwz7, nfb.brny.aad(new nls(azv2.gjm), hry2.miq()).fjh());
            sFComponentText4.abk(new SFPoint(this.ovt() - 400, 4));
            this.aal(sFComponentText4);
            BigDecimal bigDecimal = ((BigDecimal)object).multiply(new BigDecimal(azv2.gjm));
            BigDecimal bigDecimal3 = SFMarketConstants.aaa(this.amkp.mfz().aofz.obb(), azv2.hiu.hii, bigDecimal);
            String string3 = nfb.broa.aad(new nly(SFMarketConstants.aab(bigDecimal3))).fjh();
            SFComponentText sFComponentText5 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFComponentText.ovn(), 26), new SFSize(200, 20), kwz5, string3);
            this.aal(sFComponentText5);
            if (!this.amkp.mfz().aofz.bca(bigDecimal3.toString())) {
                lfp2.bga(true);
                lfp2.setText("!");
                kvo kvo6 = new kvo((kbr)sFGuiDarkfall, "name", SFPoint.ZERO, sFSize, this.amkp.annr.awmg);
                this.aal(kvo6);
                kvo6.abw(new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.5f));
                SFComponentText sFComponentText6 = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.ovt(), this.ovu()), kwz2, nfb.brnz.fjh());
                this.aal(sFComponentText6);
            }
        }
    }

    void nyc() {
        this.amkp.mfz().aoft.dct(this.augo.ID);
    }
}

