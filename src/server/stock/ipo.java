// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ipo
extends iyg {
    private String Filename;

    public ipo(String string) {
        this.Filename = string;
    }

    public ipo(String string, Throwable throwable) {
        super(null, throwable);
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Filename='" + this.Filename + "'";
    }
}

