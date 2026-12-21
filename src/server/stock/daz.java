// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class daz
extends fcz {
    private String Value;

    public daz() {
        super(dej.epF);
    }

    public daz(String string) {
        this();
        this.Value = string;
    }

    public daz(daz daz2) {
        this();
        this.b(daz2);
    }

    @Override
    protected final String any() {
        return this.Value;
    }

    @Override
    protected final void gn(String string) {
        this.Value = string;
    }
}

