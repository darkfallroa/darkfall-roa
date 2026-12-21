// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class irs
implements ndq {
    final /* synthetic */ irm arsp;

    irs(irm irm2) {
        this.arsp = irm2;
    }

    public void ahx(SFVector3 sFVector3) {
        boolean bl;
        float f = sFVector3.distanceLength(this.arsp.arqn);
        boolean bl2 = bl = f < 10.0f;
        if (bl) {
            return;
        }
        this.arsp.arqn = sFVector3;
        this.arsp.njt();
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.ahx((SFVector3)object);
    }
}

