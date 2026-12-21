// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ldo
extends lff {
    private final ldl bbnn;
    private int bbno = -1;

    public ldo(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfg lfg2, ldl ldl2) {
        super(kbr2, string, sFPoint, sFSize, SFControlButton$Mode.Click, lfg2);
        this.bbnn = ldl2;
    }

    public final boolean pus() {
        return this.bbno != -1;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.bbno = this.aae(this.bbnn.bbml);
    }

    @Override
    public void lxy() {
        if (this.axfv.pad() && this.oxe()) {
            int n = this.bbno + this.axfv.pai().getCoordinate(this.bbnn.bbml);
            this.bbnn.dii(n);
            return;
        }
        super.lxy();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.bbno = -1;
        this.bbnn.puq();
    }
}

