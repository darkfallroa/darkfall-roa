// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class evz
extends ewy {
    public boolean afmu = false;
    public boolean aggb = false;
    public SFGUID aggc = null;

    evz() {
        super(18709);
    }

    public boolean ksx() {
        return this.afmu;
    }

    public void avx(boolean bl) {
        this.afmu = bl;
    }

    public boolean ksy() {
        return this.aggb;
    }

    public void avy(boolean bl) {
        this.aggb = bl;
    }

    public SFGUID ksz() {
        return this.aggc;
    }

    public void bgo(SFGUID sFGUID) {
        this.aggc = sFGUID;
    }
}

