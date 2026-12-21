// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gsr
extends gss
implements ekp {
    private int nhn = -1;
    public SFGUID ajts;
    public cxa ajtt;

    gsr() {
        super(25090);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final SFGUID lnp() {
        return this.ajts;
    }

    public final void biu(SFGUID sFGUID) {
        this.ajts = sFGUID;
    }

    public final cxa lnq() {
        return this.ajtt;
    }

    public final void aaa(cxa cxa2) {
        this.ajtt = cxa2;
    }
}

