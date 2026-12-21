// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jer
extends jgg {
    private kvo atnr;
    private hry atnp;
    private boolean atnt = false;
    private String atnw = nfb.brlf.fjh();

    public jer(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hry hry2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.axgw = true;
        this.atnp = hry2;
        this.atnr = new kvo((kbr)this.amkp, null, new SFPoint(20, 0), new SFSize(280, 32), new nkh(64, 32, "gui/button/row/middle.dds", true, true));
        this.aal(this.atnr);
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(this.atnr.ovn(), 0), new SFSize(32, 32), this.atnp.fja());
        this.aal(kvo2);
        int n = jer.eqp(hry2.Type);
        SFComponentText sFComponentText = new SFComponentText(this.amkp, null, new SFPoint(kvo2.ovn() + kvo2.ovt() + 10, 8), new SFSize(n > 0 ? 196 : 270, 20), sFGuiDarkfall.awtt, hry2.miq().fjh());
        this.aal(sFComponentText);
        if (n > 0) {
            SFComponentText sFComponentText2 = new SFComponentText(this.amkp, null, new SFPoint(this.atnr.ovn() + this.atnr.ovt() - 36, 8), new SFSize(32, 20), sFGuiDarkfall.awtt, "T" + n);
            this.aal(sFComponentText2);
        }
    }

    public static int eqp(int n) {
        deh deh2 = dhc.eqn(n);
        if (deh2 == null) {
            return 0;
        }
        return Math.min(dhc.eqp(deh2.getResourceType()), 8);
    }

    @Override
    public void lzu() {
        super.lzu();
        ArrayList arrayList = ner.rzj();
        this.nvk().aaa(null, this.atnp, (List)arrayList);
        this.amkp.aaa(this.atnp.fja(), arrayList);
    }

    @Override
    public void mug() {
        super.mug();
        if (!this.atnt) {
            this.atnr.abw(sjj.cwcm);
        }
    }

    @Override
    public void muh() {
        super.muh();
        if (!this.atnt) {
            this.atnr.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    @Override
    public void lyq() {
        super.lyq();
        this.nge();
    }

    @Override
    public void lyr() {
    }

    @Override
    public void lzj() {
        ljb ljb2 = new ljb(this.amkp);
        ljb2.aaa("View Market Details", new jes(this));
        ljb2.pzv();
    }

    public boolean bdm(boolean bl) {
        if (bl) {
            if (!this.atnt) {
                this.atnt = true;
                this.atnr.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
                return true;
            }
        } else if (this.atnt) {
            this.atnt = false;
            this.atnr.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
            return true;
        }
        return false;
    }

    void nge() {
        if (this.bdm(true)) {
            jfu jfu2 = this.nvk().antn.atts.atmv;
            jfu2.atqn.atpj.bdy(this.atnw);
            jfu2.atqo.atpj.bdy(this.atnw);
            this.nvk().antn.aab(this);
        }
        this.nvk().mfz().aoft.dcu(this.atnp.Type);
    }

    public String fsk() {
        return this.atnp.miq().fjh();
    }

    public String nue() {
        return this.atnp.mip();
    }

    public hry nuf() {
        return this.atnp;
    }
}

