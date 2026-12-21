// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class now
implements ndu {
    protected static final nhy bveg = nhy.btjl;
    private final nfo bveh = new nfo();
    private final nov bvei;
    private boolean amkw;
    private boolean jkl;

    public now(nov nov2) {
        this.bvei = nov2;
        this.amkw = true;
    }

    public now(now now2) {
        this(now2.bvei);
        this.aai(now2);
    }

    public final void squ() {
        assert (this.amkw);
        this.lxh();
        this.amkw = false;
    }

    public final nov sqv() {
        return this.bvei;
    }

    public final boolean aah(now now2) {
        return now2.bvei.aaa(this.bvei);
    }

    public final boolean aac(nov nov2) {
        return nov2.aaa(this.bvei);
    }

    public final ndi sqw() {
        return this.bveh;
    }

    public final now sqx() {
        now now2 = this.bvei.sqp();
        now2.aai(this);
        return now2;
    }

    public final boolean aai(now now2) {
        assert (now2.aah(this));
        assert (now2.aac(this.sqv()));
        boolean bl = this.aae(now2);
        if (bl) {
            this.srb();
        }
        return bl;
    }

    public final boolean aaj(now now2) {
        if (now2.aah(this)) {
            return this.aaf(now2);
        }
        assert (false);
        return false;
    }

    public final String sqy() {
        return this.qha();
    }

    public final boolean aak(now now2) {
        if (this == now2) {
            return true;
        }
        return this.aaf(now2);
    }

    public final boolean sqz() {
        return this.jkl;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl;
        assert (!this.jkl);
        this.jkl = true;
        try {
            bl = this.aac(sFPersistence);
            if (bl) {
                this.srb();
            }
        }
        finally {
            this.jkl = false;
        }
        return bl;
    }

    public final boolean equals(Object object) {
        if (object instanceof now) {
            return this.aak((now)object);
        }
        assert (false);
        return false;
    }

    public final String toString() {
        return null;
    }

    protected abstract boolean aae(now var1);

    protected abstract boolean aaf(now var1);

    protected abstract boolean aac(SFPersistence var1);

    protected abstract String qha();

    protected void lxh() {
    }

    protected final boolean sra() {
        return this.amkw;
    }

    protected final void srb() {
        this.bveh.say();
    }
}

