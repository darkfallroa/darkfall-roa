// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyf
extends kay {
    private static final Color civk = new Color(58, 42, 26);
    private static final kwy civl = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(civk), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private static final kwy civm = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(civk), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    kvo arjc;
    SFComponentText asrr;
    SFComponentText asrs;

    public iyf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hry hry2, int n, int n2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.arjc = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(26, 26), nkh.btxu);
        this.aal(this.arjc);
        this.asrr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(36, 0), new SFSize(230, 26), civl, "");
        this.aal(this.asrr);
        this.asrs = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFSize.W - 80, 0), new SFSize(80, 26), civm, "");
        this.aal(this.asrs);
    }
}

