// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class axs
extends axn
implements ays {
    protected float MaxDistance = 0.0f;
    protected float MinDistance = 0.0f;

    public final float getMaxDistance() {
        return this.MaxDistance;
    }

    public final void setMaxDistance(float f) {
        this.MaxDistance = f;
    }

    public final float cfb() {
        return this.MinDistance;
    }

    public final void acb(float f) {
        this.MinDistance = f;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axs axs2 = (axs)axn2;
        axs2.setMaxDistance(this.MaxDistance);
        axs2.acb(this.MinDistance);
    }

    @Override
    public abstract void cef();

    @Override
    public abstract void ceg();
}

