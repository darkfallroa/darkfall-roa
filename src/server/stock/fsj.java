// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fsj
extends hbe {
    private final String fvr;

    protected fsj() {
        this.fvr = null;
    }

    public fsj(String string) {
        assert (string != null);
        this.fvr = string;
    }

    @Override
    public String h() {
        return cux.eaA.translate(this.fvr);
    }

    public boolean a(fsj fsj2) {
        return this.fvr.equals(fsj2.fvr);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof fsj) {
            return this.a((fsj)object);
        }
        return super.equals(object);
    }
}

