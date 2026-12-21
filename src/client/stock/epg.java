// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class epg
extends epb
implements ekp {
    public SFGUID afry = null;
    public SFGUID abny = null;
    public int afrz = 0;
    public String gao = null;
    public int nhn = -1;

    epg() {
        super(17428);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final SFGUID kqp() {
        return this.afry;
    }

    public final void bgg(SFGUID sFGUID) {
        this.afry = sFGUID;
    }

    public final SFGUID kqq() {
        return this.abny;
    }

    public final void bgh(SFGUID sFGUID) {
        this.abny = sFGUID;
    }

    public final int kqr() {
        return this.afrz;
    }

    public final void ciy(int n) {
        this.afrz = n;
    }

    public final String kqs() {
        return this.gao;
    }

    public final void aum(String string) {
        this.gao = string;
    }
}

