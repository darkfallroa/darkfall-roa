// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kem
extends gbp
implements hbm {
    public int bu = -1;
    public izr knA = null;
    public SFGUID fdS = null;

    kem() {
        super(23042);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public izr bYw() {
        return this.knA;
    }

    public void a(izr izr2) {
        this.knA = izr2;
    }

    public SFGUID aAb() {
        return this.fdS;
    }

    public void fU(SFGUID sFGUID) {
        this.fdS = sFGUID;
    }
}

