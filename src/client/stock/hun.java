// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFTutorialTopics;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hun
extends hus {
    SFGuiDarkfall amkp;
    hvf aopu;
    private kvt aopw;
    private SFComponent aopx;
    private boolean Initialized = false;
    public isn aopy = null;
    kwa aopz = null;
    private static final int aoqa = 200;
    private static final int aoqb = 22;
    private static final int cccp = 360;
    private static final int cccr = 4;
    private static final int csez = 12;
    private static final int csfa = 32;
    private static final nkh csfb = new nkh(4, 32, "gui/tabpanel/tab_border_top.dds", true, true);
    private kvo csfc;

    public void xyc() {
        if (this.aopy instanceof iad) {
            ((iad)this.aopy).xyc();
        }
    }

    public hun(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, boolean bl, ndk ndk2, nlg nlg2, SFComponent sFComponent) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, new hvc(nlg2), new hvd(true), new ked(new SFSize(450, 300), new SFSize(2000, 2000)), new jzq(false), new hva(bl), new kec(ndk2));
        this.aopu = hvf2;
        this.aopx = sFComponent;
        this.aaz(sFComponent);
        this.amkp = sFGuiDarkfall;
        this.aopy = new iad(sFGuiDarkfall, null, new SFPoint(this.ovn(), this.ovo() + this.ovu()), new SFSize(this.ovt(), 32));
        this.aal(this.aopy);
        SFGuiDarkfall sFGuiDarkfall2 = sFGuiDarkfall;
        this.aopz = new kwa(sFGuiDarkfall, null, 0, SFPoint.ZERO, new SFSize(200, 22), sFGuiDarkfall.awvu, this.mpa());
        this.aopz.ppt().aaa(true, new huo(this, sFGuiDarkfall2));
        if (sFComponent instanceof kvt) {
            ((kvt)sFComponent).aac(this.aopz, 12, 4);
        } else {
            this.aal(this.aopz);
        }
    }

    public void moz() {
        ljb ljb2 = new ljb(this.amkp);
        ljb2.aaa(SFTutorialTopics.BANK.DisplayName.fjh(), new hup(this));
        ljb2.aaa(SFTutorialTopics.LOADOUT.DisplayName.fjh(), new huq(this));
        ljb2.pzv();
    }

    String mpa() {
        return ipi.ngq() ? "Container overlays: ON" : "Container overlays: OFF";
    }

    @Override
    public void lzw() {
        super.lzw();
        this.moy();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.moy();
    }

    @Override
    public void mox() {
    }

    private void moy() {
        int n;
        SFRectangle sFRectangle;
        if (!this.Initialized) {
            return;
        }
        if (this.aopx instanceof kvt) {
            if (this.csfc != null) {
                this.csfc.ous();
            }
            sFRectangle = this.getClientRect();
            n = 32;
            this.csfc = new kvo((kbr)this.amkp, null, new SFPoint(sFRectangle.X, sFRectangle.Y), new SFSize(sFRectangle.W, n), csfb);
            this.csfc.abi((float)sFRectangle.W / 4.0f, (float)n / 32.0f);
            this.aal(this.csfc);
            this.csfc.ovy();
        }
        if (this.aopx instanceof kvt && this.aopz != null) {
            ((kvt)this.aopx).aac(this.aopz, 12, 4);
        }
        if (this.aopy != null) {
            sFRectangle = this.getClientRect();
            this.aopy.aaa(new SFSize(sFRectangle.W, 15), new SFPoint(sFRectangle.X, sFRectangle.Y + sFRectangle.H - 48));
            this.aopx.ddx(sFRectangle.H - 30);
            this.aopy.ovx();
            if (this.aopz != null && !(this.aopx instanceof kvt)) {
                n = sFRectangle.Y + sFRectangle.H - 22 - 4;
                this.aopz.abk(new SFPoint(sFRectangle.X + 6, n));
                this.aopz.ovx();
            }
        } else {
            this.aopx.ddx(this.getClientRect().H);
        }
    }
}

