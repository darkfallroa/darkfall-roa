// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fmq
extends enm {
    public float ake = 0.0f;

    public fmq() {
        super(18);
    }

    @Override
    public Object dK() {
        return Float.valueOf(this.ake);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        fmq fmq2 = (fmq)enm2;
        fmq2.ake = this.ake;
    }
}

