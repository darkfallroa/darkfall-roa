// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eor
extends epb
implements ekp {
    private int nhn = -1;
    private SFGUID jmw = null;
    private cra afsh = null;

    eor() {
        super(17412);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public cra kqi() {
        return this.afsh;
    }

    public void aag(cra cra2) {
        this.afsh = cra2;
    }
}

