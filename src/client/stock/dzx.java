// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dzx
extends dzw {
    public dzx(String string) {
        this.atd(string);
    }

    @Override
    public boolean kgs() {
        if (this.khg() == null || this.khg().isEmpty() || !this.Initialized) {
            return false;
        }
        this.aae(this.khg(), -1, "Darkfall");
        return true;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " :: Database worker to execute a generic SQL statement that returns no results!";
    }
}

