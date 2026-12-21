// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fxw
extends fya
implements ekp {
    private int nhn = -1;
    private SFGUID aimo = null;

    fxw() {
        super(11530);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID let() {
        return this.aimo;
    }

    public void bhu(SFGUID sFGUID) {
        this.aimo = sFGUID;
    }
}

