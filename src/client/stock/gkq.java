// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class gkq
extends SFMessageBase
implements ekp {
    public int nhn = -1;

    private gkq() {
        super(4864);
    }

    gkq(int n) {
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

