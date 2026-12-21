// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kjd
extends ixg {
    public static final float kxg = 1.0f;
    private float hWE = 1.0f;
    public static final float kxh = 0.5f;
    public static final float kxi = 2.0f;

    @Override
    public void a(itp itp2) {
        if (itp2.bJq().getValue() != this.cbU()) {
            this.jr(itp2.bJq().getValue());
            this.cbV();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJq().ih(this.cbU());
    }

    public float cbU() {
        return this.hWE;
    }

    public float jr(float f2) {
        if (f2 < 0.5f) {
            f2 = 0.5f;
        }
        if (f2 > 2.0f) {
            f2 = 2.0f;
        }
        this.hWE = f2;
        return this.hWE;
    }

    private void cbV() {
        fbx fbx2 = this.bhL();
        fbx2.ss(0x800000);
        fbx2.fW(this.cbU());
        this.MessageDelegator.a(fbx2);
    }
}

