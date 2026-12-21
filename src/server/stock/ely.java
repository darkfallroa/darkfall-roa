// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ely
extends iyg {
    private String aGX;

    public ely(String string) {
        this.aGX = string;
    }

    public ely(String string, Throwable throwable) {
        super(null, throwable);
        this.aGX = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "NodeName='" + this.aGX + "'";
    }
}

