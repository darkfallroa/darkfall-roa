// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class col {
    protected boolean qjv = false;

    public final boolean gpy() {
        return this.qjv;
    }

    public final void anx(boolean bl) {
        this.qjv = bl;
    }

    public final col gpz() {
        col col2 = null;
        try {
            Class<?> clazz = this.getClass();
            col2 = (col)clazz.newInstance();
            this.aaa(col2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return col2;
    }

    public boolean aaa(cnx cnx2) {
        return false;
    }

    public String toString() {
        return "CheckInverse=" + this.qjv;
    }

    protected void aaa(col col2) {
        col2.anx(this.qjv);
    }
}

