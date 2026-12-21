// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lns
extends hbe {
    public static final lns loC = new lns("");
    public static final lns loD = new lns(" ");
    private final String fvr;

    protected lns() {
        this.fvr = "";
    }

    public lns(String string) {
        assert (string != null);
        this.fvr = string;
    }

    @Override
    public String h() {
        return this.fvr;
    }

    public boolean a(lns lns2) {
        return eoq.f(this.fvr, lns2.fvr);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof lns) {
            return this.a((lns)object);
        }
        return super.equals(object);
    }

    public final int b(lns lns2) {
        return this.fvr.compareTo(lns2.fvr);
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof lns) {
            return this.b((lns)hbe2);
        }
        return this.h().compareTo(hbe2.h());
    }
}

