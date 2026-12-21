// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class iya
implements djv {
    protected static final djs Out = djs.esX;
    private final eys bki = new eys();
    private final chz bkK;
    private boolean bO;
    private boolean hnK;

    public iya(chz chz2) {
        this.bkK = chz2;
        this.bO = true;
    }

    public iya(iya iya2) {
        this(iya2.bkK);
        this.i(iya2);
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        this.bO = false;
    }

    public final chz bLE() {
        return this.bkK;
    }

    public final boolean h(iya iya2) {
        return iya2.bkK.a(this.bkK);
    }

    public final boolean c(chz chz2) {
        return chz2.a(this.bkK);
    }

    public final gve gO() {
        return this.bki;
    }

    public final iya bLF() {
        iya iya2 = this.bkK.aeg();
        iya2.i(this);
        return iya2;
    }

    public final boolean i(iya iya2) {
        assert (iya2.h(this));
        assert (iya2.c(this.bLE()));
        boolean bl2 = this.a(iya2);
        if (bl2) {
            this.bLH();
        }
        return bl2;
    }

    public final boolean j(iya iya2) {
        if (iya2.h(this)) {
            return this.b(iya2);
        }
        assert (false);
        return false;
    }

    public final String aqY() {
        return this.av();
    }

    public final boolean k(iya iya2) {
        if (this == iya2) {
            return true;
        }
        return this.b(iya2);
    }

    public final boolean bLG() {
        return this.hnK;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl2;
        assert (!this.hnK);
        this.hnK = true;
        try {
            bl2 = this.a(sFPersistence);
            if (bl2) {
                this.bLH();
            }
        }
        finally {
            this.hnK = false;
        }
        return bl2;
    }

    public final boolean equals(Object object) {
        if (object instanceof iya) {
            return this.k((iya)object);
        }
        assert (false);
        return false;
    }

    public final String toString() {
        return null;
    }

    protected abstract boolean a(iya var1);

    protected abstract boolean b(iya var1);

    protected abstract boolean a(SFPersistence var1);

    protected abstract String av();

    protected void ah() {
    }

    protected final boolean isConstructed() {
        return this.bO;
    }

    protected final void bLH() {
        this.bki.aKM();
    }
}

