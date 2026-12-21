// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class lni {
    public final SFGUID abu;
    public final double iPe;

    public lni(SFGUID sFGUID, double d2) {
        assert (sFGUID != null);
        this.abu = sFGUID;
        this.iPe = d2;
    }

    public lni() {
        this.abu = null;
        this.iPe = 0.0;
    }
}

