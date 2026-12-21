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

public class hhz
extends kub {
    private static final SFSize akzc = new SFSize(32, 32);
    private int akyx = 0;
    private int imn = 0;
    private final SFControlButton akzd;
    private final kys akze;
    private final SFControlButton akzf;
    private boolean Initialized;

    public static SFSize aaa(jzh jzh2, String string) {
        SFSize sFSize = jzh2.aaa(jzh2.awtp.baul.bapz, string);
        return new SFSize(hhz.akzc.W + sFSize.W + hhz.akzc.W, hhz.akzc.H);
    }

    public hhz(jzh jzh2, SFRectangle sFRectangle, ndk ndk2, ndk ndk3, String string, boolean bl) {
        super(jzh2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(3, 1), new SFPoint(1, 0));
        SFSize sFSize = null;
        if (bl) {
            sFRectangle.X = 0;
            sFSize = hhz.aaa(jzh2, string);
            sFSize = new SFSize(220, sFSize.H);
            sFRectangle.setSize(jzh2.axln.ovl());
            SFPoint sFPoint = sFRectangle.getPointToCenter(sFSize);
            sFRectangle.X = sFPoint.X;
        }
        this.akzd = new lft((kbr)jzh2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, jzh2.awyr, hii.aldv);
        this.akzd.pti().aaa(true, ndk2);
        this.akze = new kys(jzh2, "", SFPoint.ZERO, sFRectangle.getSize(), jzh2.awtp, SFPoint.ZERO, string);
        this.akzf = new lft((kbr)jzh2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, jzh2.awyr, hii.aldu);
        this.akzf.pti().aaa(true, ndk3);
        this.aac(SFDimension.VERTICAL, 0, hhz.akzc.H);
        this.aac(SFDimension.HORIZONTAL, 0, hhz.akzc.W);
        this.aac(SFDimension.HORIZONTAL, 2, hhz.akzc.W);
        this.aac(0, 0, this.akzd);
        this.aac(0, 1, this.akze);
        this.aac(0, 2, this.akzf);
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
        this.akze.bdz(string);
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
        this.akzd.bga(!bl);
        this.akzf.bga(!bl);
    }
}

