// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyd
extends kay {
    kvo arjc;
    SFComponentText asrr;
    SFComponentText asrs;
    SFComponentText asrt;

    public iyd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hry hry2, int n, int n2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.arjc = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(10, 0), new SFSize(32, 32), nkh.btxu);
        this.aal(this.arjc);
        this.asrr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(45, 0), new SFSize(175, 32), sFGuiDarkfall.awul, "");
        this.aal(this.asrr);
        this.asrs = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFSize.W - 75, 0), new SFSize(75, 32), sFGuiDarkfall.awum, "");
        this.aal(this.asrs);
    }
}

