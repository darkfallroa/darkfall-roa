// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class bng
extends eex {
    public bng(bcs bcs2) {
        super(bcs2, null, "INVENTORY_PAPERDOLL", bcs2.byg.kcH, bcs2.byE, true, true, false, false, fti.gSI);
        this.b(this.Ud.cN().aHN.kNW);
    }

    public final cif SY() {
        return (cif)this.aGP().bTL();
    }

    @Override
    protected eio SZ() {
        cif cif2 = new cif(this.Ud, null, SFPoint.ZERO, SFSize.llm, this.Ud.bzz, this.aBg());
        return cif2;
    }
}

