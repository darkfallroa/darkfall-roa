// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gya
extends hbe {
    public final boolean dYy;

    protected gya() {
        this.dYy = false;
    }

    public gya(boolean bl2) {
        this.dYy = bl2;
    }

    public boolean a(gya gya2) {
        if (gya2 == null) {
            return false;
        }
        return this.dYy == gya2.dYy;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof gya) {
            return this.a((gya)object);
        }
        return super.equals(object);
    }

    @Override
    public String h() {
        return String.valueOf(this.dYy);
    }
}

