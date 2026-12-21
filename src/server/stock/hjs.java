// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class hjs {
    private SFGUID kT;
    private int hQl;
    private int imJ;
    final /* synthetic */ ebn imK;

    private hjs(ebn ebn2) {
        this.imK = ebn2;
    }

    public String toString() {
        return "PSO " + this.kT + ", ClientNodeId [" + this.hQl + "], AreaId [" + this.imJ + "]";
    }

    /* synthetic */ hjs(ebn ebn2, gbj gbj2) {
        this(ebn2);
    }

    static /* synthetic */ int a(hjs hjs2, int n2) {
        hjs2.imJ = n2;
        return hjs2.imJ;
    }

    static /* synthetic */ int b(hjs hjs2, int n2) {
        hjs2.hQl = n2;
        return hjs2.hQl;
    }

    static /* synthetic */ SFGUID a(hjs hjs2, SFGUID sFGUID) {
        hjs2.kT = sFGUID;
        return hjs2.kT;
    }

    static /* synthetic */ SFGUID a(hjs hjs2) {
        return hjs2.kT;
    }

    static /* synthetic */ int b(hjs hjs2) {
        return hjs2.imJ;
    }

    static /* synthetic */ int c(hjs hjs2) {
        return hjs2.hQl;
    }
}

