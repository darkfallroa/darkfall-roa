// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ezg {
    protected boolean dzL = false;

    public final boolean acb() {
        return this.dzL;
    }

    public final void em(boolean bl2) {
        this.dzL = bl2;
    }

    public final ezg aKW() {
        ezg ezg2 = null;
        try {
            Class<?> clazz = this.getClass();
            ezg2 = (ezg)clazz.newInstance();
            this.a(ezg2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return ezg2;
    }

    public boolean a(bga bga2) {
        return false;
    }

    public String toString() {
        return "CheckInverse=" + this.dzL;
    }

    protected void a(ezg ezg2) {
        ezg2.em(this.dzL);
    }
}

