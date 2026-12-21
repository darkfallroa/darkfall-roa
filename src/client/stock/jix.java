// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jix
extends kay {
    private final ndk aufs;
    int hip;
    final azu auft;
    kvo atvf;
    final nki aufu;
    SFComponentText aufv;
    private ndk aufw;
    final /* synthetic */ jip aufx;

    public jix(jip jip2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, azu azu2, int n) {
        this.aufx = jip2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aufs = new jiy(this);
        this.hip = 0;
        this.aufu = new nki(64, 32, "gui/button/row/middle.dds", "gui/button/matrix/middle_selected.dds", true, true);
        this.axgw = true;
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        this.hip = n;
        this.auft = azu2;
        if (azu2 != null) {
            this.atvf = new kvo(this.axfv, null, sFPoint, sFSize, this.aufu.dyk(0));
            this.aal(this.atvf);
            kvo kvo2 = new kvo(this.axfv, null, new SFPoint(8, 4), new SFSize(32, 32), new nkh(SFPoint.ZERO, new SFSize(64, 64), "gui/paperdoll/placeholder_64x64_2.dds", true, true));
            this.aal(kvo2);
            kvo kvo3 = new kvo(this.axfv, null, new SFPoint(9, 5), new SFSize(32, 32), azu2.cib().mjw().fja());
            this.aal(kvo3);
            SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(46, 4), new SFSize(280, 20), sFGuiDarkfall.awtt, azu2.cib().mia().fjh());
            this.aal(sFComponentText);
            SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(330, 4), new SFSize(250, 20), SFMarketConstants.exj, this.cqp(azu2.hii));
            this.aal(sFComponentText2);
            SFComponentText sFComponentText3 = new SFComponentText(this.axfv, null, new SFPoint(46, 20), new SFSize(150, 20), SFMarketConstants.exj, nfb.broe.aad(new nly(numberFormat.format(Float.parseFloat(azu2.hil)))).fjh());
            this.aal(sFComponentText3);
            sFComponentText3 = new SFComponentText(this.axfv, null, new SFPoint(170, 20), new SFSize(150, 20), SFMarketConstants.exj, nfb.brof.aad(new nls(azu2.gjm)).fjh());
            this.aal(sFComponentText3);
            String string2 = jip2.abp(azu2.him);
            if (string2.equals("")) {
                jip2.aufh = true;
                lfp lfp2 = new lfp((kbr)sFGuiDarkfall, "button", SFPoint.ZERO, new SFSize(65, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brog.fjh());
                lfp2.abk(new SFPoint(330, 21));
                lfp2.pti().aaa(true, this.aufs);
                this.aal(lfp2);
            } else {
                this.aufv = new SFComponentText(this.axfv, null, new SFPoint(330, 20), new SFSize(250, 20), SFMarketConstants.exj, "");
                this.aufw = new jiz(this, jip2, azu2);
                this.axfv.axkj.rym().aaa(true, this.aufw);
                this.aal(this.aufv);
            }
        }
    }

    private String cqp(String string) {
        String string2 = null;
        if (string != null && !string.isEmpty()) {
            string2 = (String)SFGamelogicInfo.sdw().get(string.toLowerCase());
        }
        if (string2 == null || string2.isEmpty()) {
            string2 = string != null && !string.isEmpty() ? string : nfb.ckmy.fjh();
        }
        String string3 = new nmc(qzu.cga(qzu.cfz(string))).fjh();
        return nfb.cxtf.aad(new nly(string2), new nly(string3)).fjh();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.aufw != null) {
            this.axfv.axkj.rym().aaa(false, this.aufw);
            this.aufw = null;
        }
    }

    void nya() {
        if (!this.aufx.aufh) {
            return;
        }
        ((SFGuiDarkfall)this.axfv).mfz().aoft.dcq(this.auft.ID);
    }

    @Override
    public void lzu() {
        super.lzu();
        ArrayList arrayList = ner.rzj();
        jip.aab(this.aufx).aaa(this.auft.cib(), this.auft.cib().mjw(), (List)arrayList);
        this.axfv.aaa(this.auft.cib().mjw().fja(), arrayList);
    }

    @Override
    public void muh() {
        if (this != this.aufx.aufg) {
            this.atvf.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    @Override
    public void mug() {
        if (this != this.aufx.aufg) {
            this.atvf.abw(sjj.cwcm);
        }
    }

    @Override
    public void lyq() {
        this.aufx.aaa(this);
        this.atvf.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.atvf.aag(this.aufu.dyk(1));
        this.aufx.auet.bga(false);
        this.aufx.atuq.bga(false);
        if (jip.aac(this.aufx).paf()) {
            this.aufx.nxw();
        }
        super.lyq();
    }

    @Override
    public void lyr() {
        super.lyr();
    }

    @Override
    public void lzj() {
        this.aufx.aaa(this);
        this.atvf.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.atvf.aag(this.aufu.dyk(1));
        this.aufx.auet.bga(false);
        this.aufx.atuq.bga(false);
        ljb ljb2 = new ljb(this.axfv);
        if (this.hip == 0 || this.hip == 1) {
            ljb2.aaa(nfb.broh.fjh(), this.aufx.aufj);
            ljb2.aaa(nfb.bqlh.fjh(), jip.aad(this.aufx));
        } else {
            ljb2.aaa(nfb.brog.fjh(), this.aufs);
        }
        ljb2.pzv();
        super.lzj();
    }
}

