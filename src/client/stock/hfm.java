// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hfm
extends hfk
implements ekp {
    private int nhn = -1;
    public static int akmr = 1;
    public static int akms = 1;
    private int aft;
    private SFGUID akmt = null;

    public hfm() {
        super(10498);
    }

    public SFGUID lrk() {
        return this.akmt;
    }

    public void bjm(SFGUID sFGUID) {
        this.akmt = sFGUID;
    }

    public int getRequestType() {
        return this.aft;
    }

    public void clt(int n) {
        this.aft = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

