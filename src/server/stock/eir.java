// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;

public class eir
extends bxv {
    private ma fnD = null;
    private int W = 0;
    private int H = 0;
    private int bsH = 68;
    private String bD = "";
    private static final int fnE = 65536;
    private static final int fnF = 131072;
    private static final int fnG = 262144;
    private static final int fnH = 524288;

    @Override
    public void create() {
        if (this.fnD == null) {
            dkh.c(5, "SFGUIEngineObjectText", "create(): Can't create text without a font: " + this);
            assert (false);
            return;
        }
        super.create();
    }

    @Override
    boolean Za() {
        return this.fnD != null;
    }

    void b(eep eep2) {
        if (this.kj(1)) {
            eep2.setZPos((float)this.YX() / 10000.0f);
            eep2.bsG |= 0x10;
        }
        if (this.kj(2)) {
            eep2.setVisible(this.isVisible());
            eep2.bsG |= 0x20;
        }
        if (this.kj(4)) {
            eep2.setPostClippingRectangleLeft(this.getClipX());
            eep2.setPostClippingRectangleTop(this.getClipY());
            eep2.setPostClippingRectangleRight(this.getClipX() + this.YY());
            eep2.setPostClippingRectangleBottom(this.getClipY() + this.YZ());
            eep2.bsG |= 0x400;
        }
        if (this.kj(8)) {
            eep2.setUsePostClippingRectangle(this.isUseClipping());
            eep2.bsG |= 0x200;
        }
        if (this.kj(16)) {
            eep2.setPosition(new SFVector2(this.getX(), this.getY()));
            eep2.bsG |= 4;
        }
        if (this.kj(32)) {
            eep2.setColor(new SFColorRGBA(this.getR(), this.getG(), this.getB(), this.Hx()));
            eep2.bsG |= 8;
        }
        if (this.kj(65536)) {
            eep2.cw(this.fnD.GUID);
            eep2.bsG |= 0x40;
        }
        if (this.kj(131072)) {
            eep2.setRectStop(new SFVector2(this.getX() + this.aDi(), this.getY() + this.aDj()));
            eep2.bsG |= 0x100;
        }
        if (this.kj(524288)) {
            eep2.setText(this.bD);
            eep2.bsG |= 2;
        }
        if (this.kj(262144)) {
            eep2.setDisplayMethod(this.Hz());
            eep2.bsG |= 0x80;
        }
    }

    public final ma aDh() {
        return this.fnD;
    }

    public final void a(ma ma2) {
        if (this.fnD == ma2) {
            return;
        }
        if (ma2 == null) {
            dkh.c(5, "SFGUIEngineObjectText", "setFont(): Can't have a null font");
            assert (false);
            return;
        }
        this.fnD = ma2;
        this.ki(65536);
    }

    public final int aDi() {
        return this.W;
    }

    public final int aDj() {
        return this.H;
    }

    public final void setSize(int n2, int n3) {
        if (this.W == n2 && this.H == n3) {
            return;
        }
        this.W = n2;
        this.H = n3;
        this.ki(131072);
    }

    public final int Hz() {
        return this.bsH;
    }

    public final void setDisplayMethod(int n2) {
        if (this.bsH == n2) {
            return;
        }
        this.bsH = n2;
        this.ki(262144);
    }

    public final String getText() {
        return this.bD;
    }

    public final void setText(String string) {
        if (string == null) {
            string = "";
        }
        if (this.bD.equals(string)) {
            return;
        }
        this.bD = string;
        this.ki(524288);
    }
}

