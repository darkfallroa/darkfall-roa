// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class dek
extends eqn {
    public dek(bcs bcs2) {
        super(bcs2, null, "HOTBAR", 15, fti.gSD);
    }

    @Override
    public boolean a(SFPersistence sFPersistence) {
        boolean bl2 = false;
        return bl2 |= super.a(sFPersistence);
    }

    @Override
    protected egc jT() {
        kvy kvy2 = new kvy(this.Ud, (String)null, SFPoint.ZERO, new kjb(this));
        SFSize sFSize = kvy2.getSize();
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgl, sFSize);
        kvy2.x(sFPoint);
        return kvy2;
    }
}

