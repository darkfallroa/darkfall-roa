// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public abstract class afy
extends afu {
    private afu cxs = null;
    private afu cxt = null;
    protected boolean cxu = true;

    public final afu aor() {
        return this.cxs;
    }

    public final void aab(afu afu2) {
        this.cxs = afu2;
    }

    public final afu aos() {
        return this.cxt;
    }

    public final void aac(afu afu2) {
        this.cxt = afu2;
    }

    public final boolean aot() {
        return this.cxu;
    }

    public final void acd(boolean bl) {
        if (this.cxu == bl) {
            return;
        }
        if (!bl || this.cap == null) {
            this.cxu = bl;
            return;
        }
        assert (bl);
        assert (this instanceof aga);
        ((aga)this).apm();
        this.cxu = true;
        this.cap.aaa(this, this.aom());
    }

    public final boolean aou() {
        return this.aom() == this.aov();
    }

    public final float aov() {
        if (this.cxs != null) {
            return this.cxs.aom();
        }
        return 0.0f;
    }

    public final float aow() {
        if (this.cxt != null) {
            return this.cxt.aom();
        }
        return 0.0f;
    }

    @Override
    public final void reset() {
        this.aal(1.0f);
    }

    public void aal(float f) {
        assert (this.cxs != null);
        super.reset();
        float f2 = this.aov() * f;
        this.aak(f2);
    }

    @Override
    public void aak(float f) {
        if (this.cxp == f) {
            return;
        }
        if (this.cap == null) {
            this.cxp = f;
            return;
        }
        assert (this.cxs != null);
        assert (this.cxt != null);
        float f2 = this.cxp;
        this.cxp = f;
        this.aaa(f2, this.cxp);
        if (this.cxu) {
            this.cap.aaa(this, f2);
        }
    }

    public final void aox() {
        assert (this.cxt != null);
        float f = this.cxt.aom() - 4.0f;
        this.aak(f);
    }

    public final void aoy() {
        assert (this.cxs != null);
        float f = this.cxs.aom();
        this.aak(f);
    }

    public final void aoz() {
        assert (this.cxt != null);
        float f = this.cxt.aom();
        this.aak(f);
    }

    protected final boolean apa() {
        return SFAttributeTypes.adu(this.Type);
    }

    protected final boolean apb() {
        return SFAttributeTypes.adv(this.Type);
    }

    private void aaa(float f, float f2) {
        assert (this.cap != null);
        if (Float.isNaN(f2) || Float.isInfinite(f2) && f2 < 0.0f) {
            f2 = this.aow() - 1.0f;
        } else if (Float.isInfinite(f2)) {
            f2 = this.aov() + 1.0f;
        }
        float f3 = this.aov();
        if (f2 > f3) {
            if (this.apa() && this.cxu) {
                ((afq)this.cap).aaa((afu)this);
            }
            this.cxp = f3;
            return;
        }
        float f4 = this.aow();
        if (f2 < f4) {
            if (this.apb() && this.cxu) {
                ((afq)this.cap).aaa(this);
            }
            this.cxp = f4;
        }
    }
}

