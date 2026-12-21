// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class jgw
extends kay {
    hsc hio;
    boolean atvc;
    final /* synthetic */ jgp atvd;

    public jgw(jgp jgp2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, boolean bl) {
        this.atvd = jgp2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.hio = this.atvd.atur.cib();
        this.atvc = bl;
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(44, 44), new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/paperdoll/placeholder_64x64_2.dds", true, true));
        this.aal(kvo2);
        kvo kvo3 = new kvo(this.axfv, null, new SFPoint(2, 2), new SFSize(40, 40), jgp2.atur.cib().mjw().fja());
        this.aal(kvo3);
        SFMarketConstants cfr_ignored_0 = jgp2.attv;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(50, 8), new SFSize(350, 30), SFMarketConstants.exl, jgp2.atur.cib().mjw().miq().fjh());
        this.aal(sFComponentText);
        kvo kvo4 = new kvo(this.axfv, null, new SFPoint(0, 45), new SFSize(sFSize.W, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
        this.aal(kvo4);
        kvo4.abw(sjj.cwbu);
    }

    @Override
    public void lzu() {
        super.lzu();
        if (this.atvc) {
            ArrayList arrayList = ner.rzj();
            jgp.aaj(this.atvd).aaa(this.hio, this.hio.mjw(), (List)arrayList);
            this.axfv.aaa(this.hio.mjw().fja(), arrayList);
        }
    }
}

