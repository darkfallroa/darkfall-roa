// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eye
extends ebm {
    private SFGUID csy = null;
    private SFGUID gQ = null;

    eye() {
        super(0);
    }

    eye(int n2) {
        super(n2);
    }

    public SFGUID cD() {
        return this.gQ;
    }

    public void m(SFGUID sFGUID) {
        this.gQ = sFGUID;
    }

    public SFGUID Mh() {
        return this.csy;
    }

    public void cP(SFGUID sFGUID) {
        this.csy = sFGUID;
    }
}

