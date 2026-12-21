// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ceo {
    public ceh orf = null;
    public int ork = -1;

    public int fld() {
        return 1;
    }

    public boolean dwj() {
        if (this.orf == null) {
            nhv.aav(5, "SFItemWrapper", "validate() ItemBase is null.");
            return false;
        }
        if (this.orf instanceof cdi) {
            return ((cdi)this.orf).dwj();
        }
        nhv.aav(5, "SFItemWrapper", "validate() Invalid item found: " + this.orf.getClass().getName());
        return false;
    }
}

