// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class acm
extends acf {
    private String ahk;

    public acm(String string) {
        this.ahk = string;
    }

    public acm(String string, Throwable throwable) {
        super(null, throwable);
        this.ahk = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "NodeName='" + this.ahk + "'";
    }
}

