// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bft
implements bge {
    private final SFGUID jat;
    private final Boolean jau;
    private final boolean jav;

    public bft(Boolean bl, SFGUID sFGUID, boolean bl2) {
        this.jau = bl;
        this.jat = sFGUID;
        this.jav = bl2;
    }

    public SFGUID dkn() {
        return this.jat;
    }

    @Override
    public boolean dkr() {
        return this.jau != null && this.jat != null;
    }

    public boolean dld() {
        return this.jau;
    }
}

