// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class acn
extends acf {
    private String ahm;

    public acn(String string) {
        this.ahm = string;
    }

    public acn(String string, Throwable throwable) {
        super(null, throwable);
        this.ahm = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "DocumentName='" + this.ahm + "'";
    }
}

