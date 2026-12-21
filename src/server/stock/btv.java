// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class btv
extends hrv {
    public static final int pD = 1;
    public static final int pE = 2;
    public static final int cQC = 4;
    public static final int cQD = 8;
    public static final int pF = 16;
    public static final int cQE = 32;
    private int cQF;
    private fcg[] cQG;
    private SFGUID cQH;
    private int cQI;
    private boolean Active;

    public btv() {
        this.cd(1288);
    }

    public final boolean isActive() {
        return this.Active;
    }

    public final void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public final SFGUID Wj() {
        return this.cQH;
    }

    public final void dK(SFGUID sFGUID) {
        this.cQH = sFGUID;
    }

    public final int Wk() {
        return this.cQF;
    }

    public final void jk(int n2) {
        this.cQF = n2;
    }

    public final int Wl() {
        return this.cQI;
    }

    public final void jl(int n2) {
        this.cQI = n2;
    }

    public final void a(fcg[] fcgArray) {
        this.cQG = fcgArray;
    }

    public final fcg[] Wm() {
        return this.cQG;
    }
}

