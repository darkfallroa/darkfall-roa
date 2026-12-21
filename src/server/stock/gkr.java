// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class gkr
extends eex {
    public gkr(bcs bcs2) {
        super(bcs2, null, "INVENTORY_BACKPACK", bcs2.byg.jZK, bcs2.byB, true, true, false, false, fti.gSx);
        this.b(bcs2.cN().aHN.kNV);
    }

    @Override
    protected eio SZ() {
        SFPoint sFPoint = new SFPoint(this.Ud.byg.jZL.W - this.Ud.byg.kcS.W / 2, this.Ud.byg.jZL.H - this.Ud.byg.kcS.H / 2);
        eio eio2 = new eio(this.Ud, null, SFPoint.ZERO, SFSize.llm, this.Ud.bzy, this.aBg(), sFPoint);
        return eio2;
    }
}

