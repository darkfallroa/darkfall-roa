// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fug
extends iqv {
    private float ake;

    public fug() {
        this(lel.kVU, 0.0f);
    }

    public fug(float f2) {
        this(lel.kVU, f2);
    }

    public fug(lel lel2) {
        this(lel2, lel2.ip(0.0f));
    }

    public fug(lel lel2, float f2) {
        super(lel2);
        assert (f2 >= lel2.jfY);
        assert (f2 <= lel2.jfZ);
        this.ake = f2;
    }

    public fug(fug fug2) {
        super(fug2.aWx());
    }

    public final lel aWx() {
        return (lel)this.bLE();
    }

    @Override
    protected final float apL() {
        return this.ake;
    }

    @Override
    protected final void eP(float f2) {
        this.ake = f2;
    }
}

