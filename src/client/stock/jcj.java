// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentFlexList;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentFlexList$CROSS_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentFlexList$MAIN_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentFlexList$ORIENTATION;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jcj
extends kay {
    private static final nki athz = new nki(16, 16, "gui/button/tree_expand_normal.dds", "gui/button/tree_expand_pressed.dds");
    private final kkv atia;
    private final int atib = 16;
    final int atic;
    private final kay atid;
    private final SFComponentText atie;
    private final lev atif;
    final laz atig;
    private final SFComponentFlexList atih;
    private final SFControlButton atii;
    private final ndk atij = new jck(this);
    private final ndq atik = new jcl(this);

    public jcj(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, brf brf2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atic = brf2.cav();
        this.atia = sFGuiDarkfall.awyn;
        this.aaa(this.atia);
        this.atid = new kay(sFGuiDarkfall, null, new SFPoint(this.atia.pim(), this.atia.pin()), new SFSize(this.ovt() - this.atia.piv(), 36));
        this.aal(this.atid);
        this.atid.aaa(new SFColorRGBA(62, 42, 0, 80), sFGuiDarkfall.annr.awhl);
        boolean bl = this.atic == 1;
        this.atie = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 0), this.atid.ovl().dyd(16), new kwz(sFGuiDarkfall.awtk.awiq, bl ? jze.awkw : jze.awku, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true), brf2.getName());
        this.atid.aal(this.atie);
        this.atii = new lft((kbr)sFGuiDarkfall, null, new SFPoint(this.atid.ovt() - 32, (this.atid.ovu() - 16) / 2), new SFSize(16, 16), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, athz);
        this.atid.aal(this.atii);
        int n = this.atid.ovu() + 4;
        this.atif = new lev(sFGuiDarkfall, null, new SFPoint(this.atia.pim(), n), new SFSize(this.ovt() - this.atia.piv(), this.ovu() - n), sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Always);
        this.atig = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.atif.ovt() - 25, 25), sFGuiDarkfall.axac);
        this.atif.pvk().ouf().aaa(this.atig);
        this.atih = new SFComponentFlexList(sFGuiDarkfall, null, SFPoint.ZERO, this.atig.ovl(), SFComponentFlexList$CROSS_AXIS_RESIZE_MODE.RESIZE_CHILDREN_ON_CROSS_AXIS, SFComponentFlexList$MAIN_AXIS_RESIZE_MODE.RESIZE_TO_FIT_ALL_CHILDREN, SFComponentFlexList$ORIENTATION.VERTICAL);
        this.atih.der(1);
        this.atih.abt(new SFColorRGBA(42, 42, 42, 125));
        this.atih.abu(null);
        this.atig.aal(this.atih);
        this.aal(this.atif);
    }

    public int cav() {
        return this.atic;
    }

    public void aaa(jch jch2, boolean bl) {
        this.atih.aac(jch2, bl);
    }

    public void aaa(jch jch2) {
        this.atih.aag(jch2);
    }

    public void setName(String string) {
        this.atie.bdx(string);
    }

    public void alx(int n) {
    }

    public void alw(int n) {
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.atii.pti().aaa(bl, this.atij);
        this.atih.peg().aaa(bl, this.atik);
    }

    public void nst() {
        this.atii.bga(false);
    }

    public void nsu() {
        this.atii.bga(true);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.atid.ddw(this.ovt() - this.atia.piv());
        this.atie.ddw(this.atid.ovt() - 32);
        this.atif.ddw(this.ovt() - this.atia.piv());
        this.atig.ddw(this.atif.ovt() - 25);
        this.atih.ddw(this.atig.ovt());
        this.atii.ddu(this.atie.ovt() + 8);
    }
}

