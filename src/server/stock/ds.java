// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ds
implements hcz {
    final /* synthetic */ cr gd;

    ds(cr cr2) {
        this.gd = cr2;
    }

    @Override
    public final void w() {
        SFPoint sFPoint = cr.a(this.gd).getLocation();
        SFSize sFSize = new SFSize(sFPoint.X, sFPoint.Y);
        cr.b(this.gd).e(sFSize);
    }
}

