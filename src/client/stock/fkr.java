// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class fkr
extends SFMessageBase
implements ekp {
    private int nhn = -1;

    fkr() {
        super(33280);
    }

    public fkr(int n) {
        super(n);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

