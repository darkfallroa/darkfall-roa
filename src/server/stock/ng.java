// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ng {
    public jyq GT = null;
    public int GU = -1;

    public int kB() {
        return 1;
    }

    public boolean validate() {
        if (this.GT == null) {
            dkh.c(5, "SFItemWrapper", "validate() ItemBase is null.");
            return false;
        }
        if (this.GT instanceof buk) {
            return ((buk)this.GT).validate();
        }
        dkh.c(5, "SFItemWrapper", "validate() Invalid item found: " + this.GT.getClass().getName());
        return false;
    }
}

