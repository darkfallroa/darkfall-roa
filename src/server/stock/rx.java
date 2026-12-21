// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class rx
implements hin {
    private boolean No = true;
    private boolean Np = false;
    private boolean Nq = false;
    private final SFGUID Nr;

    public rx(Integer n2, Boolean bl2, SFGUID sFGUID, boolean bl3, boolean bl4) {
        if (n2 != null && bl2 != null) {
            this.No = n2 >= 0 && bl2 == false;
        }
        this.Nr = sFGUID;
        this.Np = bl3;
        this.Nq = bl4;
    }

    public SFGUID mO() {
        return this.Nr;
    }

    public boolean mP() {
        return this.No;
    }

    public boolean isGM() {
        return this.Np;
    }

    public boolean mQ() {
        return this.Nq;
    }

    @Override
    public boolean mR() {
        return this.Nr != null;
    }
}

