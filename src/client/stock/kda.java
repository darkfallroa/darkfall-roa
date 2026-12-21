// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kda
implements ndk {
    final /* synthetic */ kcz axqr;

    kda(kcz kcz2) {
        this.axqr = kcz2;
    }

    @Override
    public final void observeEvent() {
        SFPoint sFPoint = this.axqr.axql.sfz();
        SFSize sFSize = new SFSize(sFPoint.X, sFPoint.Y);
        this.axqr.axqm.aak(sFSize);
    }
}

