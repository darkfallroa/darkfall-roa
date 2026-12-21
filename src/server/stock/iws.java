// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iws
extends iyg {
    private hhc eln;
    private hhc jkG;

    public iws(hhc hhc2, hhc hhc3) {
        super((String)null);
        this.eln = hhc2;
        this.jkG = hhc3;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Minimum:" + this.eln + " Found:" + this.jkG;
    }
}

