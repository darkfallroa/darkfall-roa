// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fuc
extends iyg {
    private String gUm = null;

    public fuc(String string) {
        this.gUm = string;
    }

    public fuc(String string, Throwable throwable) {
        super(null, throwable);
        this.gUm = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.gUm;
    }
}

