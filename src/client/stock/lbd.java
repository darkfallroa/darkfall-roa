// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lbd
extends kay {
    final kwy bbdw = new kwz(new kbp("Arial", 10, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private SFGuiDarkfall anzq;
    private kvo axvz;
    private kvo ayux;
    private kgb ayuy;

    public lbd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.anzq = sFGuiDarkfall;
        this.ayux = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.ayux);
        this.ayux.abw(sjj.cwcx);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, 7), new SFSize(65, 30), this.bbdw, nfb.bryu.fjh());
        this.aal(sFComponentText);
        this.ayuy = new kgb(sFGuiDarkfall, "role filter component", new SFPoint(sFComponentText.ovn() + sFComponentText.ovt(), 5), new SFSize(250, 30));
        this.aal(this.ayuy);
        this.axvz = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, sFSize.H - 1), new SFSize(sFSize.W, 1), sFGuiDarkfall.annr.awhl);
        this.aal(this.axvz);
        this.axvz.abw(sjj.cwbu);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.ayux.aak(this.ovl());
        this.axvz.ddw(this.ovt());
    }

    public ndi pen() {
        return this.ayuy.pen();
    }

    public String getText() {
        return this.ayuy.getText();
    }

    public void setText(String string) {
        this.ayuy.setText(string);
    }
}

