// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sei
extends kay {
    public static final int cuzq = 6;
    public static final int cuzr = 28;
    public static final int cuzs = 40;
    public static final int cuzt = 64;
    private static final int cuzu = 16;
    private static final int cuzv = 24;
    private static final int cuzw = 6;
    private final kvo cuzx;
    private final SFComponentBorder cuzy;
    private final SFGuiDarkfall cuzz;
    private final nkh cvaa = new nkh(32, 32, "gui/hotbar_tile.dds", true, true);
    private final kay cvab;
    private final kyo cvac;
    private final kvo cvad;
    private jbe cuzf;
    private int cvae = 0;
    private final SFHideBackgroundBinding cvaf;

    public static SFSize fpq(int n) {
        return new SFSize(6 * n + 12, 24 + n + 6);
    }

    public sei(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint) {
        super(sFGuiDarkfall, string, sFPoint, sei.fpq(40));
        this.cuzz = sFGuiDarkfall;
        SFSize sFSize = sei.fpq(40);
        this.cuzx = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmg);
        this.cuzx.abw(qyi.ckbm);
        this.aal(this.cuzx);
        this.cuzy = new SFComponentBorder(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.axcr);
        this.aal(this.cuzy);
        this.cvab = new sej(this, sFGuiDarkfall, null, new SFPoint(0, 40), new SFSize(240, 16), sFGuiDarkfall);
        this.cvac = new kyo(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(240, 16), new kyp(sFGuiDarkfall.awtk.awin, sjj.cwcb, sjj.cwcb.newShiftedBy(sFGuiDarkfall.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, new SFSize(1, 1)), nfb.brsj.fjh());
        this.cvab.aal(this.cvac);
        this.cvad = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(14, 14), new nkh(32, 32, "gui/resources/question_mark.dds", true, true));
        this.cvab.aal(this.cvad);
        this.aal(this.cvab);
        this.fpr(40);
        this.cvaf = new SFHideBackgroundBinding(sFGuiDarkfall, SFDocumentOptionsGui$HideBackgroundWindow.WeaponBar).abz(this.cuzx).abz(this.cuzy).aca(this.cvab);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cvaf.bdb(true);
    }

    @Override
    public void cne() {
        this.cvaf.bdb(false);
        super.cne();
    }

    @Override
    public void lzj() {
        super.lzj();
        if (this.ovk().Y < 24) {
            this.cvaf.xrs();
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        this.cuzy.aak(this.ovl());
        qyi.aaa(this.cuzx, this.ovt(), this.ovu());
        int n = Math.min((this.ovt() - 12) / 6, this.ovu() - 24 - 6);
        n = Math.max(28, Math.min(64, n));
        if (n != this.cvae) {
            this.fpr(n);
        }
    }

    private void fpr(int n) {
        this.cvae = n;
        if (this.cuzf != null) {
            this.cuzf.ous();
        }
        this.cuzf = new jbe(this.cuzz, null, SFPoint.ZERO, 6, 1, new SFSize(n, n), this.cvaa);
        this.cuzf.ahl(6, 24);
        this.aal(this.cuzf);
        int n2 = this.cuzz.aaa((kbp)this.cuzz.awtk.awin, (String)nfb.brsj.fjh()).W + 4;
        this.cvab.ahl(10, 6);
        this.cvab.ahm(n2 + 20, 16);
        this.cvac.ahm(n2, 16);
        this.cvad.ahl(n2 + 5, 2);
    }
}

