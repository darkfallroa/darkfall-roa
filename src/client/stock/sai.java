// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sai
extends kay {
    final /* synthetic */ int ctsy;
    final /* synthetic */ int ctsz;
    final /* synthetic */ irh ctta;

    sai(irh irh2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, int n, int n2) {
        this.ctta = irh2;
        this.ctsy = n;
        this.ctsz = n2;
        super(kbr2, string, sFPoint, sFSize);
    }

    @Override
    public void lxz() {
        super.lxz();
        this.ctta.ctrv = Math.max(0, this.ctta.ctrv + (this.ovk().Y < this.ctsy ? -this.ctsz : this.ctsz));
        this.ctta.ctry = true;
    }
}

