// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class gng
extends gnk {
    public SFGUID RelationGUID = null;
    public SFGUID qqb = null;
    public SFGUID qqc = null;
    public boolean njs = false;
    public boolean gqp = false;

    private gng() {
        super(768);
    }

    gng(int n) {
        super(n);
    }

    public SFGUID hlj() {
        return this.RelationGUID;
    }

    public void axs(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public SFGUID llg() {
        return this.qqb;
    }

    public void bim(SFGUID sFGUID) {
        this.qqb = sFGUID;
    }

    public SFGUID llh() {
        return this.qqc;
    }

    public void bin(SFGUID sFGUID) {
        this.qqc = sFGUID;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public boolean llj() {
        return this.gqp;
    }

    public void aex(boolean bl) {
        this.gqp = bl;
    }
}

