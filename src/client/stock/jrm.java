// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jrm
extends kay {
    public ndk augm = new jrn(this);
    public final ndk avsa;
    SFGuiDarkfall amkp;
    private lfp avsb;
    public int aaut = -1;

    public jrm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, eag eag2, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        SFComponentText sFComponentText;
        Object object;
        this.avsa = ndk2;
        rcw rcw2 = rcw.cgw(eag2.ProductName);
        if (rcw2 == null) {
            return;
        }
        String string2 = rcw2.getResourceName();
        String string3 = rcw2.wfx();
        if (string3 != null && rcw2.wfy()) {
            boolean bl;
            object = rcq.cgq(string3);
            boolean bl2 = bl = string2.equalsIgnoreCase("r_Mount Skin Scroll") || string2.equalsIgnoreCase("r_ut_Mount Skin Scroll");
            string3 = new nmc(object != null ? ((rct)object).cljl : (bl ? "cosmetic_mount_loading" : "cosmetic_loading")).fjh();
        }
        if ((object = SFGamelogicInfo.sby().brf(string2)) == null) {
            return;
        }
        this.amkp = sFGuiDarkfall;
        this.aaut = eag2.aaut;
        hry hry2 = hry.cxk(((ngx)object).getType());
        kwz kwz2 = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(new Color(255, 255, 255)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, "name", SFPoint.ZERO, new SFSize(48, 48), hry2.fja());
        this.aal(kvo2);
        kvo2.abk(new SFPoint(5, sFSize.sjs().H - kvo2.ovu() / 2));
        kvo kvo3 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.ovt(), 1), new nkh(4, 4, "gui/border/white_border.dds", false, false));
        this.aal(kvo3);
        kvo3.abw(sjj.cwbu);
        kvo kvo4 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, this.ovu() - 1), new SFSize(this.ovt(), 1), new nkh(4, 4, "gui/border/white_border.dds", false, false));
        this.aal(kvo4);
        kvo4.abw(sjj.cwbu);
        String string4 = hry2.miq().fjh();
        int n = kvo2.ovn() + kvo2.ovt() + 10;
        int n2 = 160;
        if (string3 != null) {
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 6), new SFSize(n2, 20), kwz2, string4);
            this.aal(sFComponentText);
            kwz kwz3 = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(new Color(230, 200, 120)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
            SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 28), new SFSize(n2, this.ovu() - 32), kwz3, string3);
            this.aal(sFComponentText2);
        } else {
            sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(n2, this.ovu()), kwz2, string4);
            this.aal(sFComponentText);
        }
        sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n + n2 + 5, 0), new SFSize(42, this.ovu()), kwz2, "x " + eag2.gjm);
        this.aal(sFComponentText);
        this.avsb = new lfp((kbr)sFGuiDarkfall, "button", SFPoint.ZERO, new SFSize(65, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Receive");
        this.avsb.abk(new SFPoint(this.ovt() - 80, sFSize.sjs().H - this.avsb.ovu() / 2));
        this.avsb.pti().aaa(true, this.augm);
        this.aal(this.avsb);
        this.avsb.bga(rep.wmp());
    }
}

