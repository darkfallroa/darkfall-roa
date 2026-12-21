// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class itl
extends chz {
    public static final itl jfX;
    public final float jfY;
    public final float jfZ;
    static final /* synthetic */ boolean s;

    private itl() {
        this(chz.dFy);
    }

    protected itl(chz chz2) {
        this(chz2, Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY);
    }

    public itl(float f2, float f3) {
        this(jfX, f2, f3);
    }

    protected itl(chz chz2, float f2, float f3) {
        super(chz2);
        if (!s && !(f2 <= f3)) {
            throw new AssertionError();
        }
        this.jfY = f2;
        this.jfZ = f3;
    }

    public final iqv bIZ() {
        return this.iq();
    }

    @Override
    protected final iya Ro() {
        return this.bIZ();
    }

    protected iqv iq() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String BT() {
        return "Float";
    }

    public final boolean io(float f2) {
        return f2 == this.ip(f2);
    }

    public final float ip(float f2) {
        f2 = Math.min(f2, this.jfZ);
        f2 = Math.max(f2, this.jfY);
        return f2;
    }

    static {
        s = !iqv.class.desiredAssertionStatus();
        jfX = new itl();
    }
}

