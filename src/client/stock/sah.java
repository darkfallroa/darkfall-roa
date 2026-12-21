// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sah
extends kay {
    final /* synthetic */ irh ctsx;

    sah(irh irh2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this.ctsx = irh2;
        super(kbr2, string, sFPoint, sFSize);
    }

    @Override
    public boolean cww(int n) {
        this.ctsx.ctrv = Math.max(0, this.ctsx.ctrv + (n > 0 ? -1 : 1));
        this.ctsx.ctry = true;
        return true;
    }
}

