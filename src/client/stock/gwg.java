// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gwg
extends gxv
implements ekp {
    private int nhn = -1;

    gwg() {
        super(11011);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public static gwg aas(ndj ndj2, SFGUID sFGUID) {
        gwg gwg2 = (gwg)ndj2.atl(11011);
        gwg2.bfa(sFGUID);
        return gwg2;
    }
}

