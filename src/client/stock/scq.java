// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class scq
extends SFControlButton {
    public static final int cukn = 96;
    public static final int cuko = 118;
    public static final int cukp = 80;
    public static final int cukq = 18;
    public static final int cukr = 6;
    private static final SFColorRGBA cuks = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private static final SFColorRGBA cukt = new SFColorRGBA(0.07f, 0.07f, 0.09f, 1.0f);
    private static final SFColorRGBA cuku = sjj.cwck;
    private final String cukv;
    private final kvo cukw;
    private final kvo cukx;
    private final SFComponentText cuky;

    public scq(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, String string2, nkh nkh2, String string3, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(96, 118), SFControlButton$Mode.Click, sFGuiDarkfall.awyr);
        this.cukv = string2;
        this.cukw = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(96, 118), sFGuiDarkfall.annr.awhl);
        this.cukw.abw(cuku);
        this.cukw.bew(true);
        this.aal(this.cukw);
        this.cukx = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(8, 6), new SFSize(80, 80), nkh2 == null ? nkh.btxu : nkh2);
        this.cukx.abw(bl ? cuks : cukt);
        this.aal(this.cukx);
        this.cuky = new SFComponentText(sFGuiDarkfall, null, new SFPoint(2, 92), new SFSize(92, 18), sFGuiDarkfall.awue, string3);
        this.aal(this.cuky);
    }

    public String yho() {
        return this.cukv;
    }

    public void aap(boolean bl) {
        this.cukw.bew(!bl);
    }
}

