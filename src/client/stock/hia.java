// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hia
extends kub {
    private static final SFSize akzh = new SFSize(90, 32);
    private final SFComponentText akzi;
    private final leg akzj;
    private boolean Initialized;
    private adt akzk;

    public hia(hib hib2, SFRectangle sFRectangle, ndk ndk2, boolean bl, adt adt2) {
        super(hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(2, 1), new SFPoint(1, 0));
        ndk ndk3 = ndk2;
        this.akzk = adt2;
        SFSize sFSize = null;
        this.akzi = new SFComponentText(hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), hib2.akzr, this.akzk.getName());
        lem lem2 = hib2.alan;
        SFRectangle sFRectangle2 = new SFRectangle(sFRectangle.X + hia.akzh.W, sFRectangle.Y, sFRectangle.W - hia.akzh.W, sFRectangle.H);
        this.akzj = new leg(hib2, "", sFRectangle2.getLocation(), sFRectangle2.getSize(), lem2, this.akzk.ahb(), this.akzk.aha(), this.akzk.ahf(), 0, 1.0);
        this.akzj.pvh().oua().aaa(true, ndk3);
        if (bl) {
            this.aak(sFSize);
            this.abk(sFRectangle.getLocation());
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.aac(SFDimension.VERTICAL, 0, hia.akzh.H);
        this.aac(SFDimension.HORIZONTAL, 0, hia.akzh.W);
        this.aac(0, 0, this.akzi);
        this.aac(0, 1, this.akzj);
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
        this.akzi.bdx(string);
    }

    public void cwo(int n) {
        this.akzj.pvh().ahg(n);
    }

    public int lwx() {
        return (int)this.akzj.pvh().oub();
    }

    private void bal(boolean bl) {
    }
}

