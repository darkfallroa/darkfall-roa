// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class acg
extends acf {
    private String Filename;

    public acg(String string) {
        this.Filename = string;
    }

    public acg(String string, Throwable throwable) {
        super(null, throwable);
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Filename='" + this.Filename + "'";
    }
}

