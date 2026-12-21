// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class acp
extends acf {
    private String ahp = null;

    public acp(String string) {
        this.ahp = string;
    }

    public acp(String string, Throwable throwable) {
        super(null, throwable);
        this.ahp = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.ahp;
    }
}

