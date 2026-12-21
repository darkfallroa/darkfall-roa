// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class arb
extends iyg {
    private String aGX;

    public arb(String string) {
        this.aGX = string;
    }

    public arb(String string, Throwable throwable) {
        super(null, throwable);
        this.aGX = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.aGX;
    }
}

