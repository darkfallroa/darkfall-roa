// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ffp
extends fgl
implements ekp {
    private int nhn = -1;
    private boolean ahdr = false;
    private SFGUID luq = null;
    private int ahds = 0;
    private int ahdt = 0;

    public ffp() {
        super(19996);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public boolean kxh() {
        return this.ahdr;
    }

    public void awl(boolean bl) {
        this.ahdr = bl;
    }

    public SFGUID eoy() {
        return this.luq;
    }

    public void and(SFGUID sFGUID) {
        this.luq = sFGUID;
    }

    public int kxi() {
        return this.ahds;
    }

    public void cmf(int n) {
        this.ahds = n;
    }

    public int eoj() {
        return this.ahdt;
    }

    public void cmg(int n) {
        this.ahdt = n;
    }
}

