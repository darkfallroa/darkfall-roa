// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hhx
extends kub {
    private static final SFSize akyp = new SFSize(51, 45);
    private static final SFSize akyq = new SFSize(256, 45);
    private static final SFSize akyr = new SFSize(61, 45);
    private final kvo akys;
    private final kys akyt;
    private final kvo akyu;
    private boolean Initialized;

    public static SFSize aaa(hib hib2, String string) {
        kyt kyt2 = hib2.lxg();
        SFSize sFSize = hib2.aaa(kyt2.baul.bapz, string);
        return new SFSize(hhx.akyp.W + sFSize.W + hhx.akyr.W, hhx.akyp.H);
    }

    public hhx(hib hib2, SFRectangle sFRectangle, String string) {
        super(hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(3, 1), new SFPoint(1, 0));
        sFRectangle.X = 0;
        SFSize sFSize = hhx.aaa(hib2, string);
        sFRectangle.setSize(hib2.axln.ovl());
        SFPoint sFPoint = sFRectangle.getPointToCenter(sFSize);
        sFRectangle.X = sFPoint.X;
        nkh nkh2 = new nkh(akyp, "gui/char_textfield_cap_left.dds");
        nkh nkh3 = new nkh(akyr, "gui/char_textfield_cap_right.dds");
        lfe lfe2 = new lfe(hib2.awyw, hib2.awtk.awjo);
        this.akys = new kvo((kbr)hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), nkh2);
        this.akys.abw(hib2.awtk.awkl);
        this.akyt = new kys(hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), hib2.alaj, SFPoint.ZERO, string);
        this.akyu = new kvo((kbr)hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), nkh3);
        this.akyu.abw(hib2.awtk.awkl);
        this.aak(sFSize);
        this.abk(sFRectangle.getLocation());
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.aac(SFDimension.VERTICAL, 0, hhx.akyp.H);
        this.aac(SFDimension.HORIZONTAL, 0, hhx.akyp.W);
        this.aac(SFDimension.HORIZONTAL, 2, hhx.akyr.W);
        this.aac(0, 0, this.akys);
        this.aac(0, 1, this.akyt);
        this.aac(0, 2, this.akyu);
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
        this.akyt.bdz(string);
    }

    private void bal(boolean bl) {
    }
}

