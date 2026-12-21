// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fhh {
    private SFGUID mD;
    private String kV;
    private String kW;

    public static final int te(int n2) {
        int n3 = 0;
        if (n2 == lft.lfR) {
            n3 = 4;
        } else if (n2 == lft.lfS) {
            n3 = 9;
        } else assert (false);
        return n3;
    }

    public final SFGUID SE() {
        return this.mD;
    }

    public final void dt(SFGUID sFGUID) {
        this.mD = sFGUID;
    }

    public final String us() {
        return this.kV;
    }

    public final void bK(String string) {
        this.kV = string;
    }

    public final String ut() {
        return this.kW;
    }

    public final void bL(String string) {
        this.kW = string;
    }

    public hbe aOQ() {
        return new fsj(this.kV + " " + this.kW);
    }
}

