// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lbc
extends kay {
    final kwy bbdv = new kwz(new kbp("Arial", 10, 800, false), SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private SFGuiDarkfall anzq;
    private kvo axvz;
    private kvo ayux;
    private kgb ayuy;

    public lbc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.anzq = sFGuiDarkfall;
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, 7), new SFSize(45, 30), sFGuiDarkfall.awug, nfb.brpn.fjh());
        this.aal(sFComponentText);
        this.ayuy = new kgb(sFGuiDarkfall, "role filter component", new SFPoint(sFComponentText.ovn() + sFComponentText.ovt(), 5), new SFSize(125, 30));
        this.aal(this.ayuy);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.ayux.aak(this.ovl());
        this.axvz.ddw(this.ovt());
    }

    public ndi psp() {
        return this.ayuy.pen();
    }

    public String getText() {
        return this.ayuy.getText();
    }

    public void setText(String string) {
        this.ayuy.setText(string);
    }
}

