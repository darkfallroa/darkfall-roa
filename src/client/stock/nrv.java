// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class nrv
extends nrt {
    private String Value;

    public nrv() {
        super(nrw.bvke);
    }

    public nrv(String string) {
        this();
        this.Value = string;
    }

    public nrv(nrv nrv2) {
        this();
        this.aab(nrv2);
    }

    @Override
    protected final String sug() {
        return this.Value;
    }

    @Override
    protected final void bud(String string) {
        this.Value = string;
    }
}

