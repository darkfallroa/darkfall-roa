// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aco
extends acf {
    private String ahk;

    public aco(String string) {
        this.ahk = string;
    }

    public aco(String string, Throwable throwable) {
        super(null, throwable);
        this.ahk = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.ahk;
    }
}

