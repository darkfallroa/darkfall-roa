// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fgf
extends fgl {
    private boolean ahhx = false;
    private int dcl = -1;
    private SFGUID lms = null;

    public boolean kzb() {
        return this.ahhx;
    }

    public void awq(boolean bl) {
        this.ahhx = bl;
    }

    public int axt() {
        return this.dcl;
    }

    public void agk(int n) {
        this.dcl = n;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    fgf() {
        super(20011);
    }
}

