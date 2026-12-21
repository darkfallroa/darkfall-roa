// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kyx
extends enm {
    public int Value = 0;

    public kyx() {
        super(23);
    }

    @Override
    public Object dK() {
        return this.Value;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        kyx kyx2 = (kyx)enm2;
        kyx2.Value = this.Value;
    }
}

