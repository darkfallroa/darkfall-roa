// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lve
implements hin {
    private final SFGUID Nr;
    private final Boolean lzk;
    private final boolean Np;

    public lve(Boolean bl2, SFGUID sFGUID, boolean bl3) {
        this.lzk = bl2;
        this.Nr = sFGUID;
        this.Np = bl3;
    }

    public SFGUID mO() {
        return this.Nr;
    }

    @Override
    public boolean mR() {
        return this.lzk != null && this.Nr != null;
    }

    public boolean cri() {
        return this.lzk;
    }
}

