// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;

class ref
extends rei {
    final /* synthetic */ int cunn;
    final /* synthetic */ qto cuno;

    ref(qto qto2, SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint, boolean bl, int n2) {
        this.cuno = qto2;
        this.cunn = n2;
        super(qto2, sFGuiDarkfall, n, sFPoint, bl);
    }

    @Override
    public void lyq() {
        super.lyq();
        this.cuno.cmbv = this.cunn;
        this.cuno.vlm();
    }
}

