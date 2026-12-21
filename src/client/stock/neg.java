// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class neg
implements Cloneable {
    public nnh booy;
    public nnh booz;
    public double bopa;
    public double bopb;
    public float blvq = 1.0f;

    public final Object clone() {
        neg neg2 = (neg)super.clone();
        if (this.booy != null) {
            neg2.booy = (nnh)this.booy.clone();
        }
        if (this.booz != null) {
            neg2.booz = (nnh)this.booz.clone();
        }
        return neg2;
    }
}

