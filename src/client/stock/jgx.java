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

class jgx
extends kay {
    final hsc atve;
    private final kvo atvf;
    private final nki atvg;
    final /* synthetic */ jgp atvh;

    public jgx(jgp jgp2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hrv hrv2) {
        this.atvh = jgp2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atvg = new nki(64, 32, "gui/button/row/middle.dds", "gui/button/matrix/middle_selected.dds", true, true);
        this.atve = (hsc)hrv2;
        this.atvf = new kvo(this.axfv, null, SFPoint.ZERO, sFSize, this.atvg.dyk(0));
        this.aal(this.atvf);
        SFComponentText sFComponentText = new SFComponentText(jgp.aak(jgp2), null, new SFPoint(5, 3), new SFSize(200, 20), jgp.aal((jgp)jgp2).awts, hrv2.mia().fjh());
        this.aal(sFComponentText);
    }

    @Override
    public void lzu() {
        super.lzu();
        ArrayList arrayList = ner.rzj();
        jgp.aam(this.atvh).aaa(this.atve, this.atve.mjw(), (List)arrayList);
        this.axfv.aaa(this.atve.mjw().fja(), arrayList);
    }

    @Override
    public void mug() {
        super.mug();
        if (this.atvh.atus != this) {
            this.atvf.abw(sjj.cwcm);
        }
    }

    @Override
    public void muh() {
        super.muh();
        if (this.atvh.atus != this) {
            this.atvf.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    @Override
    public void lyq() {
        if (this.atvh.atus != null) {
            this.atvh.atus.atvf.aag(this.atvg.dyk(0));
        }
        this.atvh.atus = this;
        this.atvh.atus.atvf.aag(this.atvg.dyk(1));
        this.atvh.atup.bga(false);
    }
}

