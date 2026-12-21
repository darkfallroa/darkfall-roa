// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fal
extends fbh
implements ekp {
    private int nhn = -1;
    private SFGUID dqd = null;
    public int afxe = -1;
    public int afxf = -1;

    fal() {
        super(13863);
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
}

