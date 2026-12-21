// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;

public class ljx
extends lju {
    private lkg bckc = null;
    private int W = 0;
    private int H = 0;
    private int vtx = 68;
    private String gnq = "";
    private static final int bckd = 65536;
    private static final int bcke = 131072;
    private static final int bckf = 262144;
    private static final int bckg = 524288;

    @Override
    public void qcs() {
        if (this.bckc == null) {
            nhv.aav(5, "SFGUIEngineObjectText", "create(): Can't create text without a font: " + String.valueOf(this));
            assert (false);
            return;
        }
        super.qcs();
    }

    @Override
    boolean qdi() {
        return this.bckc != null;
    }

    void aaa(mlw mlw2) {
        if (this.djv(1)) {
            mlw2.setZPos((float)this.qcv() / 10000.0f);
            mlw2.vtw |= 0x10;
        }
        if (this.djv(2)) {
            mlw2.setVisible(this.qcw());
            mlw2.vtw |= 0x20;
        }
        if (this.djv(4)) {
            mlw2.setPostClippingRectangleLeft(this.qcy());
            mlw2.setPostClippingRectangleTop(this.qcz());
            mlw2.setPostClippingRectangleRight(this.qcy() + this.qda());
            mlw2.setPostClippingRectangleBottom(this.qcz() + this.qdb());
            mlw2.vtw |= 0x400;
        }
        if (this.djv(8)) {
            mlw2.setUsePostClippingRectangle(this.qcx());
            mlw2.vtw |= 0x200;
        }
        if (this.djv(16)) {
            mlw2.setPosition(new SFVector2(this.qdc(), this.qdd()));
            mlw2.vtw |= 4;
        }
        if (this.djv(32)) {
            mlw2.setColor(new SFColorRGBA(this.qde(), this.qdf(), this.qdg(), this.qdh()));
            mlw2.vtw |= 8;
        }
        if (this.djv(65536)) {
            mlw2.bas(this.bckc.bckz);
            mlw2.vtw |= 0x40;
        }
        if (this.djv(131072)) {
            mlw2.setRectStop(new SFVector2(this.qdc() + this.qdv(), this.qdd() + this.qdw()));
            mlw2.vtw |= 0x100;
        }
        if (this.djv(524288)) {
            mlw2.setText(this.gnq);
            mlw2.vtw |= 2;
        }
        if (this.djv(262144)) {
            mlw2.setDisplayMethod(this.qdx());
            mlw2.vtw |= 0x80;
        }
    }

    public final lkg qdu() {
        return this.bckc;
    }

    public final void aaa(lkg lkg2) {
        if (this.bckc == lkg2) {
            return;
        }
        if (lkg2 == null) {
            nhv.aav(5, "SFGUIEngineObjectText", "setFont(): Can't have a null font");
            assert (false);
            return;
        }
        this.bckc = lkg2;
        this.dju(65536);
    }

    public final int qdv() {
        return this.W;
    }

    public final int qdw() {
        return this.H;
    }

    public final void aix(int n, int n2) {
        if (this.W == n && this.H == n2) {
            return;
        }
        this.W = n;
        this.H = n2;
        this.dju(131072);
    }

    public final int qdx() {
        return this.vtx;
    }

    public final void djx(int n) {
        if (this.vtx == n) {
            return;
        }
        this.vtx = n;
        this.dju(262144);
    }

    public final String qdy() {
        return this.gnq;
    }

    public final void bem(String string) {
        if (string == null) {
            string = "";
        }
        if (this.gnq.equals(string)) {
            return;
        }
        this.gnq = string;
        this.dju(524288);
    }
}

