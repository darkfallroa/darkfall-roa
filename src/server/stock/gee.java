// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class gee
extends lfn
implements anc {
    protected float MaxDistance = 0.0f;
    protected float MinDistance = 0.0f;

    public final float getMaxDistance() {
        return this.MaxDistance;
    }

    public final void setMaxDistance(float f2) {
        this.MaxDistance = f2;
    }

    public final float getMinDistance() {
        return this.MinDistance;
    }

    public final void setMinDistance(float f2) {
        this.MinDistance = f2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        gee gee2 = (gee)lfn2;
        gee2.setMaxDistance(this.MaxDistance);
        gee2.setMinDistance(this.MinDistance);
    }

    @Override
    public abstract void nz();

    @Override
    public abstract void nA();
}

