// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.Date;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hxw
extends kay {
    private final ndk apaw;
    private SFGuiDarkfall amkp;
    private int bgp;
    private long bgq = 0L;
    kvo apax;
    kvo apay;
    SFComponentText apaz;
    SFComponentText apba;
    afh apbb;

    hxw(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, afh afh2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.apaw = ndk2;
        if (afh2 == null) {
            return;
        }
        this.amkp = sFGuiDarkfall;
        this.apbb = afh2;
        kwz kwz2 = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(new Color(255, 255, 255)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.apax = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, new nkh(4, 4, "gui/border/frame_narrow_captionless/n.dds", false, false));
        this.aal(this.apax);
        this.apax.abw(sjj.cwbu);
        this.apay = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, new nkh(4, 4, "gui/border/frame_narrow_captionless/s.dds", false, false));
        this.aal(this.apay);
        this.apay.abw(sjj.cwbu);
        this.apaz = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "");
        this.aal(this.apaz);
        this.apba = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "");
        this.aal(this.apba);
        this.mrg();
    }

    @Override
    public void lzw() {
        this.mrg();
        super.lzw();
    }

    private void mrg() {
        this.apax.ahm(this.ovt(), 1);
        this.apax.abk(SFPoint.ZERO);
        int n = 100;
        if (this.apbb.ahu.length() > 100) {
            n = (this.apbb.ahu.length() + 99) / 100 * 50;
        }
        this.apaz.ahm(this.ovt() / 5, n / 2);
        this.apaz.ahl(0, 0);
        this.apaz.bdx(new Date(this.apbb.bgq).toLocaleString());
        this.apba.ahm(this.ovt() / 10 * 7, n / 2);
        this.apba.ahl(this.apaz.ovn() + this.apaz.ovt() + 10, 0);
        this.apba.bdx(this.apbb.ahu);
        this.apay.ahm(this.ovt(), 1);
        this.apay.ahl(0, this.apba.ovu() + 2);
    }
}

