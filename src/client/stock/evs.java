// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class evs
extends ewy
implements ekp {
    private int nhn = -1;
    private SFGUID dqd = null;
    private int aftk = -1;

    evs() {
        super(18727);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID fkx() {
        return this.dqd;
    }

    public void aru(SFGUID sFGUID) {
        this.dqd = sFGUID;
    }

    public int ksr() {
        return this.aftk;
    }

    public void ckd(int n) {
        this.aftk = n;
    }
}

