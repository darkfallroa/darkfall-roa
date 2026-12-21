// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gru
extends grz
implements ekp {
    private int nhn = -1;
    public SFGUID ajta;
    public cwx ajtb;

    gru() {
        super(26114);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final SFGUID lnc() {
        return this.ajta;
    }

    public final void biq(SFGUID sFGUID) {
        this.ajta = sFGUID;
    }

    public final cwx lnd() {
        return this.ajtb;
    }

    public final void aab(cwx cwx2) {
        this.ajtb = cwx2;
    }
}

