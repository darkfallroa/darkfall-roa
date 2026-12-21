// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fbu
extends fbh
implements ekp {
    int nhn = -1;
    public SFGUID[] agqe = null;

    fbu() {
        super(13868);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID[] kvc() {
        return this.agqe;
    }

    public void aas(SFGUID[] sFGUIDArray) {
        this.agqe = sFGUIDArray;
    }
}

