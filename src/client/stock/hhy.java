// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hhy
extends kub {
    private static final SFSize akyw = new SFSize(64, 64);
    private int akyx = 0;
    private int imn = 0;
    private final SFControlButton akyy;
    private final kys akyz;
    private final SFControlButton akza;
    private boolean Initialized;

    public static SFSize aaa(hib hib2, String string) {
        kyt kyt2 = hib2.lxg();
        SFSize sFSize = hib2.aaa(kyt2.baul.bapz, string);
        return new SFSize(hhy.akyw.W + sFSize.W + hhy.akyw.W + 10, hhy.akyw.H);
    }

    public hhy(hib hib2, SFRectangle sFRectangle, ndk ndk2, ndk ndk3, String string, boolean bl) {
        super(hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(3, 1), new SFPoint(1, 0));
        SFSize sFSize = null;
        if (bl) {
            sFRectangle.X = 0;
            sFSize = hhy.aaa(hib2, string);
            sFSize = new SFSize(220, sFSize.H);
            sFRectangle.setSize(hib2.axln.ovl());
            SFPoint sFPoint = sFRectangle.getPointToCenter(sFSize);
            sFRectangle.X = sFPoint.X;
        }
        this.akyy = new lft((kbr)hib2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, hib2.awyr, hii.aldt);
        this.akyy.pti().aaa(true, ndk2);
        this.akyz = new kys(hib2, "", SFPoint.ZERO, sFRectangle.getSize(), hib2.akzp, SFPoint.ZERO, string);
        this.akza = new lft((kbr)hib2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, hib2.awyr, hii.alds);
        this.akza.pti().aaa(true, ndk3);
        this.aac(SFDimension.VERTICAL, 0, hhy.akyw.H);
        this.aac(SFDimension.HORIZONTAL, 0, hhy.akyw.W);
        this.aac(SFDimension.HORIZONTAL, 2, hhy.akyw.W);
        this.aac(0, 0, this.akyy);
        this.aac(0, 1, this.akyz);
        this.aac(0, 2, this.akza);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    public void ayg(String string) {
        this.akyz.bdz(string);
    }

    private void bal(boolean bl) {
    }

    public int lwv() {
        return this.imn;
    }

    public void cwm(int n) {
        this.imn = n;
    }

    public int lww() {
        return this.akyx;
    }

    public void cwn(int n) {
        this.akyx = n;
    }

    public void bam(boolean bl) {
        this.akyy.bga(!bl);
        this.akza.bga(!bl);
    }
}

