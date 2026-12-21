// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dor
extends hbe {
    private final int exY;

    protected dor() {
        this.exY = -1;
    }

    public dor(int n2) {
        this.exY = n2;
    }

    @Override
    public String h() {
        return "[Handle=" + Integer.toString(this.exY) + "]";
    }

    public boolean a(dor dor2) {
        return this.exY == dor2.exY;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof dor) {
            return this.a((dor)object);
        }
        assert (false);
        return super.equals(object);
    }
}

