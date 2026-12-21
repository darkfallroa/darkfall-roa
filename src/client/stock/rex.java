// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rex {
    private int cmfv = 0;

    public int wni() {
        ++this.cmfv;
        if (this.cmfv <= 0) {
            this.cmfv = 1;
        }
        return this.cmfv;
    }
}

