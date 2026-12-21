// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dat
implements hin {
    private final SFGUID L;
    private final SFGUID Nr;
    private final SFGUID kT;
    private boolean Np = false;

    public dat(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, boolean bl2) {
        this.L = sFGUID;
        this.kT = sFGUID2;
        this.Nr = sFGUID3;
        this.Np = bl2;
    }

    public SFGUID nu() {
        return this.L;
    }

    public SFGUID mO() {
        return this.Nr;
    }

    public SFGUID yc() {
        return this.kT;
    }

    public boolean isGM() {
        return this.Np;
    }

    @Override
    public boolean mR() {
        return this.kT != null && this.Nr != null;
    }
}

