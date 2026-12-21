// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

class ltw
implements hcz {
    final /* synthetic */ kzd luB;

    ltw(kzd kzd2) {
        this.luB = kzd2;
    }

    @Override
    public final void w() {
        SFPoint sFPoint = kzd.a(this.luB).getLocation();
        kzd.b(this.luB).x(sFPoint);
    }
}

