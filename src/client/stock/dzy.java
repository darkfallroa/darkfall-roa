// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dzy
extends dzw {
    private noo aatz = null;

    public noo kho() {
        return this.aatz;
    }

    public dzy(String string) {
        this.atd(string);
    }

    @Override
    public boolean kgs() {
        if (this.khg() == null || this.khg().isEmpty() || !this.Initialized) {
            return false;
        }
        this.aae(this.khg(), 0, "Darkfall_Read");
        return true;
    }

    @Override
    protected void aaa(noo noo2, int n) {
        this.aatz = noo2;
        this.khk();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " :: Database worker to execute an SQL statement that returns a generic result set... SQL = " + this.khg();
    }
}

