// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class acj
extends acf {
    private nmk ahf;
    private nmk ahg;

    public acj(nmk nmk2, nmk nmk3) {
        super((String)null);
        this.ahf = nmk2;
        this.ahg = nmk3;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Minimum:" + String.valueOf(this.ahf) + " Found:" + String.valueOf(this.ahg);
    }
}

