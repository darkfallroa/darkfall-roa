// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kkc
extends kay {
    private SFGuiDarkfall anzq;
    private kgb ayuy;

    public kkc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nfb.cgnw);
    }

    public kkc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.anzq = sFGuiDarkfall;
        this.ayuy = new kgb(sFGuiDarkfall, "role filter component", new SFPoint(0, 5), new SFSize(200, 30));
        this.ayuy.aaj(nlg2);
        this.aal(this.ayuy);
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

